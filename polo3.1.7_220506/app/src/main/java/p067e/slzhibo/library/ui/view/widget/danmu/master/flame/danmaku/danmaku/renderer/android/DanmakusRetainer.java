package p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.renderer.android;

import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.BaseDanmaku;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.IDanmakus;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.IDisplayer;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.android.Danmakus;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.util.DanmakuUtils;

/* renamed from: e.t.a.h.f.k.n.a.a.a.b.c.c.b */
/* loaded from: classes2.dex */
public class DanmakusRetainer {

    /* renamed from: a */
    public AbstractC5882e f19542a = null;

    /* renamed from: b */
    public AbstractC5882e f19543b = null;

    /* renamed from: c */
    public AbstractC5882e f19544c = null;

    /* renamed from: d */
    public AbstractC5882e f19545d = null;

    /* compiled from: DanmakusRetainer.java */
    /* renamed from: e.t.a.h.f.k.n.a.a.a.b.c.c.b$d */
    /* loaded from: classes2.dex */
    public static class C5881d extends C5879c {
        public C5881d() {
            super();
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p378c.p379c.DanmakusRetainer.C5879c
        /* renamed from: a */
        public boolean mo2247a(boolean z, BaseDanmaku dVar, IDisplayer mVar, float f, BaseDanmaku dVar2, BaseDanmaku dVar3) {
            return f + dVar.f19337p > ((float) mVar.getHeight());
        }
    }

    /* compiled from: DanmakusRetainer.java */
    /* renamed from: e.t.a.h.f.k.n.a.a.a.b.c.c.b$e */
    /* loaded from: classes2.dex */
    public interface AbstractC5882e {
        /* renamed from: a */
        void mo2246a(BaseDanmaku dVar, IDisplayer mVar, AbstractC5884g gVar);

        void clear();
    }

    /* compiled from: DanmakusRetainer.java */
    /* renamed from: e.t.a.h.f.k.n.a.a.a.b.c.c.b$f */
    /* loaded from: classes2.dex */
    public static class C5883f {

        /* renamed from: a */
        public int f19570a;

        /* renamed from: b */
        public BaseDanmaku f19571b;

        /* renamed from: c */
        public BaseDanmaku f19572c;

        /* renamed from: d */
        public BaseDanmaku f19573d;

        /* renamed from: e */
        public BaseDanmaku f19574e;

        /* renamed from: f */
        public BaseDanmaku f19575f;

        /* renamed from: g */
        public boolean f19576g;

        /* renamed from: h */
        public boolean f19577h;

        /* renamed from: i */
        public boolean f19578i;

        public C5883f() {
            this.f19570a = 0;
            this.f19571b = null;
            this.f19572c = null;
            this.f19573d = null;
            this.f19574e = null;
            this.f19575f = null;
            this.f19576g = false;
            this.f19577h = false;
            this.f19578i = false;
        }
    }

    /* compiled from: DanmakusRetainer.java */
    /* renamed from: e.t.a.h.f.k.n.a.a.a.b.c.c.b$g */
    /* loaded from: classes2.dex */
    public interface AbstractC5884g {
        /* renamed from: a */
        boolean mo2245a(BaseDanmaku dVar, float f, int i, boolean z);
    }

    public DanmakusRetainer(boolean z) {
        m2254a(z);
    }

    /* renamed from: a */
    public void m2254a(boolean z) {
        AbstractC5882e eVar;
        this.f19542a = z ? new C5877b() : new C5879c();
        if (z) {
            eVar = new C5877b();
        } else {
            eVar = new C5879c();
        }
        this.f19543b = eVar;
        if (this.f19544c == null) {
            this.f19544c = new C5881d();
        }
        if (this.f19545d == null) {
            this.f19545d = new C5877b();
        }
    }

    /* renamed from: b */
    public void m2253b() {
        m2256a();
    }

    /* renamed from: a */
    public void m2255a(BaseDanmaku dVar, IDisplayer mVar, AbstractC5884g gVar) {
        int k = dVar.mo2420k();
        if (k == 1) {
            this.f19542a.mo2246a(dVar, mVar, gVar);
        } else if (k == 4) {
            this.f19545d.mo2246a(dVar, mVar, gVar);
        } else if (k == 5) {
            this.f19544c.mo2246a(dVar, mVar, gVar);
        } else if (k == 6) {
            this.f19543b.mo2246a(dVar, mVar, gVar);
        } else if (k == 7) {
            dVar.mo2429a(mVar, 0.0f, 0.0f);
        }
    }

