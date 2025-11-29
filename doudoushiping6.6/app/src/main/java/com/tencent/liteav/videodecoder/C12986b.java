package com.tencent.liteav.videodecoder;

import android.graphics.SurfaceTexture;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.view.Surface;
import com.tencent.avroom.TXCAVRoomConstants;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.basic.p362d.AbstractC12414a;
import com.tencent.liteav.basic.p365g.C12455b;
import com.tencent.liteav.basic.util.C12462b;
import com.tencent.liteav.basic.util.TXCTimeUtil;
import com.tencent.rtmp.TXLiveConstants;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: com.tencent.liteav.videodecoder.b */
/* loaded from: classes5.dex */
public class C12986b implements AbstractC12414a, AbstractC12989d {

    /* renamed from: e */
    Surface f45399e;

    /* renamed from: f */
    AbstractC12989d f45400f;

    /* renamed from: g */
    private int f45401g;

    /* renamed from: h */
    private ByteBuffer f45402h;

    /* renamed from: i */
    private ByteBuffer f45403i;

    /* renamed from: j */
    private long f45404j;

    /* renamed from: m */
    private HandlerC12987a f45407m;

    /* renamed from: n */
    private WeakReference<AbstractC12414a> f45408n;

    /* renamed from: k */
    private boolean f45405k = false;

    /* renamed from: l */
    private ArrayList<C12455b> f45406l = new ArrayList<>();

    /* renamed from: b */
    boolean f45396b = true;

    /* renamed from: c */
    boolean f45397c = false;

    /* renamed from: a */
    boolean f45395a = true;

    /* renamed from: d */
    boolean f45398d = false;

    @Override // com.tencent.liteav.basic.p362d.AbstractC12414a
    public void onNotifyEvent(int i, Bundle bundle) {
        C12462b.m29886a(this.f45408n, this.f45404j, i, bundle);
    }

    /* renamed from: a */
    public void m27622a(long j) {
        this.f45404j = j;
    }

    /* renamed from: a */
    public void m27617a(AbstractC12989d dVar) {
        this.f45400f = dVar;
    }

    /* renamed from: a */
    public boolean m27623a() {
        return this.f45396b;
    }

    /* renamed from: a */
    public void m27619a(AbstractC12414a aVar) {
        this.f45408n = new WeakReference<>(aVar);
    }

    /* renamed from: a */
    public int m27621a(SurfaceTexture surfaceTexture, ByteBuffer byteBuffer, ByteBuffer byteBuffer2, boolean z) {
        return m27620a(new Surface(surfaceTexture), byteBuffer, byteBuffer2, z);
    }

    /* renamed from: a */
    public int m27620a(Surface surface, ByteBuffer byteBuffer, ByteBuffer byteBuffer2, boolean z) {
        this.f45399e = surface;
        this.f45402h = byteBuffer;
        this.f45403i = byteBuffer2;
        this.f45395a = z;
        return 0;
    }

    /* renamed from: a */
    public void m27616a(boolean z) {
        this.f45396b = z;
    }

    /* renamed from: b */
    private void m27613b(C12455b bVar) {
        boolean z = bVar.nalType == 0;
        Bundle bundle = new Bundle();
        bundle.putBoolean("iframe", z);
        bundle.putByteArray("nal", bVar.nalData);
        bundle.putLong("pts", bVar.pts);
        bundle.putLong("dts", bVar.dts);
        bundle.putInt("codecId", bVar.codecId);
        Message message = new Message();
        message.what = 101;
        message.setData(bundle);
        HandlerC12987a aVar = this.f45407m;
        if (aVar != null) {
            aVar.sendMessage(message);
        }
        this.f45401g++;
    }

