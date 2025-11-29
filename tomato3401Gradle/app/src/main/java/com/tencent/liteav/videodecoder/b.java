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
import com.tencent.liteav.basic.util.TXCTimeUtil;
import com.tencent.rtmp.TXLiveConstants;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: TXCVideoDecoder.java */
/* loaded from: classes3.dex */
public class b implements com.tencent.liteav.basic.d.a, d {
    Surface e;
    d f;
    private int g;
    private ByteBuffer h;
    private ByteBuffer i;
    private long j;
    private a m;
    private WeakReference<com.tencent.liteav.basic.d.a> n;
    private boolean k = false;
    private ArrayList<com.tencent.liteav.basic.g.b> l = new ArrayList<>();

    /* renamed from: b  reason: collision with root package name */
    boolean f1490b = true;
    boolean c = false;

    /* renamed from: a  reason: collision with root package name */
    boolean f1489a = true;
    boolean d = false;

    @Override // com.tencent.liteav.basic.d.a
    public void onNotifyEvent(int i, Bundle bundle) {
        com.tencent.liteav.basic.util.b.a(this.n, this.j, i, bundle);
    }

    public void a(long j) {
        this.j = j;
    }

    public void a(d dVar) {
        this.f = dVar;
    }

    public boolean a() {
        return this.f1490b;
    }

    public void a(com.tencent.liteav.basic.d.a aVar) {
        this.n = new WeakReference<>(aVar);
    }

    public int a(SurfaceTexture surfaceTexture, ByteBuffer byteBuffer, ByteBuffer byteBuffer2, boolean z) {
        return a(new Surface(surfaceTexture), byteBuffer, byteBuffer2, z);
    }

    public int a(Surface surface, ByteBuffer byteBuffer, ByteBuffer byteBuffer2, boolean z) {
        this.e = surface;
        this.h = byteBuffer;
        this.i = byteBuffer2;
        this.f1489a = z;
        return 0;
    }

    public void a(boolean z) {
        this.f1490b = z;
    }

    private void b(com.tencent.liteav.basic.g.b bVar) {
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
        a aVar = this.m;
        if (aVar != null) {
            aVar.sendMessage(message);
        }
        this.g++;
    }

