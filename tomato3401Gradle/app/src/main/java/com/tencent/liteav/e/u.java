package com.tencent.liteav.e;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.c.h;
import com.tencent.liteav.c.i;
import com.tencent.liteav.c.k;
import com.tencent.liteav.i.a;
import com.tencent.liteav.i.b;

/* compiled from: VideoAverageThumbnailGenerate.java */
/* loaded from: classes3.dex */
public class u extends e {
    private b.e n;
    private b.a o;
    private Handler p = new Handler(Looper.getMainLooper());
    private s q = new s() { // from class: com.tencent.liteav.e.u.1
        @Override // com.tencent.liteav.e.s
        public void a(int i, long j, Bitmap bitmap) {
            u.this.c.p();
            if (u.this.o != null) {
                u.this.o.a(i, j / 1000, bitmap);
            }
            int c = h.a().c();
            if (c == 0) {
                u.this.b();
                if (u.this.n != null) {
                    u.this.g();
                    return;
                }
                return;
            }
            final float f = ((i + 1) * 1.0f) / c;
            TXCLog.i("VideoAverageThumbnailGenerate", "index:" + i + ",count= " + c + ",progress:" + f);
            u.this.p.post(new Runnable() { // from class: com.tencent.liteav.e.u.1.1
                @Override // java.lang.Runnable
                public void run() {
                    if (f >= 1.0f) {
                        u.this.b();
                    }
                    if (u.this.n != null) {
                        u.this.n.a(f);
                        if (f >= 1.0f) {
                            u.this.g();
                            TXCLog.i("VideoAverageThumbnailGenerate", "===onProcessComplete===");
                        }
                    }
                }
            });
        }
    };

    @Override // com.tencent.liteav.e.e
    protected int a(int i, int i2, int i3, long j) {
        return i;
    }

    @Override // com.tencent.liteav.e.e
    protected void a(long j) {
    }

    @Override // com.tencent.liteav.e.e
    protected void d() {
    }

    @Override // com.tencent.liteav.e.e
    protected void e() {
    }

    public u(Context context) {
        super(context);
        this.c = new af();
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
    }

    protected void f() {
        h.a().a(this.c.c());
        this.c.a(h.a().b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        i.a().n = true;
        a.c cVar = new a.c();
        cVar.f1205a = 0;
        cVar.f1206b = "Generate Complete";
        this.n.a(cVar);
    }

    @Override // com.tencent.liteav.e.e
    public void c() {
        com.tencent.liteav.f.k kVar = this.f;
        if (kVar != null) {
            kVar.a((s) null);
        }
        this.q = null;
        super.c();
    }

    public void b(boolean z) {
        d dVar = this.c;
        if (dVar != null) {
            dVar.a(z);
        }
    }
}
