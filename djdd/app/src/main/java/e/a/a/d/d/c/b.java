package e.a.a.d.d.c;

import com.yalantis.ucrop.view.CropImageView;
import e.a.a.d.b.m;
import e.a.a.d.b.n;

/* compiled from: DanmakusRetainer.java */
/* loaded from: classes.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    private e f11378a = null;

    /* renamed from: b  reason: collision with root package name */
    private e f11379b = null;

    /* renamed from: c  reason: collision with root package name */
    private e f11380c = null;

    /* renamed from: d  reason: collision with root package name */
    private e f11381d = null;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DanmakusRetainer.java */
    /* loaded from: classes.dex */
    public static class d extends c {
        private d() {
            super();
        }

        @Override // e.a.a.d.d.c.b.c
        protected boolean a(boolean z, e.a.a.d.b.d dVar, n nVar, float f2, e.a.a.d.b.d dVar2, e.a.a.d.b.d dVar3) {
            return f2 + dVar.q > ((float) nVar.getHeight());
        }
    }

    /* compiled from: DanmakusRetainer.java */
    /* loaded from: classes.dex */
    public interface e {
        void a(e.a.a.d.b.d dVar, n nVar, g gVar);

        void clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DanmakusRetainer.java */
    /* loaded from: classes.dex */
    public static class f {

        /* renamed from: a  reason: collision with root package name */
        public int f11406a;

        /* renamed from: b  reason: collision with root package name */
        public e.a.a.d.b.d f11407b;

        /* renamed from: c  reason: collision with root package name */
        public e.a.a.d.b.d f11408c;

        /* renamed from: d  reason: collision with root package name */
        public e.a.a.d.b.d f11409d;

        /* renamed from: e  reason: collision with root package name */
        public e.a.a.d.b.d f11410e;

        /* renamed from: f  reason: collision with root package name */
        public e.a.a.d.b.d f11411f;

        /* renamed from: g  reason: collision with root package name */
        public boolean f11412g;

        /* renamed from: h  reason: collision with root package name */
        public boolean f11413h;

        /* renamed from: i  reason: collision with root package name */
        public boolean f11414i;

        private f() {
            this.f11406a = 0;
            this.f11407b = null;
            this.f11408c = null;
            this.f11409d = null;
            this.f11410e = null;
            this.f11411f = null;
            this.f11412g = false;
            this.f11413h = false;
            this.f11414i = false;
        }
    }

    /* compiled from: DanmakusRetainer.java */
    /* loaded from: classes.dex */
    public interface g {
        boolean a(e.a.a.d.b.d dVar, float f2, int i2, boolean z);
    }

    public b(boolean z) {
        a(z);
    }

    public void a(boolean z) {
        e eVar;
        this.f11378a = z ? new C0322b() : new c();
        if (z) {
            eVar = new C0322b();
        } else {
            eVar = new c();
        }
        this.f11379b = eVar;
        if (this.f11380c == null) {
            this.f11380c = new d();
        }
        if (this.f11381d == null) {
            this.f11381d = new C0322b();
        }
    }

    public void b() {
        a();
    }

    public void a(e.a.a.d.b.d dVar, n nVar, g gVar) {
        int k2 = dVar.k();
        if (k2 == 1) {
            this.f11378a.a(dVar, nVar, gVar);
        } else if (k2 == 4) {
            this.f11381d.a(dVar, nVar, gVar);
        } else if (k2 == 5) {
            this.f11380c.a(dVar, nVar, gVar);
        } else if (k2 == 6) {
            this.f11379b.a(dVar, nVar, gVar);
        } else if (k2 == 7) {
            dVar.a(nVar, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO);
        }
    }

    public void a() {
        e eVar = this.f11378a;
        if (eVar != null) {
            eVar.clear();
        }
        e eVar2 = this.f11379b;
        if (eVar2 != null) {
            eVar2.clear();
        }
        e eVar3 = this.f11380c;
        if (eVar3 != null) {
            eVar3.clear();
        }
        e eVar4 = this.f11381d;
        if (eVar4 != null) {
            eVar4.clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DanmakusRetainer.java */
    /* renamed from: e.a.a.d.d.c.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0322b extends d {

        /* renamed from: d  reason: collision with root package name */
        protected a f11382d;

        /* renamed from: e  reason: collision with root package name */
        protected e.a.a.d.b.s.f f11383e;

        /* compiled from: DanmakusRetainer.java */
        /* renamed from: e.a.a.d.d.c.b$b$a */
        /* loaded from: classes.dex */
        protected class a extends m.b<e.a.a.d.b.d, f> {

            /* renamed from: a  reason: collision with root package name */
            public n f11384a;

            /* renamed from: b  reason: collision with root package name */
            int f11385b = 0;

            /* renamed from: c  reason: collision with root package name */
            public e.a.a.d.b.d f11386c = null;

            /* renamed from: d  reason: collision with root package name */
            public e.a.a.d.b.d f11387d = null;

            /* renamed from: e  reason: collision with root package name */
            public e.a.a.d.b.d f11388e = null;

            /* renamed from: f  reason: collision with root package name */
            boolean f11389f = false;

            /* renamed from: g  reason: collision with root package name */
            float f11390g;

            protected a() {
            }

            @Override // e.a.a.d.b.m.b
            public void b() {
                this.f11385b = 0;
                this.f11387d = null;
                this.f11386c = null;
                this.f11389f = false;
            }

            public int a(e.a.a.d.b.d dVar) {
                if (C0322b.this.f11393b) {
                    return 1;
                }
                this.f11385b++;
                if (dVar == this.f11388e) {
                    this.f11386c = null;
                    this.f11389f = false;
                    return 1;
                }
                if (this.f11387d == null) {
                    this.f11387d = dVar;
                    if (this.f11387d.c() != this.f11384a.getHeight()) {
                        return 1;
                    }
                }
                if (this.f11390g < this.f11384a.g()) {
                    this.f11386c = null;
                    return 1;
                }
                n nVar = this.f11384a;
                e.a.a.d.b.d dVar2 = this.f11388e;
                this.f11389f = e.a.a.d.e.a.a(nVar, dVar, dVar2, dVar2.e(), this.f11388e.i().f11220a);
                if (!this.f11389f) {
                    this.f11386c = dVar;
                    return 1;
                }
                this.f11390g = (dVar.j() - this.f11384a.c()) - this.f11388e.q;
                return 0;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // e.a.a.d.b.m.b
            public f c() {
                f fVar = new f();
                fVar.f11406a = this.f11385b;
                fVar.f11408c = this.f11387d;
                fVar.f11411f = this.f11386c;
                fVar.f11414i = this.f11389f;
                return fVar;
            }
        }

        private C0322b() {
            super();
            this.f11382d = new a();
            this.f11383e = new e.a.a.d.b.s.f(2);
        }

        @Override // e.a.a.d.d.c.b.c, e.a.a.d.d.c.b.e
        public void a(e.a.a.d.b.d dVar, n nVar, g gVar) {
            boolean z;
            e.a.a.d.b.d dVar2;
            float f2;
            boolean z2;
            int i2;
            e.a.a.d.b.d dVar3;
            if (!dVar.q()) {
                boolean s = dVar.s();
                float j2 = s ? dVar.j() : -1.0f;
                boolean z3 = true;
                int i3 = 0;
                boolean z4 = !s && !this.f11383e.isEmpty();
                if (j2 < nVar.g()) {
                    j2 = nVar.getHeight() - dVar.q;
                }
                if (!s) {
                    this.f11393b = false;
                    a aVar = this.f11382d;
                    aVar.f11390g = j2;
                    aVar.f11384a = nVar;
                    aVar.f11388e = dVar;
                    this.f11383e.b(aVar);
                    f c2 = this.f11382d.c();
                    f2 = this.f11382d.f11390g;
                    if (c2 != null) {
                        int i4 = c2.f11406a;
                        e.a.a.d.b.d dVar4 = c2.f11408c;
                        e.a.a.d.b.d dVar5 = c2.f11411f;
                        boolean z5 = c2.f11413h;
                        i2 = i4;
                        z3 = c2.f11414i;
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
                    z2 = a(false, dVar, nVar, f2, dVar3, null);
                    if (z2) {
                        f2 = nVar.getHeight() - dVar.q;
                        i3 = 1;
                    } else {
                        if (f2 >= nVar.g()) {
                            z3 = false;
                        }
                        i3 = dVar2 != null ? i2 - 1 : i2;
                    }
                } else {
                    z = s;
                    f2 = j2;
                    z3 = z4;
                    dVar2 = null;
                    z2 = false;
                }
                if (gVar == null || !gVar.a(dVar, f2, i3, z3)) {
                    if (z2) {
                        clear();
                    }
                    dVar.a(nVar, dVar.f(), f2);
                    if (!z) {
                        this.f11383e.a(dVar2);
                        this.f11383e.b(dVar);
                    }
                }
            }
        }

        @Override // e.a.a.d.d.c.b.c, e.a.a.d.d.c.b.e
        public void clear() {
            this.f11393b = true;
            this.f11383e.clear();
        }

        @Override // e.a.a.d.d.c.b.d, e.a.a.d.d.c.b.c
        protected boolean a(boolean z, e.a.a.d.b.d dVar, n nVar, float f2, e.a.a.d.b.d dVar2, e.a.a.d.b.d dVar3) {
            if (f2 >= nVar.g()) {
                return (dVar2 == null || dVar2.c() == ((float) nVar.getHeight())) ? false : true;
            }
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DanmakusRetainer.java */
    /* loaded from: classes.dex */
    public static class c implements e {

        /* renamed from: a  reason: collision with root package name */
        protected e.a.a.d.b.s.f f11392a;

        /* renamed from: b  reason: collision with root package name */
        protected boolean f11393b;

        /* renamed from: c  reason: collision with root package name */
        protected a f11394c;

        /* compiled from: DanmakusRetainer.java */
        /* loaded from: classes.dex */
        protected class a extends m.b<e.a.a.d.b.d, f> {

            /* renamed from: a  reason: collision with root package name */
            public n f11395a;

            /* renamed from: b  reason: collision with root package name */
            int f11396b = 0;

            /* renamed from: c  reason: collision with root package name */
            public e.a.a.d.b.d f11397c = null;

            /* renamed from: d  reason: collision with root package name */
            public e.a.a.d.b.d f11398d = null;

            /* renamed from: e  reason: collision with root package name */
            public e.a.a.d.b.d f11399e = null;

            /* renamed from: f  reason: collision with root package name */
            public e.a.a.d.b.d f11400f = null;

            /* renamed from: g  reason: collision with root package name */
            public e.a.a.d.b.d f11401g = null;

            /* renamed from: h  reason: collision with root package name */
            boolean f11402h = false;

            /* renamed from: i  reason: collision with root package name */
            boolean f11403i = false;

            /* renamed from: j  reason: collision with root package name */
            boolean f11404j = false;

            protected a() {
            }

            @Override // e.a.a.d.b.m.b
            public void b() {
                this.f11396b = 0;
                this.f11400f = null;
                this.f11399e = null;
                this.f11398d = null;
                this.f11397c = null;
                this.f11404j = false;
                this.f11403i = false;
                this.f11402h = false;
            }

            public int a(e.a.a.d.b.d dVar) {
                if (c.this.f11393b) {
                    return 1;
                }
                this.f11396b++;
                if (dVar == this.f11401g) {
                    this.f11397c = dVar;
                    this.f11399e = null;
                    this.f11403i = true;
                    this.f11404j = false;
                    return 1;
                }
                if (this.f11398d == null) {
                    this.f11398d = dVar;
                }
                if (this.f11401g.q + dVar.j() > this.f11395a.getHeight()) {
                    this.f11402h = true;
                    return 1;
                }
                e.a.a.d.b.d dVar2 = this.f11400f;
                if (dVar2 == null) {
                    this.f11400f = dVar;
                } else if (dVar2.g() >= dVar.g()) {
                    this.f11400f = dVar;
                }
                n nVar = this.f11395a;
                e.a.a.d.b.d dVar3 = this.f11401g;
                this.f11404j = e.a.a.d.e.a.a(nVar, dVar, dVar3, dVar3.e(), this.f11401g.i().f11220a);
                if (!this.f11404j) {
                    this.f11397c = dVar;
                    return 1;
                }
                this.f11399e = dVar;
                return 0;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // e.a.a.d.b.m.b
            public f c() {
                f fVar = new f();
                fVar.f11406a = this.f11396b;
                fVar.f11408c = this.f11398d;
                fVar.f11407b = this.f11397c;
                fVar.f11409d = this.f11399e;
                fVar.f11410e = this.f11400f;
                fVar.f11412g = this.f11402h;
                fVar.f11413h = this.f11403i;
                fVar.f11414i = this.f11404j;
                return fVar;
            }
        }

        private c() {
            this.f11392a = new e.a.a.d.b.s.f(1);
            this.f11393b = false;
            this.f11394c = new a();
        }

        @Override // e.a.a.d.d.c.b.e
        public void a(e.a.a.d.b.d dVar, n nVar, g gVar) {
            e.a.a.d.b.d dVar2;
            boolean z;
            boolean z2;
            int i2;
            e.a.a.d.b.d dVar3;
            e.a.a.d.b.d dVar4;
            e.a.a.d.b.d dVar5;
            e.a.a.d.b.d dVar6;
            boolean z3;
            boolean z4;
            boolean z5;
            if (!dVar.q()) {
                float f2 = nVar.g();
                boolean s = dVar.s();
                int i3 = 1;
                boolean z6 = false;
                boolean z7 = !s && !this.f11392a.isEmpty();
                int c2 = nVar.c();
                if (!s) {
                    this.f11393b = false;
                    a aVar = this.f11394c;
                    aVar.f11395a = nVar;
                    aVar.f11401g = dVar;
                    this.f11392a.b(aVar);
                    f c3 = this.f11394c.c();
                    if (c3 != null) {
                        int i4 = c3.f11406a;
                        dVar6 = c3.f11407b;
                        dVar5 = c3.f11408c;
                        dVar4 = c3.f11409d;
                        dVar3 = c3.f11410e;
                        boolean z8 = c3.f11412g;
                        z2 = c3.f11413h;
                        z4 = c3.f11414i;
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
                        f2 = nVar.g();
                        z7 = z4;
                        z6 = z2;
                        z5 = true;
                        dVar2 = null;
                    }
                    z = z5 ? a(z3, dVar, nVar, f2, dVar5, dVar4) : false;
                    if (z) {
                        f2 = nVar.g();
                        z7 = true;
                    } else {
                        i3 = dVar2 != null ? i2 - 1 : i2;
                    }
                    if (f2 != nVar.g()) {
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
                    dVar.a(nVar, dVar.f(), f2);
                    if (!z6) {
                        this.f11392a.a(dVar2);
                        this.f11392a.b(dVar);
                    }
                }
            }
        }

        @Override // e.a.a.d.d.c.b.e
        public void clear() {
            this.f11393b = true;
            this.f11392a.clear();
        }

        protected boolean a(boolean z, e.a.a.d.b.d dVar, n nVar, float f2, e.a.a.d.b.d dVar2, e.a.a.d.b.d dVar3) {
            if (f2 >= nVar.g()) {
                return (dVar2 != null && dVar2.j() > CropImageView.DEFAULT_ASPECT_RATIO) || f2 + dVar.q > ((float) nVar.getHeight());
            }
            return true;
        }
    }
}
