package master.flame.danmaku.danmaku.p517b.p518a;

import master.flame.danmaku.danmaku.model.AbstractC19894d;
import master.flame.danmaku.danmaku.model.AbstractC19903m;
import master.flame.danmaku.danmaku.model.AbstractC19910n;
import master.flame.danmaku.danmaku.model.android.C19884e;
import master.flame.danmaku.danmaku.p519c.C19863a;

/* renamed from: master.flame.danmaku.danmaku.b.a.b */
/* loaded from: classes.dex */
public class C19852b {

    /* renamed from: a */
    private AbstractC19859d f60665a = null;

    /* renamed from: b */
    private AbstractC19859d f60666b = null;

    /* renamed from: c */
    private AbstractC19859d f60667c = null;

    /* renamed from: d */
    private AbstractC19859d f60668d = null;

    /* renamed from: master.flame.danmaku.danmaku.b.a.b$d */
    /* loaded from: classes.dex */
    public interface AbstractC19859d {
        /* renamed from: a */
        void mo9120a();

        /* renamed from: a */
        void mo9119a(AbstractC19894d dVar, AbstractC19910n nVar, AbstractC19861f fVar);
    }

    /* renamed from: master.flame.danmaku.danmaku.b.a.b$f */
    /* loaded from: classes.dex */
    public interface AbstractC19861f {
        /* renamed from: a */
        boolean mo9118a(AbstractC19894d dVar, float f, int i, boolean z);
    }

    public C19852b(boolean z) {
        m9127a(z);
    }

    /* renamed from: a */
    public void m9127a(boolean z) {
        AbstractC19859d dVar;
        this.f60665a = z ? new C19854a() : new C19856b();
        if (z) {
            dVar = new C19854a();
        } else {
            dVar = new C19856b();
        }
        this.f60666b = dVar;
        if (this.f60667c == null) {
            this.f60667c = new C19858c();
        }
        if (this.f60668d == null) {
            this.f60668d = new C19854a();
        }
    }

    /* renamed from: a */
    public void m9128a(AbstractC19894d dVar, AbstractC19910n nVar, AbstractC19861f fVar) {
        int o = dVar.mo8812o();
        if (o == 1) {
            this.f60665a.mo9119a(dVar, nVar, fVar);
        } else if (o == 4) {
            this.f60668d.mo9119a(dVar, nVar, fVar);
        } else if (o == 5) {
            this.f60667c.mo9119a(dVar, nVar, fVar);
        } else if (o == 6) {
            this.f60666b.mo9119a(dVar, nVar, fVar);
        } else if (o == 7) {
            dVar.mo8821a(nVar, 0.0f, 0.0f);
        }
    }

    /* renamed from: a */
    public void m9130a() {
        AbstractC19859d dVar = this.f60665a;
        if (dVar != null) {
            dVar.mo9120a();
        }
        AbstractC19859d dVar2 = this.f60666b;
        if (dVar2 != null) {
            dVar2.mo9120a();
        }
        AbstractC19859d dVar3 = this.f60667c;
        if (dVar3 != null) {
            dVar3.mo9120a();
        }
        AbstractC19859d dVar4 = this.f60668d;
        if (dVar4 != null) {
            dVar4.mo9120a();
        }
    }

