package e.t.a.h.f.k.n.a.a.a.b.c.c;

import e.t.a.h.f.k.n.a.a.a.b.a.l;
import e.t.a.h.f.k.n.a.a.a.b.a.m;

/* compiled from: DanmakusRetainer.java */
/* loaded from: classes2.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public e f13484a = null;

    /* renamed from: b  reason: collision with root package name */
    public e f13485b = null;

    /* renamed from: c  reason: collision with root package name */
    public e f13486c = null;

    /* renamed from: d  reason: collision with root package name */
    public e f13487d = null;

    /* compiled from: DanmakusRetainer.java */
    /* loaded from: classes2.dex */
    public static class d extends c {
        public d() {
            super();
        }

        @Override // e.t.a.h.f.k.n.a.a.a.b.c.c.b.c
        public boolean a(boolean z, e.t.a.h.f.k.n.a.a.a.b.a.d dVar, m mVar, float f2, e.t.a.h.f.k.n.a.a.a.b.a.d dVar2, e.t.a.h.f.k.n.a.a.a.b.a.d dVar3) {
            return f2 + dVar.p > ((float) mVar.getHeight());
        }
    }

    /* compiled from: DanmakusRetainer.java */
    /* loaded from: classes2.dex */
    public interface e {
        void a(e.t.a.h.f.k.n.a.a.a.b.a.d dVar, m mVar, g gVar);

        void clear();
    }

    /* compiled from: DanmakusRetainer.java */
    /* loaded from: classes2.dex */
    public static class f {

        /* renamed from: a  reason: collision with root package name */
        public int f13510a;

        /* renamed from: b  reason: collision with root package name */
        public e.t.a.h.f.k.n.a.a.a.b.a.d f13511b;

        /* renamed from: c  reason: collision with root package name */
        public e.t.a.h.f.k.n.a.a.a.b.a.d f13512c;

        /* renamed from: d  reason: collision with root package name */
        public e.t.a.h.f.k.n.a.a.a.b.a.d f13513d;

        /* renamed from: e  reason: collision with root package name */
        public e.t.a.h.f.k.n.a.a.a.b.a.d f13514e;

        /* renamed from: f  reason: collision with root package name */
        public e.t.a.h.f.k.n.a.a.a.b.a.d f13515f;

        /* renamed from: g  reason: collision with root package name */
        public boolean f13516g;

        /* renamed from: h  reason: collision with root package name */
        public boolean f13517h;

        /* renamed from: i  reason: collision with root package name */
        public boolean f13518i;

        public f() {
            this.f13510a = 0;
            this.f13511b = null;
            this.f13512c = null;
            this.f13513d = null;
            this.f13514e = null;
            this.f13515f = null;
            this.f13516g = false;
            this.f13517h = false;
            this.f13518i = false;
        }
    }

    /* compiled from: DanmakusRetainer.java */
    /* loaded from: classes2.dex */
    public interface g {
        boolean a(e.t.a.h.f.k.n.a.a.a.b.a.d dVar, float f2, int i2, boolean z);
    }

    public b(boolean z) {
        a(z);
    }

    public void a(boolean z) {
        e eVar;
        this.f13484a = z ? new C0152b() : new c();
        if (z) {
            eVar = new C0152b();
        } else {
            eVar = new c();
        }
        this.f13485b = eVar;
        if (this.f13486c == null) {
            this.f13486c = new d();
        }
        if (this.f13487d == null) {
            this.f13487d = new C0152b();
        }
    }

    public void b() {
        a();
    }

    public void a(e.t.a.h.f.k.n.a.a.a.b.a.d dVar, m mVar, g gVar) {
        int k = dVar.k();
        if (k == 1) {
            this.f13484a.a(dVar, mVar, gVar);
        } else if (k == 4) {
            this.f13487d.a(dVar, mVar, gVar);
        } else if (k == 5) {
            this.f13486c.a(dVar, mVar, gVar);
        } else if (k == 6) {
            this.f13485b.a(dVar, mVar, gVar);
        } else if (k == 7) {
            dVar.a(mVar, 0.0f, 0.0f);
        }
    }

    public void a() {
        e eVar = this.f13484a;
        if (eVar != null) {
            eVar.clear();
        }
        e eVar2 = this.f13485b;
        if (eVar2 != null) {
            eVar2.clear();
        }
        e eVar3 = this.f13486c;
        if (eVar3 != null) {
            eVar3.clear();
        }
        e eVar4 = this.f13487d;
        if (eVar4 != null) {
            eVar4.clear();
        }
    }

    /* compiled from: DanmakusRetainer.java */
    /* renamed from: e.t.a.h.f.k.n.a.a.a.b.c.c.b$b  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static class C0152b extends d {

        /* renamed from: d  reason: collision with root package name */
        public a f13488d;

        /* renamed from: e  reason: collision with root package name */
        public e.t.a.h.f.k.n.a.a.a.b.a.r.e f13489e;

        /* compiled from: DanmakusRetainer.java */
        /* renamed from: e.t.a.h.f.k.n.a.a.a.b.c.c.b$b$a */
        /* loaded from: classes2.dex */
        public class a extends l.b<e.t.a.h.f.k.n.a.a.a.b.a.d, f> {

            /* renamed from: a  reason: collision with root package name */
            public m f13490a;

            /* renamed from: b  reason: collision with root package name */
            public int f13491b = 0;

            /* renamed from: c  reason: collision with root package name */
            public e.t.a.h.f.k.n.a.a.a.b.a.d f13492c = null;

            /* renamed from: d  reason: collision with root package name */
            public e.t.a.h.f.k.n.a.a.a.b.a.d f13493d = null;

            /* renamed from: e  reason: collision with root package name */
            public e.t.a.h.f.k.n.a.a.a.b.a.d f13494e = null;

            /* renamed from: f  reason: collision with root package name */
            public boolean f13495f = false;

            /* renamed from: g  reason: collision with root package name */
            public float f13496g;

            public a() {
            }

            @Override // e.t.a.h.f.k.n.a.a.a.b.a.l.b
            public void b() {
                this.f13491b = 0;
                this.f13493d = null;
                this.f13492c = null;
                this.f13495f = false;
            }

            public f c() {
                f fVar = new f();
                fVar.f13510a = this.f13491b;
                fVar.f13512c = this.f13493d;
                fVar.f13515f = this.f13492c;
                fVar.f13518i = this.f13495f;
                return fVar;
            }

            public int a(e.t.a.h.f.k.n.a.a.a.b.a.d dVar) {
                if (C0152b.this.f13499b) {
                    return 1;
                }
                this.f13491b++;
                if (dVar == this.f13494e) {
                    this.f13492c = null;
                    this.f13495f = false;
                    return 1;
                }
                if (this.f13493d == null) {
                    this.f13493d = dVar;
                    if (this.f13493d.c() != this.f13490a.getHeight()) {
                        return 1;
                    }
                }
                if (this.f13496g < this.f13490a.g()) {
                    this.f13492c = null;
                    return 1;
                }
                m mVar = this.f13490a;
                e.t.a.h.f.k.n.a.a.a.b.a.d dVar2 = this.f13494e;
                this.f13495f = e.t.a.h.f.k.n.a.a.a.b.d.a.a(mVar, dVar, dVar2, dVar2.e(), this.f13494e.i().f13360a);
                if (!this.f13495f) {
                    this.f13492c = dVar;
                    return 1;
                }
                this.f13496g = (dVar.j() - this.f13490a.c()) - this.f13494e.p;
                return 0;
            }
        }

        public C0152b() {
            super();
            this.f13488d = new a();
            this.f13489e = new e.t.a.h.f.k.n.a.a.a.b.a.r.e(2);
        }

        @Override // e.t.a.h.f.k.n.a.a.a.b.c.c.b.c, e.t.a.h.f.k.n.a.a.a.b.c.c.b.e
        public void a(e.t.a.h.f.k.n.a.a.a.b.a.d dVar, m mVar, g gVar) {
            boolean z;
            e.t.a.h.f.k.n.a.a.a.b.a.d dVar2;
            float f2;
            boolean z2;
            int i2;
            e.t.a.h.f.k.n.a.a.a.b.a.d dVar3;
            if (!dVar.q()) {
                boolean s = dVar.s();
                float j = s ? dVar.j() : -1.0f;
                boolean z3 = true;
                int i3 = 0;
                boolean z4 = !s && !this.f13489e.isEmpty();
                if (j < mVar.g()) {
                    j = mVar.getHeight() - dVar.p;
                }
                if (!s) {
                    this.f13499b = false;
                    a aVar = this.f13488d;
                    aVar.f13496g = j;
                    aVar.f13490a = mVar;
                    aVar.f13494e = dVar;
                    this.f13489e.b(aVar);
                    f c2 = this.f13488d.c();
                    f2 = this.f13488d.f13496g;
                    if (c2 != null) {
                        int i4 = c2.f13510a;
                        e.t.a.h.f.k.n.a.a.a.b.a.d dVar4 = c2.f13512c;
                        e.t.a.h.f.k.n.a.a.a.b.a.d dVar5 = c2.f13515f;
                        boolean z5 = c2.f13517h;
                        i2 = i4;
                        z3 = c2.f13518i;
                        dVar3 = dVar4;
                        dVar2 = dVar5;
                        z = z5;
                    } else {
                        z = s;
                        z3 = z4;
                        dVar3 = null;
                        dVar2 = null;
                        i2 = 0;
                    }
                    z2 = a(false, dVar, mVar, f2, dVar3, null);
                    if (z2) {
                        f2 = mVar.getHeight() - dVar.p;
                        i3 = 1;
                    } else {
                        if (f2 >= mVar.g()) {
                            z3 = false;
                        }
                        i3 = dVar2 != null ? i2 - 1 : i2;
                    }
                } else {
                    z = s;
                    f2 = j;
                    z3 = z4;
                    dVar2 = null;
                    z2 = false;
                }
                if (gVar == null || !gVar.a(dVar, f2, i3, z3)) {
                    if (z2) {
                        clear();
                    }
                    dVar.a(mVar, dVar.f(), f2);
                    if (!z) {
                        this.f13489e.a(dVar2);
                        this.f13489e.c(dVar);
                    }
                }
            }
        }

        @Override // e.t.a.h.f.k.n.a.a.a.b.c.c.b.c, e.t.a.h.f.k.n.a.a.a.b.c.c.b.e
        public void clear() {
            this.f13499b = true;
            this.f13489e.clear();
        }

        @Override // e.t.a.h.f.k.n.a.a.a.b.c.c.b.d, e.t.a.h.f.k.n.a.a.a.b.c.c.b.c
        public boolean a(boolean z, e.t.a.h.f.k.n.a.a.a.b.a.d dVar, m mVar, float f2, e.t.a.h.f.k.n.a.a.a.b.a.d dVar2, e.t.a.h.f.k.n.a.a.a.b.a.d dVar3) {
            if (f2 >= mVar.g()) {
                return (dVar2 == null || dVar2.c() == ((float) mVar.getHeight())) ? false : true;
            }
            return true;
        }
    }

    /* compiled from: DanmakusRetainer.java */
    /* loaded from: classes2.dex */
    public static class c implements e {

        /* renamed from: a  reason: collision with root package name */
        public e.t.a.h.f.k.n.a.a.a.b.a.r.e f13498a;

        /* renamed from: b  reason: collision with root package name */
        public boolean f13499b;

        /* renamed from: c  reason: collision with root package name */
        public a f13500c;

        /* compiled from: DanmakusRetainer.java */
        /* loaded from: classes2.dex */
        public class a extends l.b<e.t.a.h.f.k.n.a.a.a.b.a.d, f> {

            /* renamed from: a  reason: collision with root package name */
            public m f13501a;

            /* renamed from: b  reason: collision with root package name */
            public int f13502b = 0;

            /* renamed from: c  reason: collision with root package name */
            public e.t.a.h.f.k.n.a.a.a.b.a.d f13503c = null;

            /* renamed from: d  reason: collision with root package name */
            public e.t.a.h.f.k.n.a.a.a.b.a.d f13504d = null;

            /* renamed from: e  reason: collision with root package name */
            public e.t.a.h.f.k.n.a.a.a.b.a.d f13505e = null;

            /* renamed from: f  reason: collision with root package name */
            public e.t.a.h.f.k.n.a.a.a.b.a.d f13506f = null;

            /* renamed from: g  reason: collision with root package name */
            public e.t.a.h.f.k.n.a.a.a.b.a.d f13507g = null;

            /* renamed from: h  reason: collision with root package name */
            public boolean f13508h = false;

            /* renamed from: i  reason: collision with root package name */
            public boolean f13509i = false;
            public boolean j = false;

            public a() {
            }

            @Override // e.t.a.h.f.k.n.a.a.a.b.a.l.b
            public void b() {
                this.f13502b = 0;
                this.f13506f = null;
                this.f13505e = null;
                this.f13504d = null;
                this.f13503c = null;
                this.j = false;
                this.f13509i = false;
                this.f13508h = false;
            }

            public f c() {
                f fVar = new f();
                fVar.f13510a = this.f13502b;
                fVar.f13512c = this.f13504d;
                fVar.f13511b = this.f13503c;
                fVar.f13513d = this.f13505e;
                fVar.f13514e = this.f13506f;
                fVar.f13516g = this.f13508h;
                fVar.f13517h = this.f13509i;
                fVar.f13518i = this.j;
                return fVar;
            }

            public int a(e.t.a.h.f.k.n.a.a.a.b.a.d dVar) {
                if (c.this.f13499b) {
                    return 1;
                }
                this.f13502b++;
                if (dVar == this.f13507g) {
                    this.f13503c = dVar;
                    this.f13505e = null;
                    this.f13509i = true;
                    this.j = false;
                    return 1;
                }
                if (this.f13504d == null) {
                    this.f13504d = dVar;
                }
                if (this.f13507g.p + dVar.j() > this.f13501a.getHeight()) {
                    this.f13508h = true;
                    return 1;
                }
                e.t.a.h.f.k.n.a.a.a.b.a.d dVar2 = this.f13506f;
                if (dVar2 == null) {
                    this.f13506f = dVar;
                } else if (dVar2.g() >= dVar.g()) {
                    this.f13506f = dVar;
                }
                m mVar = this.f13501a;
                e.t.a.h.f.k.n.a.a.a.b.a.d dVar3 = this.f13507g;
                this.j = e.t.a.h.f.k.n.a.a.a.b.d.a.a(mVar, dVar, dVar3, dVar3.e(), this.f13507g.i().f13360a);
                if (!this.j) {
                    this.f13503c = dVar;
                    return 1;
                }
                this.f13505e = dVar;
                return 0;
            }
        }

        public c() {
            this.f13498a = new e.t.a.h.f.k.n.a.a.a.b.a.r.e(1);
            this.f13499b = false;
            this.f13500c = new a();
        }

        @Override // e.t.a.h.f.k.n.a.a.a.b.c.c.b.e
        public void a(e.t.a.h.f.k.n.a.a.a.b.a.d dVar, m mVar, g gVar) {
            e.t.a.h.f.k.n.a.a.a.b.a.d dVar2;
            boolean z;
            boolean z2;
            int i2;
            e.t.a.h.f.k.n.a.a.a.b.a.d dVar3;
            e.t.a.h.f.k.n.a.a.a.b.a.d dVar4;
            e.t.a.h.f.k.n.a.a.a.b.a.d dVar5;
            e.t.a.h.f.k.n.a.a.a.b.a.d dVar6;
            boolean z3;
            boolean z4;
            boolean z5;
            if (!dVar.q()) {
                float f2 = mVar.g();
                boolean s = dVar.s();
                int i3 = 1;
                boolean z6 = false;
                boolean z7 = !s && !this.f13498a.isEmpty();
                int c2 = mVar.c();
                if (!s) {
                    this.f13499b = false;
                    a aVar = this.f13500c;
                    aVar.f13501a = mVar;
                    aVar.f13507g = dVar;
                    this.f13498a.b(aVar);
                    f c3 = this.f13500c.c();
                    if (c3 != null) {
                        int i4 = c3.f13510a;
                        dVar6 = c3.f13511b;
                        dVar5 = c3.f13512c;
                        dVar4 = c3.f13513d;
                        dVar3 = c3.f13514e;
                        boolean z8 = c3.f13516g;
                        z2 = c3.f13517h;
                        z4 = c3.f13518i;
                        i2 = i4;
                        z3 = z8;
                    } else {
                        z2 = s;
                        z4 = z7;
                        dVar6 = null;
                        dVar5 = null;
                        dVar4 = null;
                        dVar3 = null;
                        z3 = false;
                        i2 = 0;
                    }
                    if (dVar6 != null) {
                        if (dVar4 != null) {
                            f2 = dVar4.c() + c2;
                        } else {
                            f2 = dVar6.j();
                        }
                        z7 = z4;
                        if (dVar6 != dVar) {
                            dVar2 = dVar6;
                            z5 = true;
                            z6 = false;
                        }
                        z6 = z2;
                        z5 = true;
                        dVar2 = null;
                    } else if (z3 && dVar3 != null) {
                        z7 = z4;
                        f2 = dVar3.j();
                        dVar2 = null;
                        z5 = false;
                        z6 = false;
                    } else if (dVar4 != null) {
                        f2 = dVar4.c() + c2;
                        z6 = z2;
                        z5 = true;
                        z7 = false;
                        dVar2 = null;
                    } else if (dVar5 != null) {
                        z7 = z4;
                        f2 = dVar5.j();
                        dVar2 = dVar5;
                        z5 = true;
                        z6 = false;
                    } else {
                        f2 = mVar.g();
                        z7 = z4;
                        z6 = z2;
                        z5 = true;
                        dVar2 = null;
                    }
                    z = z5 ? a(z3, dVar, mVar, f2, dVar5, dVar4) : false;
                    if (z) {
                        f2 = mVar.g();
                        z7 = true;
                    } else {
                        i3 = dVar2 != null ? i2 - 1 : i2;
                    }
                    if (f2 != mVar.g()) {
                    }
                } else {
                    z6 = s;
                    dVar2 = null;
                    z = false;
                    i3 = 0;
                }
                if (gVar == null || !gVar.a(dVar, f2, i3, z7)) {
                    if (z) {
                        clear();
                    }
                    dVar.a(mVar, dVar.f(), f2);
                    if (!z6) {
                        this.f13498a.a(dVar2);
                        this.f13498a.c(dVar);
                    }
                }
            }
        }

        @Override // e.t.a.h.f.k.n.a.a.a.b.c.c.b.e
        public void clear() {
            this.f13499b = true;
            this.f13498a.clear();
        }

        public boolean a(boolean z, e.t.a.h.f.k.n.a.a.a.b.a.d dVar, m mVar, float f2, e.t.a.h.f.k.n.a.a.a.b.a.d dVar2, e.t.a.h.f.k.n.a.a.a.b.a.d dVar3) {
            if (f2 >= mVar.g()) {
                return (dVar2 != null && dVar2.j() > 0.0f) || f2 + dVar.p > ((float) mVar.getHeight());
            }
            return true;
        }
    }
}