    /* renamed from: a */
    public void m27618a(C12455b bVar) {
        try {
            boolean z = bVar.nalType == 0;
            if (this.f45398d || z) {
                if (!this.f45398d && z) {
                    TXCLog.m29913w("TXCVideoDecoder", "play:decode: push first i frame");
                    this.f45398d = true;
                }
                if (!this.f45405k && bVar.codecId == 1 && !this.f45396b) {
                    TXCLog.m29913w("TXCVideoDecoder", "play:decode: hevc decode error  ");
                    C12462b.m29887a(this.f45408n, (int) TXLiveConstants.PLAY_ERR_HEVC_DECODE_FAIL, "h265解码失败");
                    this.f45405k = true;
                }
                if (this.f45407m != null) {
                    if (!this.f45406l.isEmpty()) {
                        Iterator<C12455b> it2 = this.f45406l.iterator();
                        while (it2.hasNext()) {
                            m27613b(it2.next());
                        }
                    }
                    this.f45406l.clear();
                    m27613b(bVar);
                    return;
                }
                if (z && !this.f45406l.isEmpty()) {
                    this.f45406l.clear();
                }
                this.f45406l.add(bVar);
                if (!this.f45405k) {
                    m27614b();
                    return;
                }
                return;
            }
            TXCLog.m29915i("TXCVideoDecoder", "play:decode: push nal ignore p frame when not got i frame");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: b */
    public int m27614b() {
        if (!this.f45396b || this.f45399e != null) {
            synchronized (this) {
                if (this.f45407m != null) {
                    TXCLog.m29916e("TXCVideoDecoder", "play:decode: start decoder error when decoder is started");
                    return -1;
                }
                this.f45401g = 0;
                this.f45405k = false;
                HandlerThread handlerThread = new HandlerThread("VDecoder");
                handlerThread.start();
                handlerThread.setName("VDecoder" + handlerThread.getId());
                HandlerC12987a aVar = new HandlerC12987a(handlerThread.getLooper());
                aVar.m27605a(this.f45397c, this.f45396b, this.f45399e, this.f45402h, this.f45403i, this, this);
                TXCLog.m29913w("TXCVideoDecoder", "play:decode: start decode thread");
                Message obtain = Message.obtain();
                obtain.what = 100;
                obtain.obj = Boolean.valueOf(this.f45395a);
                aVar.sendMessage(obtain);
                this.f45407m = aVar;
                Bundle bundle = new Bundle();
                bundle.putInt(TXCAVRoomConstants.EVT_ID, TXLiveConstants.PLAY_EVT_START_VIDEO_DECODER);
                bundle.putLong("EVT_TIME", TXCTimeUtil.getTimeTick());
                bundle.putCharSequence("EVT_MSG", this.f45396b ? "启动硬解" : "启动软解");
                bundle.putInt("EVT_PARAM1", this.f45396b ? 1 : 2);
                C12462b.m29886a(this.f45408n, this.f45404j, (int) TXLiveConstants.PLAY_EVT_START_VIDEO_DECODER, bundle);
                return 0;
            }
        }
        TXCLog.m29915i("TXCVideoDecoder", "play:decode: start decoder error when not setup surface");
        return -1;
    }

    /* renamed from: c */
    public void m27611c() {
        synchronized (this) {
            if (this.f45407m != null) {
                this.f45407m.sendEmptyMessage(102);
            }
            this.f45407m = null;
        }
        this.f45406l.clear();
        this.f45398d = false;
        this.f45401g = 0;
    }

    /* renamed from: b */
    public void m27612b(boolean z) {
        synchronized (this) {
            this.f45396b = z;
            this.f45406l.clear();
            int i = 0;
            this.f45398d = false;
            this.f45401g = 0;
            Message obtain = Message.obtain();
            obtain.what = 103;
            obtain.arg1 = this.f45396b ? 1 : 0;
            if (this.f45395a) {
                i = 1;
            }
            obtain.arg2 = i;
            if (this.f45407m != null) {
                this.f45407m.sendMessage(obtain);
            }
        }
    }

    /* renamed from: a */
    public void m27615a(byte[] bArr, long j, int i) {
        HandlerC12987a aVar = this.f45407m;
        if (aVar != null && !aVar.f45412d && aVar.f45409a != null) {
            ((TXCVideoFfmpegDecoder) aVar.f45409a).loadNativeData(bArr, j, i);
        }
    }

    /* renamed from: d */
    public int m27610d() {
        return this.f45401g + this.f45406l.size();
    }

    @Override // com.tencent.liteav.videodecoder.AbstractC12989d
    /* renamed from: a */
    public void mo27590a(SurfaceTexture surfaceTexture, int i, int i2, long j, long j2) {
        AbstractC12989d dVar = this.f45400f;
        if (dVar != null) {
            dVar.mo27590a(surfaceTexture, i, i2, j, j2);
        }
        int i3 = this.f45401g;
        if (i3 > 0) {
            this.f45401g = i3 - 1;
        }
    }

    @Override // com.tencent.liteav.videodecoder.AbstractC12989d
    /* renamed from: a */
    public void mo27591a(long j, int i, int i2, long j2, long j3) {
        AbstractC12989d dVar = this.f45400f;
        if (dVar != null) {
            dVar.mo27591a(j, i, i2, j2, j3);
        }
        int i3 = this.f45401g;
        if (i3 > 0) {
            this.f45401g = i3 - 1;
        }
    }

    @Override // com.tencent.liteav.videodecoder.AbstractC12989d
    /* renamed from: a */
    public void mo27592a(int i, int i2) {
        AbstractC12989d dVar = this.f45400f;
        if (dVar != null) {
            dVar.mo27592a(i, i2);
        }
    }

    /* renamed from: e */
    public boolean m27609e() {
        HandlerC12987a aVar = this.f45407m;
        if (aVar != null) {
            return aVar.m27608a();
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.tencent.liteav.videodecoder.b$a */
    /* loaded from: classes5.dex */
    public static class HandlerC12987a extends Handler {

        /* renamed from: a */
        AbstractC12985a f45409a;

        /* renamed from: b */
        AbstractC12989d f45410b;

        /* renamed from: c */
        WeakReference<AbstractC12414a> f45411c;

        /* renamed from: d */
        boolean f45412d;

        /* renamed from: e */
        boolean f45413e;

        /* renamed from: f */
        Surface f45414f;

        /* renamed from: g */
        private ByteBuffer f45415g;

        /* renamed from: h */
        private ByteBuffer f45416h;

        public HandlerC12987a(Looper looper) {
            super(looper);
        }

        /* renamed from: a */
        public void m27605a(boolean z, boolean z2, Surface surface, ByteBuffer byteBuffer, ByteBuffer byteBuffer2, AbstractC12989d dVar, AbstractC12414a aVar) {
            this.f45413e = z;
            this.f45412d = z2;
            this.f45414f = surface;
            this.f45415g = byteBuffer;
            this.f45416h = byteBuffer2;
            this.f45410b = dVar;
            this.f45411c = new WeakReference<>(aVar);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            switch (message.what) {
                case 100:
                    m27607a(((Boolean) message.obj).booleanValue());
                    return;
                case 101:
                    try {
                        Bundle data = message.getData();
                        m27604a(data.getByteArray("nal"), data.getLong("pts"), data.getLong("dts"), data.getInt("codecId"));
                        return;
                    } catch (Exception e) {
                        e.printStackTrace();
                        return;
                    }
                case 102:
                    m27603b();
                    return;
                case 103:
                    boolean z = false;
                    boolean z2 = message.arg1 == 1;
                    if (message.arg2 == 1) {
                        z = true;
                    }
                    m27606a(z2, z);
                    return;
                default:
                    return;
            }
        }

        /* renamed from: a */
        public boolean m27608a() {
            AbstractC12985a aVar = this.f45409a;
            if (aVar != null) {
                return aVar.isHevc();
            }
            return false;
        }

        /* renamed from: a */
        private void m27604a(byte[] bArr, long j, long j2, int i) {
            C12455b bVar = new C12455b();
            bVar.nalData = bArr;
            bVar.pts = j;
            bVar.dts = j2;
            bVar.codecId = i;
            AbstractC12985a aVar = this.f45409a;
            if (aVar != null) {
                aVar.decode(bVar);
            }
        }

        /* renamed from: b */
        private void m27603b() {
            AbstractC12985a aVar = this.f45409a;
            if (aVar != null) {
                aVar.stop();
                this.f45409a.setListener(null);
                this.f45409a.setNotifyListener(null);
                this.f45409a = null;
            }
            Looper.myLooper().quit();
            TXCLog.m29913w("TXCVideoDecoder", "play:decode: stop decode hwdec: " + this.f45412d);
        }

        /* renamed from: a */
        private void m27606a(boolean z, boolean z2) {
            this.f45412d = z;
            TXCLog.m29913w("TXCVideoDecoder", "play:decode: restart decode hwdec: " + this.f45412d);
            AbstractC12985a aVar = this.f45409a;
            if (aVar != null) {
                aVar.stop();
                this.f45409a.setListener(null);
                this.f45409a.setNotifyListener(null);
                this.f45409a = null;
            }
            m27607a(z2);
        }

        /* renamed from: a */
        private void m27607a(boolean z) {
            if (this.f45409a != null) {
                TXCLog.m29915i("TXCVideoDecoder", "play:decode: start decode ignore hwdec: " + this.f45412d);
                return;
            }
            if (this.f45412d) {
                this.f45409a = new C12988c();
            } else {
                this.f45409a = new TXCVideoFfmpegDecoder();
            }
            this.f45409a.setListener(this.f45410b);
            this.f45409a.setNotifyListener(this.f45411c);
            this.f45409a.config(this.f45414f);
            this.f45409a.start(this.f45415g, this.f45416h, z, this.f45413e);
            TXCLog.m29913w("TXCVideoDecoder", "play:decode: start decode hwdec: " + this.f45412d + ", hevc: " + this.f45413e);
        }
    }
}
