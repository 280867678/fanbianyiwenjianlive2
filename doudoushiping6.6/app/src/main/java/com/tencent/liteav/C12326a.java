package com.tencent.liteav;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.ColorDrawable;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.basic.p365g.C12455b;
import com.tencent.liteav.basic.util.TXCTimeUtil;
import com.tencent.liteav.beauty.AbstractC12548e;
import com.tencent.liteav.beauty.C12542d;
import com.tencent.liteav.videoencoder.AbstractC13034d;
import com.tencent.liteav.videoencoder.C13025b;
import com.xiaomi.mipush.sdk.C16737c;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;

/* renamed from: com.tencent.liteav.a */
/* loaded from: classes5.dex */
public class C12326a implements AbstractC12548e, AbstractC13034d {

    /* renamed from: a */
    private static final String f41989a = "a";

    /* renamed from: d */
    private HandlerC12327a f41992d;

    /* renamed from: e */
    private HandlerThread f41993e;

    /* renamed from: g */
    private C13025b f41995g;

    /* renamed from: h */
    private C12455b f41996h;

    /* renamed from: n */
    private WeakReference<AbstractC12328b> f42002n;

    /* renamed from: b */
    private int f41990b = 300;

    /* renamed from: c */
    private long f41991c = 0;

    /* renamed from: f */
    private boolean f41994f = false;

    /* renamed from: i */
    private C12542d f41997i = null;

    /* renamed from: j */
    private ByteBuffer f41998j = null;

    /* renamed from: k */
    private Bitmap f41999k = null;

    /* renamed from: l */
    private int f42000l = 0;

    /* renamed from: m */
    private int f42001m = 0;

    /* renamed from: com.tencent.liteav.a$b */
    /* loaded from: classes5.dex */
    public interface AbstractC12328b {
        /* renamed from: a */
        void mo29597a();

        /* renamed from: a */
        void mo29586a(Bitmap bitmap, ByteBuffer byteBuffer, int i, int i2);

        /* renamed from: a */
        void mo29572a(C13025b bVar);
    }

    @Override // com.tencent.liteav.beauty.AbstractC12548e
    public void didProcessFrame(byte[] bArr, int i, int i2, int i3, long j) {
    }

    @Override // com.tencent.liteav.videoencoder.AbstractC13034d
    public void onEncodeFormat(MediaFormat mediaFormat) {
    }

    @Override // com.tencent.liteav.beauty.AbstractC12548e
    public int willAddWatermark(int i, int i2, int i3) {
        return 0;
    }

    @Override // com.tencent.liteav.beauty.AbstractC12548e
    public void didProcessFrame(int i, int i2, int i3, long j) {
        TXCLog.m29913w(f41989a, "bkgpush: got texture");
        C13025b bVar = this.f41995g;
        if (bVar != null) {
            bVar.m27433a(i, i2, i3, TXCTimeUtil.getTimeTick());
        }
    }