    /* renamed from: a */
    public void m2256a() {
        AbstractC5882e eVar = this.f19542a;
        if (eVar != null) {
            eVar.clear();
        }
        AbstractC5882e eVar2 = this.f19543b;
        if (eVar2 != null) {
            eVar2.clear();
        }
        AbstractC5882e eVar3 = this.f19544c;
        if (eVar3 != null) {
            eVar3.clear();
        }
        AbstractC5882e eVar4 = this.f19545d;
        if (eVar4 != null) {
            eVar4.clear();
        }
    }

    /* compiled from: DanmakusRetainer.java */
    /* renamed from: e.t.a.h.f.k.n.a.a.a.b.c.c.b$b */
    /* loaded from: classes2.dex */
    public static class C5877b extends C5881d {

        /* renamed from: d */
        public C5878a f19546d;

        /* renamed from: e */
        public Danmakus f19547e;

        /* compiled from: DanmakusRetainer.java */
        /* renamed from: e.t.a.h.f.k.n.a.a.a.b.c.c.b$b$a */
        /* loaded from: classes2.dex */
        public class C5878a extends IDanmakus.AbstractC5859b<BaseDanmaku, C5883f> {

            /* renamed from: a */
            public IDisplayer f19548a;

            /* renamed from: b */
            public int f19549b = 0;

            /* renamed from: c */
            public BaseDanmaku f19550c = null;

            /* renamed from: d */
            public BaseDanmaku f19551d = null;

            /* renamed from: e */
            public BaseDanmaku f19552e = null;

            /* renamed from: f */
            public boolean f19553f = false;

            /* renamed from: g */
            public float f19554g;

            public C5878a() {
            }

            @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.IDanmakus.AbstractC5859b
            /* renamed from: b */
            public void mo2249b() {
                this.f19549b = 0;
                this.f19551d = null;
                this.f19550c = null;
                this.f19553f = false;
            }

            /* renamed from: c */
            public C5883f m2251c() {
                C5883f fVar = new C5883f();
                fVar.f19570a = this.f19549b;
                fVar.f19572c = this.f19551d;
                fVar.f19575f = this.f19550c;
                fVar.f19578i = this.f19553f;
                return fVar;
            }

            /* renamed from: a  reason: avoid collision after fix types in other method */
            public int mo2219a(BaseDanmaku dVar) {
                if (C5877b.this.f19557b) {
                    return 1;
                }
                this.f19549b++;
                if (dVar == this.f19552e) {
                    this.f19550c = null;
                    this.f19553f = false;
                    return 1;
                }
                if (this.f19551d == null) {
                    this.f19551d = dVar;
                    if (this.f19551d.mo2424c() != this.f19548a.getHeight()) {
                        return 1;
                    }
                }
                if (this.f19554g < this.f19548a.mo2381g()) {
                    this.f19550c = null;
                    return 1;
                }
                IDisplayer mVar = this.f19548a;
                BaseDanmaku dVar2 = this.f19552e;
                this.f19553f = DanmakuUtils.m2238a(mVar, dVar, dVar2, dVar2.m2462e(), this.f19552e.m2460i().f19348a);
                if (!this.f19553f) {
                    this.f19550c = dVar;
                    return 1;
                }
                this.f19554g = (dVar.mo2421j() - this.f19548a.mo2389c()) - this.f19552e.f19337p;
                return 0;
            }
        }

