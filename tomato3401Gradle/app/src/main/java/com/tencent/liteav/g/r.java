package com.tencent.liteav.g;

import android.content.Context;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.Looper;
import android.view.Surface;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.d.e;
import com.tencent.liteav.d.g;
import com.tencent.liteav.e.b;
import com.tencent.liteav.e.i;
import com.tencent.liteav.e.l;
import com.tencent.liteav.f.b;
import com.tencent.liteav.i.a;
import com.tencent.liteav.i.c;
import java.util.List;

/* compiled from: VideoJoinPreview.java */
/* loaded from: classes3.dex */
public class r {

    /* renamed from: b  reason: collision with root package name */
    private o f1180b;
    private q d;
    private b f;
    private boolean g;
    private List<Surface> h;
    private c.b i;

    /* renamed from: a  reason: collision with root package name */
    private final String f1179a = "VideoJoinPreview";
    private c j = new c() { // from class: com.tencent.liteav.g.r.1
        @Override // com.tencent.liteav.g.c
        public void a(e eVar, i iVar) {
            if (r.this.f1180b != null) {
                r.this.f1180b.a(eVar, iVar);
            }
        }
    };
    private a k = new a() { // from class: com.tencent.liteav.g.r.2
        @Override // com.tencent.liteav.g.a
        public void a(e eVar, i iVar) {
            if (r.this.f != null) {
                r.this.f.a(eVar);
            }
        }
    };
    private d l = new d() { // from class: com.tencent.liteav.g.r.3
        @Override // com.tencent.liteav.g.d
        public void a(List<Surface> list) {
            TXCLog.i("VideoJoinPreview", "onSurfaceTextureAvailable, mStartPlay = " + r.this.g);
            r.this.h = list;
            if (r.this.d != null) {
                r.this.d.a();
                r.this.d.b();
                r.this.d.a(r.this.m);
            }
            if (r.this.g) {
                r.this.e();
            }
        }

        @Override // com.tencent.liteav.g.d
        public void a(int i, int i2) {
            if (r.this.d != null) {
                g gVar = new g();
                gVar.f1001a = i;
                gVar.f1002b = i2;
                r.this.d.a(gVar);
            }
        }

        @Override // com.tencent.liteav.g.d
        public void b(List<Surface> list) {
            TXCLog.i("VideoJoinPreview", "onSurfaceTextureDestroy");
            r.this.h = null;
            if (r.this.d != null) {
                r.this.d.c();
                r.this.d.d();
                r.this.d.a((l) null);
            }
        }

        @Override // com.tencent.liteav.g.d
        public int a(int i, float[] fArr, e eVar) {
            if (eVar.p()) {
                r.this.f();
                return 0;
            }
            if (r.this.d != null) {
                r.this.d.a(fArr);
                r.this.d.a(i, eVar);
                r.this.a(eVar.e());
            }
            return 0;
        }
    };
    private l m = new l() { // from class: com.tencent.liteav.g.r.4
        @Override // com.tencent.liteav.e.l
        public int b(int i, e eVar) {
            return i;
        }

        @Override // com.tencent.liteav.e.l
        public void a(int i, e eVar) {
            if (r.this.f1180b != null) {
                r.this.f1180b.a(i, r.this.f1180b.a(), r.this.f1180b.b());
            }
        }
    };
    private i n = new i() { // from class: com.tencent.liteav.g.r.5
        @Override // com.tencent.liteav.e.i
        public void a(e eVar) {
            if (eVar != null && eVar.b() != null) {
                if (eVar.p()) {
                    r.this.f();
                    return;
                }
                if (r.this.e != null) {
                    r.this.e.a(eVar);
                }
                if (r.this.f != null) {
                    r.this.f.i();
                }
            }
        }
    };
    private b.a o = new b.a() { // from class: com.tencent.liteav.g.r.6
        @Override // com.tencent.liteav.e.b.a
        public void a(int i) {
            r.this.c.a(i <= 5);
        }
    };
    private Handler p = new Handler(Looper.getMainLooper());
    private m c = new m();
    private com.tencent.liteav.e.b e = new com.tencent.liteav.e.b();

    public r(Context context) {
        this.f1180b = new o(context);
        this.f1180b.a(this.l);
        this.d = new q(context);
    }

    public void a(c.b bVar) {
        this.i = bVar;
    }

    public void a(a.f fVar) {
        this.f1180b.a(fVar);
    }

    public void a() {
        this.g = true;
        TXCLog.i("VideoJoinPreview", "startPlay mStartPlay:" + this.g);
        if (this.h != null) {
            e();
        }
    }

    public void b() {
        this.g = false;
        TXCLog.i("VideoJoinPreview", "stopPlay mStartPlay false");
        m mVar = this.c;
        if (mVar != null) {
            mVar.b();
            this.c.a((c) null);
            this.c.a((a) null);
        }
        com.tencent.liteav.f.b bVar = this.f;
        if (bVar != null) {
            bVar.d();
            this.f.a((i) null);
            this.f.b();
            this.f = null;
        }
        com.tencent.liteav.e.b bVar2 = this.e;
        if (bVar2 != null) {
            bVar2.a((b.a) null);
            this.e.d();
        }
        o oVar = this.f1180b;
        if (oVar != null) {
            oVar.d();
        }
    }

    public void c() {
        this.g = false;
        m mVar = this.c;
        if (mVar != null) {
            mVar.c();
        }
        com.tencent.liteav.e.b bVar = this.e;
        if (bVar != null) {
            bVar.a();
        }
    }

    public void d() {
        this.g = true;
        m mVar = this.c;
        if (mVar != null) {
            mVar.d();
        }
        com.tencent.liteav.e.b bVar = this.e;
        if (bVar != null) {
            bVar.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        TXCLog.i("VideoJoinPreview", "startPlayInternal");
        g gVar = new g();
        gVar.f1001a = this.f1180b.a();
        gVar.f1002b = this.f1180b.b();
        this.d.a(gVar);
        this.f = new com.tencent.liteav.f.b();
        this.f.a();
        this.f.a(this.n);
        MediaFormat g = t.a().g();
        this.f.a(g);
        this.e.a(g);
        this.e.a(this.o);
        this.e.c();
        this.c.a(t.a().c());
        this.c.a(this.j);
        this.c.a(this.k);
        this.c.a();
        this.f1180b.c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        this.p.post(new Runnable() { // from class: com.tencent.liteav.g.r.7
            @Override // java.lang.Runnable
            public void run() {
                if (r.this.i != null) {
                    r.this.i.a();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final long j) {
        this.p.post(new Runnable() { // from class: com.tencent.liteav.g.r.8
            @Override // java.lang.Runnable
            public void run() {
                if (r.this.i != null) {
                    r.this.i.a((int) j);
                }
            }
        });
    }
}
