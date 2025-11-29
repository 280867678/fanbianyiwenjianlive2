package com.tencent.liteav.e;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.c.k;
import com.tencent.liteav.d.g;
import com.tencent.liteav.i.a;
import com.tencent.liteav.i.b;
import com.tencent.liteav.muxer.c;

/* compiled from: VideoEditGenerate.java */
/* loaded from: classes3.dex */
public class y extends e {
    private b.c n;
    private b.AbstractC0084b o;
    private Handler p = new Handler(Looper.getMainLooper());

    public y(Context context) {
        super(context);
    }

    public void a(b.c cVar) {
        this.n = cVar;
    }

    public void a(b.AbstractC0084b bVar) {
        this.o = bVar;
    }

    @Override // com.tencent.liteav.e.e
    public void a() {
        int i = 0;
        int i2 = 1;
        if (k.a().d() == 1) {
            a(k.a().f979a);
            if (k.a().e() != 0) {
                if (this.n != null) {
                    a.c cVar = new a.c();
                    cVar.f1205a = 0;
                    cVar.f1206b = "Generate Fail,Cause: Video Source Path illegal : " + k.a().f979a;
                    TXCLog.d("VideoEditGenerate", "onGenerateComplete");
                    this.n.a(cVar);
                    return;
                }
                return;
            }
        } else if (k.a().d() == 2) {
            a(k.a().b(), k.a().c());
        }
        if (!this.l.b()) {
            this.l.g();
            super.a();
            g gVar = this.l.h;
            this.f1054b = gVar.f1001a < 1280 && gVar.f1002b < 1280;
            if (this.f1054b) {
                i2 = 2;
            }
            this.h = new com.tencent.liteav.videoencoder.b(i2);
            Context context = this.f1053a;
            if (!this.f1054b) {
                i = 2;
            }
            this.i = new c(context, i);
            this.i.a(this.l.i);
            this.k.a(this.m);
        }
    }

    @Override // com.tencent.liteav.e.e
    public void b() {
        super.b();
        this.k.a((t) null);
    }

    @Override // com.tencent.liteav.e.e
    protected void d() {
        n.a().b();
        this.p.post(new Runnable() { // from class: com.tencent.liteav.e.y.1
            @Override // java.lang.Runnable
            public void run() {
                if (y.this.n != null) {
                    a.c cVar = new a.c();
                    cVar.f1205a = 0;
                    cVar.f1206b = "Generate Complete";
                    TXCLog.d("VideoEditGenerate", "===onGenerateComplete===");
                    y.this.n.a(cVar);
                }
            }
        });
    }

    @Override // com.tencent.liteav.e.e
    protected void a(final long j) {
        this.p.post(new Runnable() { // from class: com.tencent.liteav.e.y.2
            @Override // java.lang.Runnable
            public void run() {
                if (y.this.n != null) {
                    long j2 = y.this.l.k;
                    if (j2 > 0) {
                        float f = (((float) (j - com.tencent.liteav.c.c.a().f())) * 1.0f) / ((float) j2);
                        TXCLog.d("VideoEditGenerate", "onGenerateProgress timestamp:" + j + ",progress:" + f + ",duration:" + j2);
                        y.this.n.a(f);
                    }
                }
            }
        });
    }

    @Override // com.tencent.liteav.e.e
    protected int a(int i, int i2, int i3, long j) {
        b.AbstractC0084b bVar = this.o;
        return bVar != null ? bVar.a(i, i2, i3, j) : i;
    }

    @Override // com.tencent.liteav.e.e
    protected void e() {
        b.AbstractC0084b bVar = this.o;
        if (bVar != null) {
            bVar.a();
        }
    }
}