    public void a(com.tencent.liteav.basic.g.b bVar) {
        try {
            boolean z = bVar.nalType == 0;
            if (this.d || z) {
                if (!this.d && z) {
                    TXCLog.w("TXCVideoDecoder", "play:decode: push first i frame");
                    this.d = true;
                }
                if (!this.k && bVar.codecId == 1 && !this.f1490b) {
                    TXCLog.w("TXCVideoDecoder", "play:decode: hevc decode error  ");
                    com.tencent.liteav.basic.util.b.a(this.n, (int) TXLiveConstants.PLAY_ERR_HEVC_DECODE_FAIL, "h265解码失败");
                    this.k = true;
                }
                if (this.m != null) {
                    if (!this.l.isEmpty()) {
                        Iterator<com.tencent.liteav.basic.g.b> it2 = this.l.iterator();
                        while (it2.hasNext()) {
                            b(it2.next());
                        }
                    }
                    this.l.clear();
                    b(bVar);
                    return;
                }
                if (z && !this.l.isEmpty()) {
                    this.l.clear();
                }
                this.l.add(bVar);
                if (!this.k) {
                    b();
                    return;
                }
                return;
            }
            TXCLog.i("TXCVideoDecoder", "play:decode: push nal ignore p frame when not got i frame");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public int b() {
        if (!this.f1490b || this.e != null) {
            synchronized (this) {
                if (this.m != null) {
                    TXCLog.e("TXCVideoDecoder", "play:decode: start decoder error when decoder is started");
                    return -1;
                }
                this.g = 0;
                this.k = false;
                HandlerThread handlerThread = new HandlerThread("VDecoder");
                handlerThread.start();
                handlerThread.setName("VDecoder" + handlerThread.getId());
                a aVar = new a(handlerThread.getLooper());
                aVar.a(this.c, this.f1490b, this.e, this.h, this.i, this, this);
                TXCLog.w("TXCVideoDecoder", "play:decode: start decode thread");
                Message obtain = Message.obtain();
                obtain.what = 100;
                obtain.obj = Boolean.valueOf(this.f1489a);
                aVar.sendMessage(obtain);
                this.m = aVar;
                Bundle bundle = new Bundle();
                bundle.putInt(TXCAVRoomConstants.EVT_ID, TXLiveConstants.PLAY_EVT_START_VIDEO_DECODER);
                bundle.putLong("EVT_TIME", TXCTimeUtil.getTimeTick());
                bundle.putCharSequence("EVT_MSG", this.f1490b ? "启动硬解" : "启动软解");
                bundle.putInt("EVT_PARAM1", this.f1490b ? 1 : 2);
                com.tencent.liteav.basic.util.b.a(this.n, this.j, (int) TXLiveConstants.PLAY_EVT_START_VIDEO_DECODER, bundle);
                return 0;
            }
        }
        TXCLog.i("TXCVideoDecoder", "play:decode: start decoder error when not setup surface");
        return -1;
    }

    public void c() {
        synchronized (this) {
            if (this.m != null) {
                this.m.sendEmptyMessage(102);
            }
            this.m = null;
        }
        this.l.clear();
        this.d = false;
        this.g = 0;
    }

    public void b(boolean z) {
        synchronized (this) {
            this.f1490b = z;
            this.l.clear();
            int i = 0;
            this.d = false;
            this.g = 0;
            Message obtain = Message.obtain();
            obtain.what = 103;
            obtain.arg1 = this.f1490b ? 1 : 0;
            if (this.f1489a) {
                i = 1;
            }
            obtain.arg2 = i;
            if (this.m != null) {
                this.m.sendMessage(obtain);
            }
        }
    }

    public void a(byte[] bArr, long j, int i) {
        com.tencent.liteav.videodecoder.a aVar;
        a aVar2 = this.m;
        if (aVar2 != null && !aVar2.d && (aVar = aVar2.f1491a) != null) {
            ((TXCVideoFfmpegDecoder) aVar).loadNativeData(bArr, j, i);
        }
    }

    public int d() {
        return this.g + this.l.size();
    }

    @Override // com.tencent.liteav.videodecoder.d
    public void a(SurfaceTexture surfaceTexture, int i, int i2, long j, long j2) {
        d dVar = this.f;
        if (dVar != null) {
            dVar.a(surfaceTexture, i, i2, j, j2);
        }
        int i3 = this.g;
        if (i3 > 0) {
            this.g = i3 - 1;
        }
    }

    @Override // com.tencent.liteav.videodecoder.d
    public void a(long j, int i, int i2, long j2, long j3) {
        d dVar = this.f;
        if (dVar != null) {
            dVar.a(j, i, i2, j2, j3);
        }
        int i3 = this.g;
        if (i3 > 0) {
            this.g = i3 - 1;
        }
    }

    @Override // com.tencent.liteav.videodecoder.d
    public void a(int i, int i2) {
        d dVar = this.f;
        if (dVar != null) {
            dVar.a(i, i2);
        }
    }

    public boolean e() {
        a aVar = this.m;
        if (aVar != null) {
            return aVar.a();
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: TXCVideoDecoder.java */
    /* loaded from: classes3.dex */
    public static class a extends Handler {

        /* renamed from: a  reason: collision with root package name */
        com.tencent.liteav.videodecoder.a f1491a;

        /* renamed from: b  reason: collision with root package name */
        d f1492b;
        WeakReference<com.tencent.liteav.basic.d.a> c;
        boolean d;
        boolean e;
        Surface f;
        private ByteBuffer g;
        private ByteBuffer h;

        public a(Looper looper) {
            super(looper);
        }

        public void a(boolean z, boolean z2, Surface surface, ByteBuffer byteBuffer, ByteBuffer byteBuffer2, d dVar, com.tencent.liteav.basic.d.a aVar) {
            this.e = z;
            this.d = z2;
            this.f = surface;
            this.g = byteBuffer;
            this.h = byteBuffer2;
            this.f1492b = dVar;
            this.c = new WeakReference<>(aVar);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            switch (message.what) {
                case 100:
                    a(((Boolean) message.obj).booleanValue());
                    return;
                case 101:
                    try {
                        Bundle data = message.getData();
                        a(data.getByteArray("nal"), data.getLong("pts"), data.getLong("dts"), data.getInt("codecId"));
                        return;
                    } catch (Exception e) {
                        e.printStackTrace();
                        return;
                    }
                case 102:
                    b();
                    return;
                case 103:
                    boolean z = false;
                    boolean z2 = message.arg1 == 1;
                    if (message.arg2 == 1) {
                        z = true;
                    }
                    a(z2, z);
                    return;
                default:
                    return;
            }
        }

        public boolean a() {
            com.tencent.liteav.videodecoder.a aVar = this.f1491a;
            if (aVar != null) {
                return aVar.isHevc();
            }
            return false;
        }

        private void a(byte[] bArr, long j, long j2, int i) {
            com.tencent.liteav.basic.g.b bVar = new com.tencent.liteav.basic.g.b();
            bVar.nalData = bArr;
            bVar.pts = j;
            bVar.dts = j2;
            bVar.codecId = i;
            com.tencent.liteav.videodecoder.a aVar = this.f1491a;
            if (aVar != null) {
                aVar.decode(bVar);
            }
        }

        private void b() {
            com.tencent.liteav.videodecoder.a aVar = this.f1491a;
            if (aVar != null) {
                aVar.stop();
                this.f1491a.setListener(null);
                this.f1491a.setNotifyListener(null);
                this.f1491a = null;
            }
            Looper.myLooper().quit();
            TXCLog.w("TXCVideoDecoder", "play:decode: stop decode hwdec: " + this.d);
        }

        private void a(boolean z, boolean z2) {
            this.d = z;
            TXCLog.w("TXCVideoDecoder", "play:decode: restart decode hwdec: " + this.d);
            com.tencent.liteav.videodecoder.a aVar = this.f1491a;
            if (aVar != null) {
                aVar.stop();
                this.f1491a.setListener(null);
                this.f1491a.setNotifyListener(null);
                this.f1491a = null;
            }
            a(z2);
        }

        private void a(boolean z) {
            if (this.f1491a != null) {
                TXCLog.i("TXCVideoDecoder", "play:decode: start decode ignore hwdec: " + this.d);
                return;
            }
            if (this.d) {
                this.f1491a = new c();
            } else {
                this.f1491a = new TXCVideoFfmpegDecoder();
            }
            this.f1491a.setListener(this.f1492b);
            this.f1491a.setNotifyListener(this.c);
            this.f1491a.config(this.f);
            this.f1491a.start(this.g, this.h, z, this.e);
            TXCLog.w("TXCVideoDecoder", "play:decode: start decode hwdec: " + this.d + ", hevc: " + this.e);
        }
    }
}
