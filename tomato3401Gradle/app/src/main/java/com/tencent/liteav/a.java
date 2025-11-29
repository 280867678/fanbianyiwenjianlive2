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
import com.tencent.liteav.basic.util.TXCTimeUtil;
import com.tencent.liteav.beauty.e;
import com.tencent.liteav.videoencoder.d;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;

/* compiled from: TXCBackgroundPusher.java */
/* loaded from: classes3.dex */
public class a implements e, d {

    /* renamed from: a  reason: collision with root package name */
    private static final String f694a = "a";
    private HandlerC0069a d;
    private HandlerThread e;
    private com.tencent.liteav.videoencoder.b g;
    private com.tencent.liteav.basic.g.b h;
    private WeakReference<b> n;

    /* renamed from: b  reason: collision with root package name */
    private int f695b = 300;
    private long c = 0;
    private boolean f = false;
    private com.tencent.liteav.beauty.d i = null;
    private ByteBuffer j = null;
    private Bitmap k = null;
    private int l = 0;
    private int m = 0;

    /* compiled from: TXCBackgroundPusher.java */
    /* loaded from: classes3.dex */
    public interface b {
        void a();

        void a(Bitmap bitmap, ByteBuffer byteBuffer, int i, int i2);

        void a(com.tencent.liteav.videoencoder.b bVar);
    }

    @Override // com.tencent.liteav.beauty.e
    public void didProcessFrame(byte[] bArr, int i, int i2, int i3, long j) {
    }

    @Override // com.tencent.liteav.videoencoder.d
    public void onEncodeFormat(MediaFormat mediaFormat) {
    }

    @Override // com.tencent.liteav.beauty.e
    public int willAddWatermark(int i, int i2, int i3) {
        return 0;
    }

    @Override // com.tencent.liteav.beauty.e
    public void didProcessFrame(int i, int i2, int i3, long j) {
        TXCLog.w(f694a, "bkgpush: got texture");
        com.tencent.liteav.videoencoder.b bVar = this.g;
        if (bVar != null) {
            bVar.a(i, i2, i3, TXCTimeUtil.getTimeTick());
        }
    }

    @Override // com.tencent.liteav.videoencoder.d
    public void onEncodeNAL(com.tencent.liteav.basic.g.b bVar, int i) {
        b bVar2;
        this.h = bVar;
        String str = f694a;
        StringBuilder sb = new StringBuilder();
        sb.append("bkgpush: got nal type: ");
        Object obj = bVar;
        if (bVar != null) {
            obj = Integer.valueOf(bVar.nalType);
        }
        sb.append(obj);
        TXCLog.w(str, sb.toString());
        com.tencent.liteav.videoencoder.b bVar3 = this.g;
        if (bVar3 != null) {
            bVar3.a((d) null);
            com.tencent.liteav.videoencoder.b bVar4 = this.g;
            try {
                if (this.n != null && (bVar2 = this.n.get()) != null) {
                    bVar2.a(bVar4);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public a(b bVar) {
        this.n = null;
        this.n = new WeakReference<>(bVar);
    }

    public void a(int i, int i2) {
        if (this.f) {
            TXCLog.w(f694a, "bkgpush: start background publish return when started");
            return;
        }
        this.f = true;
        b(i, i2);
        c();
        HandlerC0069a aVar = this.d;
        if (aVar != null) {
            aVar.sendEmptyMessageDelayed(1001, this.f695b);
        }
        String str = f694a;
        TXCLog.w(str, "bkgpush: start background publish with time:" + ((this.c - System.currentTimeMillis()) / 1000) + ", interval:" + this.f695b);
    }

    public void a(int i, int i2, Bitmap bitmap, int i3, int i4) {
        if (this.f) {
            TXCLog.w(f694a, "bkgpush: start background publish return when started");
            return;
        }
        if (bitmap == null) {
            try {
                TXCLog.w(f694a, "bkgpush: background publish img is empty, add default img");
                ColorDrawable colorDrawable = new ColorDrawable(-16777216);
                Bitmap createBitmap = Bitmap.createBitmap(i3, i4, Bitmap.Config.ARGB_8888);
                colorDrawable.draw(new Canvas(createBitmap));
                bitmap = createBitmap;
            } catch (Error unused) {
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        TXCLog.w(f694a, "bkgpush: generate bitmap");
        this.k = bitmap;
        this.l = i3;
        this.m = i4;
        a(i, i2);
    }

    public void a() {
        this.f = false;
        this.j = null;
        this.k = null;
        TXCLog.w(f694a, "bkgpush: stop background publish");
        d();
    }

    private void b(int i, int i2) {
        if (i > 0) {
            if (i >= 8) {
                i = 8;
            } else if (i <= 3) {
                i = 3;
            }
            this.f695b = 1000 / i;
        } else {
            this.f695b = 200;
        }
        long j = i2;
        if (i2 > 0) {
            this.c = System.currentTimeMillis() + (j * 1000);
        } else {
            this.c = System.currentTimeMillis() + 300000;
        }
    }

    private void c() {
        d();
        this.e = new HandlerThread("TXImageCapturer");
        this.e.start();
        this.d = new HandlerC0069a(this.e.getLooper(), this.f695b, this.c);
    }

    private void d() {
        HandlerC0069a aVar = this.d;
        if (aVar != null) {
            aVar.removeCallbacksAndMessages(null);
            this.d = null;
        }
        HandlerThread handlerThread = this.e;
        if (handlerThread != null) {
            handlerThread.quit();
            this.e = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        b bVar;
        try {
            if (this.n != null && this.f && (bVar = this.n.get()) != null) {
                Bitmap bitmap = this.k;
                ByteBuffer byteBuffer = this.j;
                if (byteBuffer == null && bitmap != null) {
                    byteBuffer = ByteBuffer.allocateDirect(bitmap.getWidth() * bitmap.getHeight() * 4);
                    bitmap.copyPixelsToBuffer(byteBuffer);
                    byteBuffer.rewind();
                    this.j = byteBuffer;
                }
                if (bitmap != null && byteBuffer != null) {
                    bVar.a(bitmap, byteBuffer, this.l, this.m);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: TXCBackgroundPusher.java */
    /* renamed from: com.tencent.liteav.a$a  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    public class HandlerC0069a extends Handler {

        /* renamed from: b  reason: collision with root package name */
        private int f697b;
        private long c;

        public HandlerC0069a(Looper looper, int i, long j) {
            super(looper);
            this.f697b = 300;
            this.c = 0L;
            this.f697b = i;
            this.c = j;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what == 1001) {
                try {
                    a.this.e();
                    if (System.currentTimeMillis() < this.c) {
                        sendEmptyMessageDelayed(1001, this.f697b);
                        return;
                    }
                    TXCLog.w(a.f694a, "bkgpush:stop background publish when timeout");
                    if (a.this.n != null && a.this.f) {
                        b bVar = (b) a.this.n.get();
                        if (bVar != null) {
                            bVar.a();
                        }
                        a.this.f = false;
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }
}
