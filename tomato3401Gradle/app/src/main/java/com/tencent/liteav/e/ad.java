package com.tencent.liteav.e;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.c.h;
import com.tencent.liteav.c.i;
import com.tencent.liteav.c.j;
import com.tencent.liteav.c.k;
import com.tencent.liteav.d.g;
import com.tencent.liteav.i.a;
import com.tencent.liteav.i.b;
import com.tencent.liteav.muxer.c;

/* compiled from: VideoProcessGenerate.java */
/* loaded from: classes3.dex */
public class ad extends e {
    private b.e n;
    private b.a o;
    private Handler p = new Handler(Looper.getMainLooper());
    private s q = new s() { // from class: com.tencent.liteav.e.ad.3
        @Override // com.tencent.liteav.e.s
        public void a(int i, long j, Bitmap bitmap) {
            if (ad.this.o != null) {
                ad.this.o.a(i, j / 1000, bitmap);
            }
            if (i.a().r) {
                int c = h.a().c();
                if (c == 0) {
                    ad.this.b();
                    if (ad.this.n != null) {
                        ad.this.g();
                        return;
                    }
                    return;
                }
                final float f = ((i + 1) * 1.0f) / c;
                TXCLog.i("VideoProcessGenerate", "index:" + i + ",count= " + c + ",progress:" + f);
                ad.this.p.post(new Runnable() { // from class: com.tencent.liteav.e.ad.3.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (ad.this.n != null) {
                            ad.this.n.a(f);
                            if (f >= 1.0f) {
                                ad.this.g();
                                ad.this.b();
                            }
                        }
                    }
                });
            }
        }
    };

    @Override // com.tencent.liteav.e.e
    protected int a(int i, int i2, int i3, long j) {
        return i;
    }

    @Override // com.tencent.liteav.e.e
    protected void e() {
    }

    public ad(Context context) {
        super(context);
        this.c = new v();
        this.f.a(this.q);
    }

    public void a(b.e eVar) {
        this.n = eVar;
    }

    public void a(b.a aVar) {
        this.o = aVar;
    }

    @Override // com.tencent.liteav.e.e
    public void a() {
        a(k.a().f979a);
        f();
        super.a();
        g gVar = this.l.h;
        int i = 1;
        int i2 = 0;
        this.f1054b = gVar.f1001a < 1280 && gVar.f1002b < 1280;
        if (this.f1054b) {
            i = 2;
        }
        this.h = new com.tencent.liteav.videoencoder.b(i);
        Context context = this.f1053a;
        if (!this.f1054b) {
            i2 = 2;
        }
        this.i = new c(context, i2);
        i iVar = this.l;
        if (!iVar.r) {
            iVar.f();
            this.i.a(this.l.o);
        }
    }

    @Override // com.tencent.liteav.e.e
    protected void d() {
        k.a().f979a = i.a().o;
        j.a().a(0);
        this.p.post(new Runnable() { // from class: com.tencent.liteav.e.ad.1
            @Override // java.lang.Runnable
            public void run() {
                if (ad.this.n != null) {
                    a.c cVar = new a.c();
                    cVar.f1205a = 0;
                    cVar.f1206b = "Generate Complete";
                    ad.this.n.a(cVar);
                }
            }
        });
    }

    @Override // com.tencent.liteav.e.e
    protected void a(final long j) {
        this.p.post(new Runnable() { // from class: com.tencent.liteav.e.ad.2
            @Override // java.lang.Runnable
            public void run() {
                if (ad.this.n != null) {
                    long j2 = ad.this.l.k;
                    if (j2 > 0) {
                        ad.this.n.a((((float) (j - com.tencent.liteav.c.c.a().f())) * 1.0f) / ((float) j2));
                    }
                }
            }
        });
    }

    protected void f() {
        long g = com.tencent.liteav.c.c.a().g() - com.tencent.liteav.c.c.a().f();
        if (g <= 0) {
            g = this.c.c();
        }
        h.a().a(g);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        a.c cVar = new a.c();
        cVar.f1205a = 0;
        cVar.f1206b = "Generate Complete";
        this.n.a(cVar);
        TXCLog.i("VideoProcessGenerate", "===onProcessComplete===");
    }

    @Override // com.tencent.liteav.e.e
    public void c() {
        super.c();
        this.q = null;
    }
}