    /* renamed from: b */
    public void m9126b() {
        m9130a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: master.flame.danmaku.danmaku.b.a.b$e */
    /* loaded from: classes.dex */
    public static class C19860e {

        /* renamed from: a */
        public int f60693a;

        /* renamed from: b */
        public AbstractC19894d f60694b;

        /* renamed from: c */
        public AbstractC19894d f60695c;

        /* renamed from: d */
        public AbstractC19894d f60696d;

        /* renamed from: e */
        public AbstractC19894d f60697e;

        /* renamed from: f */
        public AbstractC19894d f60698f;

        /* renamed from: g */
        public boolean f60699g;

        /* renamed from: h */
        public boolean f60700h;

        /* renamed from: i */
        public boolean f60701i;

        private C19860e() {
            this.f60693a = 0;
            this.f60694b = null;
            this.f60695c = null;
            this.f60696d = null;
            this.f60697e = null;
            this.f60698f = null;
            this.f60699g = false;
            this.f60700h = false;
            this.f60701i = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: master.flame.danmaku.danmaku.b.a.b$b */
    /* loaded from: classes.dex */
    public static class C19856b implements AbstractC19859d {

        /* renamed from: c */
        protected C19884e f60679c;

        /* renamed from: d */
        protected boolean f60680d;

        /* renamed from: e */
        protected C19857a f60681e;

        /* renamed from: master.flame.danmaku.danmaku.b.a.b$b$a */
        /* loaded from: classes.dex */
        protected class C19857a extends AbstractC19903m.AbstractC19905b<AbstractC19894d, C19860e> {

            /* renamed from: a */
            public AbstractC19910n f60682a;

            /* renamed from: b */
            int f60683b = 0;

            /* renamed from: c */
            public AbstractC19894d f60684c = null;

            /* renamed from: d */
            public AbstractC19894d f60685d = null;

            /* renamed from: e */
            public AbstractC19894d f60686e = null;

            /* renamed from: f */
            public AbstractC19894d f60687f = null;

            /* renamed from: g */
            public AbstractC19894d f60688g = null;

            /* renamed from: h */
            boolean f60689h = false;

            /* renamed from: i */
            boolean f60690i = false;

            /* renamed from: n */
            boolean f60691n = false;

            protected C19857a() {
            }

            @Override // master.flame.danmaku.danmaku.model.AbstractC19903m.AbstractC19905b
            /* renamed from: c */
            public void mo8861c() {
                this.f60683b = 0;
                this.f60687f = null;
                this.f60686e = null;
                this.f60685d = null;
                this.f60684c = null;
                this.f60691n = false;
                this.f60690i = false;
                this.f60689h = false;
            }

            /* renamed from: a  reason: avoid collision after fix types in other method */
            public int mo8721a(AbstractC19894d dVar) {
                if (C19856b.this.f60680d) {
                    return 1;
                }
                this.f60683b++;
                if (dVar == this.f60688g) {
                    this.f60684c = dVar;
                    this.f60686e = null;
                    this.f60690i = true;
                    this.f60691n = false;
                    return 1;
                }
                if (this.f60685d == null) {
                    this.f60685d = dVar;
                }
                if (this.f60688g.f60862A + dVar.mo8815l() > this.f60682a.mo8845f()) {
                    this.f60689h = true;
                    return 1;
                }
                AbstractC19894d dVar2 = this.f60687f;
                if (dVar2 == null) {
                    this.f60687f = dVar;
                } else if (dVar2.mo8814m() >= dVar.mo8814m()) {
                    this.f60687f = dVar;
                }
                AbstractC19910n nVar = this.f60682a;
                AbstractC19894d dVar3 = this.f60688g;
                this.f60691n = C19863a.m9104a(nVar, dVar, dVar3, dVar3.m8925a(), this.f60688g.m8903p().f60900a);
                if (!this.f60691n) {
                    this.f60684c = dVar;
                    return 1;
                }
                this.f60686e = dVar;
                return 0;
            }

            /* renamed from: a */
            public C19860e mo8862b() {
                C19860e eVar = new C19860e();
                eVar.f60693a = this.f60683b;
                eVar.f60695c = this.f60685d;
                eVar.f60694b = this.f60684c;
                eVar.f60696d = this.f60686e;
                eVar.f60697e = this.f60687f;
                eVar.f60699g = this.f60689h;
                eVar.f60700h = this.f60690i;
                eVar.f60701i = this.f60691n;
                return eVar;
            }
        }

        private C19856b() {
            this.f60679c = new C19884e(1);
            this.f60680d = false;
            this.f60681e = new C19857a();
        }

        @Override // master.flame.danmaku.danmaku.p517b.p518a.C19852b.AbstractC19859d
        /* renamed from: a */
        public void mo9119a(AbstractC19894d dVar, AbstractC19910n nVar, AbstractC19861f fVar) {
            AbstractC19894d dVar2;
            boolean z;
            boolean z2;
            int i;
            AbstractC19894d dVar3;
            AbstractC19894d dVar4;
            AbstractC19894d dVar5;
            AbstractC19894d dVar6;
            boolean z3;
            boolean z4;
            boolean z5;
            boolean z6;
            boolean z7;
            if (!dVar.m8907g()) {
                float f = nVar.mo8836o();
                boolean e = dVar.mo8898e();
                int i2 = 1;
                boolean z8 = false;
                boolean z9 = !e && !this.f60679c.mo8866e();
                int n = nVar.mo8837n();
                if (!e) {
                    this.f60680d = false;
                    C19857a aVar = this.f60681e;
                    aVar.f60682a = nVar;
                    aVar.f60688g = dVar;
                    this.f60679c.mo8875a(aVar);
                    C19860e a = this.f60681e.mo8862b();
                    if (a != null) {
                        int i3 = a.f60693a;
                        dVar6 = a.f60694b;
                        dVar5 = a.f60695c;
                        dVar4 = a.f60696d;
                        dVar3 = a.f60697e;
                        boolean z10 = a.f60699g;
                        z2 = a.f60700h;
                        z4 = a.f60701i;
                        i = i3;
                        z3 = z10;
                    } else {
                        z2 = e;
                        z4 = z9;
                        dVar6 = null;
                        dVar5 = null;
                        dVar4 = null;
                        dVar3 = null;
                        z3 = false;
                        i = 0;
                    }
                    if (dVar6 != null) {
                        if (dVar4 != null) {
                            f = dVar4.mo8813n() + n;
                        } else {
                            f = dVar6.mo8815l();
                        }
                        if (dVar6 != dVar) {
                            z5 = z4;
                            dVar2 = dVar6;
                            z7 = true;
                            z6 = false;
                        } else {
                            z5 = z4;
                            z6 = z2;
                            z7 = true;
                            dVar2 = null;
                        }
                    } else if (z3 && dVar3 != null) {
                        z5 = z4;
                        f = dVar3.mo8815l();
                        dVar2 = null;
                        z7 = false;
                        z6 = false;
                    } else if (dVar4 != null) {
                        f = dVar4.mo8813n() + n;
                        z6 = z2;
                        z7 = true;
                        z5 = false;
                        dVar2 = null;
                    } else if (dVar5 != null) {
                        z5 = z4;
                        f = dVar5.mo8815l();
                        dVar2 = dVar5;
                        z7 = true;
                        z6 = false;
                    } else {
                        f = nVar.mo8836o();
                        z5 = z4;
                        z6 = z2;
                        z7 = true;
                        dVar2 = null;
                    }
                    z = z7 ? mo9121a(z3, dVar, nVar, f, dVar5, dVar4) : false;
                    if (z) {
                        f = nVar.mo8836o();
                        z9 = true;
                    } else {
                        i2 = dVar2 != null ? i - 1 : i;
                        z9 = z5;
                    }
                    if (f != nVar.mo8836o()) {
                        z8 = z6;
                    }
                } else {
                    z8 = e;
                    dVar2 = null;
                    z = false;
                    i2 = 0;
                }
                if (fVar == null || !fVar.mo9118a(dVar, f, i2, z9)) {
                    if (z) {
                        mo9120a();
                    }
                    dVar.mo8821a(nVar, dVar.mo8816k(), f);
                    if (!z8) {
                        this.f60679c.mo8871b(dVar2);
                        this.f60679c.mo8876a(dVar);
                    }
                }
            }
        }

        /* renamed from: a */
        protected boolean mo9121a(boolean z, AbstractC19894d dVar, AbstractC19910n nVar, float f, AbstractC19894d dVar2, AbstractC19894d dVar3) {
            if (f >= nVar.mo8836o()) {
                return (dVar2 != null && dVar2.mo8815l() > 0.0f) || f + dVar.f60862A > ((float) nVar.mo8845f());
            }
            return true;
        }

        @Override // master.flame.danmaku.danmaku.p517b.p518a.C19852b.AbstractC19859d
        /* renamed from: a */
        public void mo9120a() {
            this.f60680d = true;
            this.f60679c.mo8873b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: master.flame.danmaku.danmaku.b.a.b$c */
    /* loaded from: classes.dex */
    public static class C19858c extends C19856b {
        private C19858c() {
            super();
        }

        @Override // master.flame.danmaku.danmaku.p517b.p518a.C19852b.C19856b
        /* renamed from: a */
        protected boolean mo9121a(boolean z, AbstractC19894d dVar, AbstractC19910n nVar, float f, AbstractC19894d dVar2, AbstractC19894d dVar3) {
            return f + dVar.f60862A > ((float) nVar.mo8845f());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: master.flame.danmaku.danmaku.b.a.b$a */
    /* loaded from: classes.dex */
    public static class C19854a extends C19858c {

        /* renamed from: a */
        protected C19855a f60669a;

        /* renamed from: b */
        protected C19884e f60670b;

        /* renamed from: master.flame.danmaku.danmaku.b.a.b$a$a */
        /* loaded from: classes.dex */
        protected class C19855a extends AbstractC19903m.AbstractC19905b<AbstractC19894d, C19860e> {

            /* renamed from: a */
            public AbstractC19910n f60671a;

            /* renamed from: b */
            int f60672b = 0;

            /* renamed from: c */
            public AbstractC19894d f60673c = null;

            /* renamed from: d */
            public AbstractC19894d f60674d = null;

            /* renamed from: e */
            public AbstractC19894d f60675e = null;

            /* renamed from: f */
            boolean f60676f = false;

            /* renamed from: g */
            float f60677g;

            protected C19855a() {
            }

            @Override // master.flame.danmaku.danmaku.model.AbstractC19903m.AbstractC19905b
            /* renamed from: c */
            public void mo8861c() {
                this.f60672b = 0;
                this.f60674d = null;
                this.f60673c = null;
                this.f60676f = false;
            }

            /* renamed from: a  reason: avoid collision after fix types in other method */
            public int mo8721a(AbstractC19894d dVar) {
                if (C19854a.this.f60680d) {
                    return 1;
                }
                this.f60672b++;
                if (dVar == this.f60675e) {
                    this.f60673c = null;
                    this.f60676f = false;
                    return 1;
                }
                if (this.f60674d == null) {
                    this.f60674d = dVar;
                    if (this.f60674d.mo8813n() != this.f60671a.mo8845f()) {
                        return 1;
                    }
                }
                if (this.f60677g < this.f60671a.mo8836o()) {
                    this.f60673c = null;
                    return 1;
                }
                AbstractC19910n nVar = this.f60671a;
                AbstractC19894d dVar2 = this.f60675e;
                this.f60676f = C19863a.m9104a(nVar, dVar, dVar2, dVar2.m8925a(), this.f60675e.m8903p().f60900a);
                if (!this.f60676f) {
                    this.f60673c = dVar;
                    return 1;
                }
                this.f60677g = (dVar.mo8815l() - this.f60671a.mo8837n()) - this.f60675e.f60862A;
                return 0;
            }

            /* renamed from: a */
            public C19860e mo8862b() {
                C19860e eVar = new C19860e();
                eVar.f60693a = this.f60672b;
                eVar.f60695c = this.f60674d;
                eVar.f60698f = this.f60673c;
                eVar.f60701i = this.f60676f;
                return eVar;
            }
        }

        private C19854a() {
            super();
            this.f60669a = new C19855a();
            this.f60670b = new C19884e(2);
        }

        @Override // master.flame.danmaku.danmaku.p517b.p518a.C19852b.C19856b, master.flame.danmaku.danmaku.p517b.p518a.C19852b.AbstractC19859d
        /* renamed from: a */
        public void mo9119a(AbstractC19894d dVar, AbstractC19910n nVar, AbstractC19861f fVar) {
            boolean z;
            AbstractC19894d dVar2;
            float f;
            boolean z2;
            boolean z3;
            int i;
            AbstractC19894d dVar3;
            if (!dVar.m8907g()) {
                boolean e = dVar.mo8898e();
                float l = e ? dVar.mo8815l() : -1.0f;
                boolean z4 = true;
                int i2 = 0;
                boolean z5 = !e && !this.f60670b.mo8866e();
                if (l < nVar.mo8836o()) {
                    l = nVar.mo8845f() - dVar.f60862A;
                }
                if (!e) {
                    this.f60680d = false;
                    C19855a aVar = this.f60669a;
                    aVar.f60677g = l;
                    aVar.f60671a = nVar;
                    aVar.f60675e = dVar;
                    this.f60670b.mo8875a(aVar);
                    C19860e a = this.f60669a.mo8862b();
                    f = this.f60669a.f60677g;
                    if (a != null) {
                        int i3 = a.f60693a;
                        AbstractC19894d dVar4 = a.f60695c;
                        AbstractC19894d dVar5 = a.f60698f;
                        boolean z6 = a.f60700h;
                        i = i3;
                        z3 = a.f60701i;
                        dVar3 = dVar4;
                        dVar2 = dVar5;
                        z = z6;
                    } else {
                        z = e;
                        z3 = z5;
                        dVar3 = null;
                        dVar2 = null;
                        i = 0;
                    }
                    z2 = mo9121a(false, dVar, nVar, f, dVar3, null);
                    if (z2) {
                        f = nVar.mo8845f() - dVar.f60862A;
                        i2 = 1;
                    } else {
                        z4 = f >= ((float) nVar.mo8836o()) ? false : z3;
                        i2 = dVar2 != null ? i - 1 : i;
                    }
                } else {
                    z = e;
                    f = l;
                    z4 = z5;
                    dVar2 = null;
                    z2 = false;
                }
                if (fVar == null || !fVar.mo9118a(dVar, f, i2, z4)) {
                    if (z2) {
                        mo9120a();
                    }
                    dVar.mo8821a(nVar, dVar.mo8816k(), f);
                    if (!z) {
                        this.f60670b.mo8871b(dVar2);
                        this.f60670b.mo8876a(dVar);
                    }
                }
            }
        }

        @Override // master.flame.danmaku.danmaku.p517b.p518a.C19852b.C19858c, master.flame.danmaku.danmaku.p517b.p518a.C19852b.C19856b
        /* renamed from: a */
        protected boolean mo9121a(boolean z, AbstractC19894d dVar, AbstractC19910n nVar, float f, AbstractC19894d dVar2, AbstractC19894d dVar3) {
            if (f >= nVar.mo8836o()) {
                return (dVar2 == null || dVar2.mo8813n() == ((float) nVar.mo8845f())) ? false : true;
            }
            return true;
        }

        @Override // master.flame.danmaku.danmaku.p517b.p518a.C19852b.C19856b, master.flame.danmaku.danmaku.p517b.p518a.C19852b.AbstractC19859d
        /* renamed from: a */
        public void mo9120a() {
            this.f60680d = true;
            this.f60670b.mo8873b();
        }
    }
}