        public C5877b() {
            super();
            this.f19546d = new C5878a();
            this.f19547e = new Danmakus(2);
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p378c.p379c.DanmakusRetainer.C5879c, p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p378c.p379c.DanmakusRetainer.AbstractC5882e
        /* renamed from: a */
        public void mo2246a(BaseDanmaku dVar, IDisplayer mVar, AbstractC5884g gVar) {
            boolean z;
            BaseDanmaku dVar2;
            float f;
            boolean z2;
            int i;
            BaseDanmaku dVar3;
            if (!dVar.m2454q()) {
                boolean s = dVar.mo2451s();
                float j = s ? dVar.mo2421j() : -1.0f;
                boolean z3 = true;
                int i2 = 0;
                boolean z4 = !s && !this.f19547e.isEmpty();
                if (j < mVar.mo2381g()) {
                    j = mVar.getHeight() - dVar.f19337p;
                }
                if (!s) {
                    this.f19557b = false;
                    C5878a aVar = this.f19546d;
                    aVar.f19554g = j;
                    aVar.f19548a = mVar;
                    aVar.f19552e = dVar;
                    this.f19547e.mo2330b(aVar);
                    C5883f c = this.f19546d.m2251c();
                    f = this.f19546d.f19554g;
                    if (c != null) {
                        int i3 = c.f19570a;
                        BaseDanmaku dVar4 = c.f19572c;
                        BaseDanmaku dVar5 = c.f19575f;
                        boolean z5 = c.f19577h;
                        i = i3;
                        z3 = c.f19578i;
                        dVar3 = dVar4;
                        dVar2 = dVar5;
                        z = z5;
                    } else {
                        z = s;
                        z3 = z4;
                        dVar3 = null;
                        dVar2 = null;
                        i = 0;
                    }
                    z2 = mo2247a(false, dVar, mVar, f, dVar3, null);
                    if (z2) {
                        f = mVar.getHeight() - dVar.f19337p;
                        i2 = 1;
                    } else {
                        if (f >= mVar.mo2381g()) {
                            z3 = false;
                        }
                        i2 = dVar2 != null ? i - 1 : i;
                    }
                } else {
                    z = s;
                    f = j;
                    z3 = z4;
                    dVar2 = null;
                    z2 = false;
                }
                if (gVar == null || !gVar.mo2245a(dVar, f, i2, z3)) {
                    if (z2) {
                        clear();
                    }
                    dVar.mo2429a(mVar, dVar.mo2423f(), f);
                    if (!z) {
                        this.f19547e.mo2337a(dVar2);
                        this.f19547e.mo2327c(dVar);
                    }
                }
            }
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p378c.p379c.DanmakusRetainer.C5879c, p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p378c.p379c.DanmakusRetainer.AbstractC5882e
        public void clear() {
            this.f19557b = true;
            this.f19547e.clear();
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p378c.p379c.DanmakusRetainer.C5881d, p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p378c.p379c.DanmakusRetainer.C5879c
        /* renamed from: a */
        public boolean mo2247a(boolean z, BaseDanmaku dVar, IDisplayer mVar, float f, BaseDanmaku dVar2, BaseDanmaku dVar3) {
            if (f >= mVar.mo2381g()) {
                return (dVar2 == null || dVar2.mo2424c() == ((float) mVar.getHeight())) ? false : true;
            }
            return true;
        }
    }

    /* compiled from: DanmakusRetainer.java */
    /* renamed from: e.t.a.h.f.k.n.a.a.a.b.c.c.b$c */
    /* loaded from: classes2.dex */
    public static class C5879c implements AbstractC5882e {

        /* renamed from: a */
        public Danmakus f19556a;

        /* renamed from: b */
        public boolean f19557b;

        /* renamed from: c */
        public C5880a f19558c;

        /* compiled from: DanmakusRetainer.java */
        /* renamed from: e.t.a.h.f.k.n.a.a.a.b.c.c.b$c$a */
        /* loaded from: classes2.dex */
        public class C5880a extends IDanmakus.AbstractC5859b<BaseDanmaku, C5883f> {

            /* renamed from: a */
            public IDisplayer f19559a;

            /* renamed from: b */
            public int f19560b = 0;

            /* renamed from: c */
            public BaseDanmaku f19561c = null;

            /* renamed from: d */
            public BaseDanmaku f19562d = null;

            /* renamed from: e */
            public BaseDanmaku f19563e = null;

            /* renamed from: f */
            public BaseDanmaku f19564f = null;

            /* renamed from: g */
            public BaseDanmaku f19565g = null;

            /* renamed from: h */
            public boolean f19566h = false;

            /* renamed from: i */
            public boolean f19567i = false;

            /* renamed from: j */
            public boolean f19568j = false;

            public C5880a() {
            }

            @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.IDanmakus.AbstractC5859b
            /* renamed from: b */
            public void mo2249b() {
                this.f19560b = 0;
                this.f19564f = null;
                this.f19563e = null;
                this.f19562d = null;
                this.f19561c = null;
                this.f19568j = false;
                this.f19567i = false;
                this.f19566h = false;
            }

            /* renamed from: c */
            public C5883f m2248c() {
                C5883f fVar = new C5883f();
                fVar.f19570a = this.f19560b;
                fVar.f19572c = this.f19562d;
                fVar.f19571b = this.f19561c;
                fVar.f19573d = this.f19563e;
                fVar.f19574e = this.f19564f;
                fVar.f19576g = this.f19566h;
                fVar.f19577h = this.f19567i;
                fVar.f19578i = this.f19568j;
                return fVar;
            }

            /* renamed from: a  reason: avoid collision after fix types in other method */
            public int mo2219a(BaseDanmaku dVar) {
                if (C5879c.this.f19557b) {
                    return 1;
                }
                this.f19560b++;
                if (dVar == this.f19565g) {
                    this.f19561c = dVar;
                    this.f19563e = null;
                    this.f19567i = true;
                    this.f19568j = false;
                    return 1;
                }
                if (this.f19562d == null) {
                    this.f19562d = dVar;
                }
                if (this.f19565g.f19337p + dVar.mo2421j() > this.f19559a.getHeight()) {
                    this.f19566h = true;
                    return 1;
                }
                BaseDanmaku dVar2 = this.f19564f;
                if (dVar2 == null) {
                    this.f19564f = dVar;
                } else if (dVar2.mo2422g() >= dVar.mo2422g()) {
                    this.f19564f = dVar;
                }
                IDisplayer mVar = this.f19559a;
                BaseDanmaku dVar3 = this.f19565g;
                this.f19568j = DanmakuUtils.m2238a(mVar, dVar, dVar3, dVar3.m2462e(), this.f19565g.m2460i().f19348a);
                if (!this.f19568j) {
                    this.f19561c = dVar;
                    return 1;
                }
                this.f19563e = dVar;
                return 0;
            }
        }

        public C5879c() {
            this.f19556a = new Danmakus(1);
            this.f19557b = false;
            this.f19558c = new C5880a();
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p378c.p379c.DanmakusRetainer.AbstractC5882e
        /* renamed from: a */
        public void mo2246a(BaseDanmaku dVar, IDisplayer mVar, AbstractC5884g gVar) {
            BaseDanmaku dVar2;
            boolean z;
            boolean z2;
            int i;
            BaseDanmaku dVar3;
            BaseDanmaku dVar4;
            BaseDanmaku dVar5;
            BaseDanmaku dVar6;
            boolean z3;
            boolean z4;
            boolean z5;
            if (!dVar.m2454q()) {
                float f = mVar.mo2381g();
                boolean s = dVar.mo2451s();
                int i2 = 1;
                boolean z6 = false;
                boolean z7 = !s && !this.f19556a.isEmpty();
                int c = mVar.mo2389c();
                if (!s) {
                    this.f19557b = false;
                    C5880a aVar = this.f19558c;
                    aVar.f19559a = mVar;
                    aVar.f19565g = dVar;
                    this.f19556a.mo2330b(aVar);
                    C5883f c2 = this.f19558c.m2248c();
                    if (c2 != null) {
                        int i3 = c2.f19570a;
                        dVar6 = c2.f19571b;
                        dVar5 = c2.f19572c;
                        dVar4 = c2.f19573d;
                        dVar3 = c2.f19574e;
                        boolean z8 = c2.f19576g;
                        z2 = c2.f19577h;
                        z4 = c2.f19578i;
                        i = i3;
                        z3 = z8;
                    } else {
                        z2 = s;
                        z4 = z7;
                        dVar6 = null;
                        dVar5 = null;
                        dVar4 = null;
                        dVar3 = null;
                        z3 = false;
                        i = 0;
                    }
                    if (dVar6 != null) {
                        if (dVar4 != null) {
                            f = dVar4.mo2424c() + c;
                        } else {
                            f = dVar6.mo2421j();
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
                        f = dVar3.mo2421j();
                        dVar2 = null;
                        z5 = false;
                        z6 = false;
                    } else if (dVar4 != null) {
                        f = dVar4.mo2424c() + c;
                        z6 = z2;
                        z5 = true;
                        z7 = false;
                        dVar2 = null;
                    } else if (dVar5 != null) {
                        z7 = z4;
                        f = dVar5.mo2421j();
                        dVar2 = dVar5;
                        z5 = true;
                        z6 = false;
                    } else {
                        f = mVar.mo2381g();
                        z7 = z4;
                        z6 = z2;
                        z5 = true;
                        dVar2 = null;
                    }
                    z = z5 ? mo2247a(z3, dVar, mVar, f, dVar5, dVar4) : false;
                    if (z) {
                        f = mVar.mo2381g();
                        z7 = true;
                    } else {
                        i2 = dVar2 != null ? i - 1 : i;
                    }
                    if (f != mVar.mo2381g()) {
                    }
                } else {
                    z6 = s;
                    dVar2 = null;
                    z = false;
                    i2 = 0;
                }
                if (gVar == null || !gVar.mo2245a(dVar, f, i2, z7)) {
                    if (z) {
                        clear();
                    }
                    dVar.mo2429a(mVar, dVar.mo2423f(), f);
                    if (!z6) {
                        this.f19556a.mo2337a(dVar2);
                        this.f19556a.mo2327c(dVar);
                    }
                }
            }
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p378c.p379c.DanmakusRetainer.AbstractC5882e
        public void clear() {
            this.f19557b = true;
            this.f19556a.clear();
        }

        /* renamed from: a */
        public boolean mo2247a(boolean z, BaseDanmaku dVar, IDisplayer mVar, float f, BaseDanmaku dVar2, BaseDanmaku dVar3) {
            if (f >= mVar.mo2381g()) {
                return (dVar2 != null && dVar2.mo2421j() > 0.0f) || f + dVar.f19337p > ((float) mVar.getHeight());
            }
            return true;
        }
    }
}