    @Override // com.tencent.liteav.videoencoder.AbstractC13034d
    public void onEncodeNAL(C12455b bVar, int i) {
        AbstractC12328b bVar2;
        this.f41996h = bVar;
        String str = f41989a;
        StringBuilder sb = new StringBuilder();
        sb.append("bkgpush: got nal type: ");
        Object obj = bVar;
        if (bVar != null) {
            obj = Integer.valueOf(bVar.nalType);
        }
        sb.append(obj);
        TXCLog.m29913w(str, sb.toString());
        C13025b bVar3 = this.f41995g;
        if (bVar3 != null) {
            bVar3.m27421a((AbstractC13034d) null);
            C13025b bVar4 = this.f41995g;
            try {
                if (this.f42002n != null && (bVar2 = this.f42002n.get()) != null) {
                    bVar2.mo29572a(bVar4);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public C12326a(AbstractC12328b bVar) {
        this.f42002n = null;
        this.f42002n = new WeakReference<>(bVar);
    }

    /* renamed from: a */
    public void m30493a(int i, int i2) {
        if (this.f41994f) {
            TXCLog.m29913w(f41989a, "bkgpush: start background publish return when started");
            return;
        }
        this.f41994f = true;
        m30488b(i, i2);
        m30486c();
        HandlerC12327a aVar = this.f41992d;
        if (aVar != null) {
            aVar.sendEmptyMessageDelayed(1001, this.f41990b);
        }
        String str = f41989a;
        TXCLog.m29913w(str, "bkgpush: start background publish with time:" + ((this.f41991c - System.currentTimeMillis()) / 1000) + ", interval:" + this.f41990b);
    }

    /* renamed from: a */
    public void m30492a(int i, int i2, Bitmap bitmap, int i3, int i4) {
        if (this.f41994f) {
            TXCLog.m29913w(f41989a, "bkgpush: start background publish return when started");
            return;
        }
        if (bitmap == null) {
            try {
                TXCLog.m29913w(f41989a, "bkgpush: background publish img is empty, add default img");
                ColorDrawable colorDrawable = new ColorDrawable(-16777216);
                Bitmap createBitmap = Bitmap.createBitmap(i3, i4, Bitmap.Config.ARGB_8888);
                colorDrawable.draw(new Canvas(createBitmap));
                bitmap = createBitmap;
            } catch (Error unused) {
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        TXCLog.m29913w(f41989a, "bkgpush: generate bitmap");
        this.f41999k = bitmap;
        this.f42000l = i3;
        this.f42001m = i4;
        m30493a(i, i2);
    }

    /* renamed from: a */
    public void m30494a() {
        this.f41994f = false;
        this.f41998j = null;
        this.f41999k = null;
        TXCLog.m29913w(f41989a, "bkgpush: stop background publish");
        m30484d();
    }

    /* renamed from: b */
    private void m30488b(int i, int i2) {
        if (i > 0) {
            if (i >= 8) {
                i = 8;
            } else if (i <= 3) {
                i = 3;
            }
            this.f41990b = 1000 / i;
        } else {
            this.f41990b = 200;
        }
        long j = i2;
        if (i2 > 0) {
            this.f41991c = System.currentTimeMillis() + (j * 1000);
        } else {
            this.f41991c = System.currentTimeMillis() + C16737c.f52584N;
        }
    }

    /* renamed from: c */
    private void m30486c() {
        m30484d();
        this.f41993e = new HandlerThread("TXImageCapturer");
        this.f41993e.start();
        this.f41992d = new HandlerC12327a(this.f41993e.getLooper(), this.f41990b, this.f41991c);
    }

    /* renamed from: d */
    private void m30484d() {
        HandlerC12327a aVar = this.f41992d;
        if (aVar != null) {
            aVar.removeCallbacksAndMessages(null);
            this.f41992d = null;
        }
        HandlerThread handlerThread = this.f41993e;
        if (handlerThread != null) {
            handlerThread.quit();
            this.f41993e = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m30483e() {
        AbstractC12328b bVar;
        try {
            if (this.f42002n != null && this.f41994f && (bVar = this.f42002n.get()) != null) {
                Bitmap bitmap = this.f41999k;
                ByteBuffer byteBuffer = this.f41998j;
                if (byteBuffer == null && bitmap != null) {
                    byteBuffer = ByteBuffer.allocateDirect(bitmap.getWidth() * bitmap.getHeight() * 4);
                    bitmap.copyPixelsToBuffer(byteBuffer);
                    byteBuffer.rewind();
                    this.f41998j = byteBuffer;
                }
                if (bitmap != null && byteBuffer != null) {
                    bVar.mo29586a(bitmap, byteBuffer, this.f42000l, this.f42001m);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.tencent.liteav.a$a */
    /* loaded from: classes5.dex */
    public class HandlerC12327a extends Handler {

        /* renamed from: b */
        private int f42004b;

        /* renamed from: c */
        private long f42005c;

        public HandlerC12327a(Looper looper, int i, long j) {
            super(looper);
            this.f42004b = 300;
            this.f42005c = 0L;
            this.f42004b = i;
            this.f42005c = j;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what == 1001) {
                try {
                    C12326a.this.m30483e();
                    if (System.currentTimeMillis() < this.f42005c) {
                        sendEmptyMessageDelayed(1001, this.f42004b);
                        return;
                    }
                    TXCLog.m29913w(C12326a.f41989a, "bkgpush:stop background publish when timeout");
                    if (C12326a.this.f42002n != null && C12326a.this.f41994f) {
                        AbstractC12328b bVar = (AbstractC12328b) C12326a.this.f42002n.get();
                        if (bVar != null) {
                            bVar.mo29597a();
                        }
                        C12326a.this.f41994f = false;
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }
}
