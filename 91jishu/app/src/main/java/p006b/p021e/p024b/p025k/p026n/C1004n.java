package p006b.p021e.p024b.p025k.p026n;

import p006b.p021e.p024b.p025k.AbstractC0982i;
import p006b.p021e.p024b.p025k.C0971d;
import p006b.p021e.p024b.p025k.C0974e;
import p006b.p021e.p024b.p025k.p026n.AbstractC1008p;
import p006b.p021e.p024b.p025k.p026n.C0994f;

/* renamed from: b.e.b.k.n.n */
/* loaded from: classes.dex */
public class C1004n extends AbstractC1008p {

    /* renamed from: k */
    public C0994f f5378k;

    /* renamed from: l */
    C0996g f5379l = null;

    /* renamed from: b.e.b.k.n.n$a */
    /* loaded from: classes.dex */
    static /* synthetic */ class C1005a {

        /* renamed from: a */
        static final /* synthetic */ int[] f5380a;

        static {
            int[] iArr = new int[AbstractC1008p.EnumC1010b.values().length];
            f5380a = iArr;
            try {
                iArr[AbstractC1008p.EnumC1010b.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f5380a[AbstractC1008p.EnumC1010b.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f5380a[AbstractC1008p.EnumC1010b.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public C1004n(C0974e c0974e) {
        super(c0974e);
        C0994f c0994f = new C0994f(this);
        this.f5378k = c0994f;
        this.f5403h.f5358e = C0994f.EnumC0995a.TOP;
        this.f5404i.f5358e = C0994f.EnumC0995a.BOTTOM;
        c0994f.f5358e = C0994f.EnumC0995a.BASELINE;
        this.f5401f = 1;
    }

    @Override // p006b.p021e.p024b.p025k.p026n.AbstractC1008p, p006b.p021e.p024b.p025k.p026n.AbstractC0992d
    /* renamed from: a */
    public void mo22042a(AbstractC0992d abstractC0992d) {
        int i;
        float m22248w;
        int i2 = C1005a.f5380a[this.f5405j.ordinal()];
        if (i2 == 1) {
            m22027p(abstractC0992d);
        } else if (i2 == 2) {
            m22028o(abstractC0992d);
        } else if (i2 == 3) {
            C0974e c0974e = this.f5397b;
            m22029n(abstractC0992d, c0974e.f5160L, c0974e.f5164N, 1);
            return;
        }
        C0996g c0996g = this.f5400e;
        if (c0996g.f5356c && !c0996g.f5363j && this.f5399d == C0974e.EnumC0976b.MATCH_CONSTRAINT) {
            C0974e c0974e2 = this.f5397b;
            int i3 = c0974e2.f5210r;
            if (i3 == 2) {
                C0974e m22313L = c0974e2.m22313L();
                if (m22313L != null) {
                    C0996g c0996g2 = m22313L.f5188g.f5400e;
                    if (c0996g2.f5363j) {
                        i = (int) ((c0996g2.f5360g * this.f5397b.f5224y) + 0.5f);
                        this.f5400e.mo22075d(i);
                    }
                }
            } else if (i3 == 3 && c0974e2.f5186f.f5400e.f5363j) {
                int m22246x = c0974e2.m22246x();
                if (m22246x != -1) {
                    if (m22246x == 0) {
                        C0974e c0974e3 = this.f5397b;
                        m22248w = c0974e3.f5186f.f5400e.f5360g * c0974e3.m22248w();
                        i = (int) (m22248w + 0.5f);
                        this.f5400e.mo22075d(i);
                    } else if (m22246x != 1) {
                        i = 0;
                        this.f5400e.mo22075d(i);
                    }
                }
                C0974e c0974e4 = this.f5397b;
                m22248w = c0974e4.f5186f.f5400e.f5360g / c0974e4.m22248w();
                i = (int) (m22248w + 0.5f);
                this.f5400e.mo22075d(i);
            }
        }
        C0994f c0994f = this.f5403h;
        if (c0994f.f5356c) {
            C0994f c0994f2 = this.f5404i;
            if (!c0994f2.f5356c) {
                return;
            }
            if (c0994f.f5363j && c0994f2.f5363j && this.f5400e.f5363j) {
                return;
            }
            if (!this.f5400e.f5363j && this.f5399d == C0974e.EnumC0976b.MATCH_CONSTRAINT) {
                C0974e c0974e5 = this.f5397b;
                if (c0974e5.f5208q == 0 && !c0974e5.m22275e0()) {
                    int i4 = this.f5403h.f5365l.get(0).f5360g;
                    C0994f c0994f3 = this.f5403h;
                    int i5 = i4 + c0994f3.f5359f;
                    int i6 = this.f5404i.f5365l.get(0).f5360g + this.f5404i.f5359f;
                    c0994f3.mo22075d(i5);
                    this.f5404i.mo22075d(i6);
                    this.f5400e.mo22075d(i6 - i5);
                    return;
                }
            }
            if (!this.f5400e.f5363j && this.f5399d == C0974e.EnumC0976b.MATCH_CONSTRAINT && this.f5396a == 1 && this.f5403h.f5365l.size() > 0 && this.f5404i.f5365l.size() > 0) {
                int i7 = (this.f5404i.f5365l.get(0).f5360g + this.f5404i.f5359f) - (this.f5403h.f5365l.get(0).f5360g + this.f5403h.f5359f);
                C0996g c0996g3 = this.f5400e;
                int i8 = c0996g3.f5366m;
                if (i7 < i8) {
                    c0996g3.mo22075d(i7);
                } else {
                    c0996g3.mo22075d(i8);
                }
            }
            if (!this.f5400e.f5363j || this.f5403h.f5365l.size() <= 0 || this.f5404i.f5365l.size() <= 0) {
                return;
            }
            C0994f c0994f4 = this.f5403h.f5365l.get(0);
            C0994f c0994f5 = this.f5404i.f5365l.get(0);
            int i9 = c0994f4.f5360g + this.f5403h.f5359f;
            int i10 = c0994f5.f5360g + this.f5404i.f5359f;
            float m22305P = this.f5397b.m22305P();
            if (c0994f4 == c0994f5) {
                i9 = c0994f4.f5360g;
                i10 = c0994f5.f5360g;
                m22305P = 0.5f;
            }
            this.f5403h.mo22075d((int) (i9 + 0.5f + (((i10 - i9) - this.f5400e.f5360g) * m22305P)));
            this.f5404i.mo22075d(this.f5403h.f5360g + this.f5400e.f5360g);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x02e3, code lost:
        if (r9.f5397b.m22289X() != false) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x02e5, code lost:
        r0 = r9.f5378k;
        r1 = r9.f5403h;
        r2 = r9.f5379l;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x033e, code lost:
        if (r0.f5399d == r1) goto L123;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x03e9, code lost:
        r0.f5400e.f5364k.add(r9.f5400e);
        r9.f5400e.f5365l.add(r9.f5397b.f5186f.f5400e);
        r9.f5400e.f5354a = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x0370, code lost:
        if (r9.f5397b.m22289X() != false) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x03e7, code lost:
        if (r0.f5399d == r1) goto L123;
     */
    /* JADX WARN: Removed duplicated region for block: B:106:0x040d  */
    /* JADX WARN: Removed duplicated region for block: B:108:? A[RETURN, SYNTHETIC] */
    @Override // p006b.p021e.p024b.p025k.p026n.AbstractC1008p
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo22039d() {
        C0974e m22313L;
        C1001l c1001l;
        C0994f c0994f;
        C0994f c0994f2;
        C0996g c0996g;
        AbstractC1008p abstractC1008p;
        C0994f c0994f3;
        C0994f c0994f4;
        int i;
        C0974e m22313L2;
        C0974e c0974e = this.f5397b;
        if (c0974e.f5178b) {
            this.f5400e.mo22075d(c0974e.m22244y());
        }
        if (!this.f5400e.f5363j) {
            this.f5399d = this.f5397b.m22301R();
            if (this.f5397b.m22289X()) {
                this.f5379l = new C0987a(this);
            }
            C0974e.EnumC0976b enumC0976b = this.f5399d;
            if (enumC0976b != C0974e.EnumC0976b.MATCH_CONSTRAINT) {
                if (enumC0976b == C0974e.EnumC0976b.MATCH_PARENT && (m22313L2 = this.f5397b.m22313L()) != null && m22313L2.m22301R() == C0974e.EnumC0976b.FIXED) {
                    int m22244y = (m22313L2.m22244y() - this.f5397b.f5160L.m22351f()) - this.f5397b.f5164N.m22351f();
                    m22041b(this.f5403h, m22313L2.f5188g.f5403h, this.f5397b.f5160L.m22351f());
                    m22041b(this.f5404i, m22313L2.f5188g.f5404i, -this.f5397b.f5164N.m22351f());
                    this.f5400e.mo22075d(m22244y);
                    return;
                } else if (this.f5399d == C0974e.EnumC0976b.FIXED) {
                    this.f5400e.mo22075d(this.f5397b.m22244y());
                }
            }
        } else if (this.f5399d == C0974e.EnumC0976b.MATCH_PARENT && (m22313L = this.f5397b.m22313L()) != null && m22313L.m22301R() == C0974e.EnumC0976b.FIXED) {
            m22041b(this.f5403h, m22313L.f5188g.f5403h, this.f5397b.f5160L.m22351f());
            m22041b(this.f5404i, m22313L.f5188g.f5404i, -this.f5397b.f5164N.m22351f());
            return;
        }
        C0996g c0996g2 = this.f5400e;
        boolean z = c0996g2.f5363j;
        if (z) {
            C0974e c0974e2 = this.f5397b;
            if (c0974e2.f5178b) {
                C0971d[] c0971dArr = c0974e2.f5169S;
                if (c0971dArr[2].f5132f != null && c0971dArr[3].f5132f != null) {
                    if (c0974e2.m22275e0()) {
                        this.f5403h.f5359f = this.f5397b.f5169S[2].m22351f();
                        this.f5404i.f5359f = -this.f5397b.f5169S[3].m22351f();
                    } else {
                        C0994f m22035h = m22035h(this.f5397b.f5169S[2]);
                        if (m22035h != null) {
                            m22041b(this.f5403h, m22035h, this.f5397b.f5169S[2].m22351f());
                        }
                        C0994f m22035h2 = m22035h(this.f5397b.f5169S[3]);
                        if (m22035h2 != null) {
                            m22041b(this.f5404i, m22035h2, -this.f5397b.f5169S[3].m22351f());
                        }
                        this.f5403h.f5355b = true;
                        this.f5404i.f5355b = true;
                    }
                    if (!this.f5397b.m22289X()) {
                        return;
                    }
                } else if (c0971dArr[2].f5132f != null) {
                    C0994f m22035h3 = m22035h(c0971dArr[2]);
                    if (m22035h3 == null) {
                        return;
                    }
                    m22041b(this.f5403h, m22035h3, this.f5397b.f5169S[2].m22351f());
                    m22041b(this.f5404i, this.f5403h, this.f5400e.f5360g);
                    if (!this.f5397b.m22289X()) {
                        return;
                    }
                } else if (c0971dArr[3].f5132f != null) {
                    C0994f m22035h4 = m22035h(c0971dArr[3]);
                    if (m22035h4 != null) {
                        m22041b(this.f5404i, m22035h4, -this.f5397b.f5169S[3].m22351f());
                        m22041b(this.f5403h, this.f5404i, -this.f5400e.f5360g);
                    }
                    if (!this.f5397b.m22289X()) {
                        return;
                    }
                } else if (c0971dArr[4].f5132f != null) {
                    C0994f m22035h5 = m22035h(c0971dArr[4]);
                    if (m22035h5 == null) {
                        return;
                    }
                    m22041b(this.f5378k, m22035h5, 0);
                    m22041b(this.f5403h, this.f5378k, -this.f5397b.m22260q());
                    c0994f3 = this.f5404i;
                    c0994f4 = this.f5403h;
                    i = this.f5400e.f5360g;
                    m22041b(c0994f3, c0994f4, i);
                    return;
                } else if ((c0974e2 instanceof AbstractC0982i) || c0974e2.m22313L() == null || this.f5397b.mo22138p(C0971d.EnumC0973b.CENTER).f5132f != null) {
                    return;
                } else {
                    m22041b(this.f5403h, this.f5397b.m22313L().f5188g.f5403h, this.f5397b.m22291W());
                    m22041b(this.f5404i, this.f5403h, this.f5400e.f5360g);
                    if (!this.f5397b.m22289X()) {
                        return;
                    }
                }
                c0994f3 = this.f5378k;
                c0994f4 = this.f5403h;
                i = this.f5397b.m22260q();
                m22041b(c0994f3, c0994f4, i);
                return;
            }
        }
        if (z || this.f5399d != C0974e.EnumC0976b.MATCH_CONSTRAINT) {
            c0996g2.m22077b(this);
        } else {
            C0974e c0974e3 = this.f5397b;
            int i2 = c0974e3.f5210r;
            if (i2 == 2) {
                C0974e m22313L3 = c0974e3.m22313L();
                if (m22313L3 != null) {
                    abstractC1008p = m22313L3.f5188g;
                    C0996g c0996g3 = abstractC1008p.f5400e;
                    this.f5400e.f5365l.add(c0996g3);
                    c0996g3.f5364k.add(this.f5400e);
                    C0996g c0996g4 = this.f5400e;
                    c0996g4.f5355b = true;
                    c0996g4.f5364k.add(this.f5403h);
                    this.f5400e.f5364k.add(this.f5404i);
                }
            } else if (i2 == 3 && !c0974e3.m22275e0()) {
                C0974e c0974e4 = this.f5397b;
                if (c0974e4.f5208q != 3) {
                    abstractC1008p = c0974e4.f5186f;
                    C0996g c0996g32 = abstractC1008p.f5400e;
                    this.f5400e.f5365l.add(c0996g32);
                    c0996g32.f5364k.add(this.f5400e);
                    C0996g c0996g42 = this.f5400e;
                    c0996g42.f5355b = true;
                    c0996g42.f5364k.add(this.f5403h);
                    this.f5400e.f5364k.add(this.f5404i);
                }
            }
        }
        C0974e c0974e5 = this.f5397b;
        C0971d[] c0971dArr2 = c0974e5.f5169S;
        if (c0971dArr2[2].f5132f == null || c0971dArr2[3].f5132f == null) {
            if (c0971dArr2[2].f5132f != null) {
                C0994f m22035h6 = m22035h(c0971dArr2[2]);
                if (m22035h6 != null) {
                    m22041b(this.f5403h, m22035h6, this.f5397b.f5169S[2].m22351f());
                    m22040c(this.f5404i, this.f5403h, 1, this.f5400e);
                    if (this.f5397b.m22289X()) {
                        m22040c(this.f5378k, this.f5403h, 1, this.f5379l);
                    }
                    C0974e.EnumC0976b enumC0976b2 = this.f5399d;
                    C0974e.EnumC0976b enumC0976b3 = C0974e.EnumC0976b.MATCH_CONSTRAINT;
                    if (enumC0976b2 == enumC0976b3 && this.f5397b.m22248w() > 0.0f) {
                        c1001l = this.f5397b.f5186f;
                    }
                }
            } else if (c0971dArr2[3].f5132f != null) {
                C0994f m22035h7 = m22035h(c0971dArr2[3]);
                if (m22035h7 != null) {
                    m22041b(this.f5404i, m22035h7, -this.f5397b.f5169S[3].m22351f());
                    m22040c(this.f5403h, this.f5404i, -1, this.f5400e);
                }
            } else if (c0971dArr2[4].f5132f != null) {
                C0994f m22035h8 = m22035h(c0971dArr2[4]);
                if (m22035h8 != null) {
                    m22041b(this.f5378k, m22035h8, 0);
                    m22040c(this.f5403h, this.f5378k, -1, this.f5379l);
                    c0994f = this.f5404i;
                    c0994f2 = this.f5403h;
                    c0996g = this.f5400e;
                }
            } else if (!(c0974e5 instanceof AbstractC0982i) && c0974e5.m22313L() != null) {
                m22041b(this.f5403h, this.f5397b.m22313L().f5188g.f5403h, this.f5397b.m22291W());
                m22040c(this.f5404i, this.f5403h, 1, this.f5400e);
                if (this.f5397b.m22289X()) {
                    m22040c(this.f5378k, this.f5403h, 1, this.f5379l);
                }
                C0974e.EnumC0976b enumC0976b4 = this.f5399d;
                C0974e.EnumC0976b enumC0976b5 = C0974e.EnumC0976b.MATCH_CONSTRAINT;
                if (enumC0976b4 == enumC0976b5 && this.f5397b.m22248w() > 0.0f) {
                    c1001l = this.f5397b.f5186f;
                }
            }
            if (this.f5400e.f5365l.size() == 0) {
                return;
            }
            this.f5400e.f5356c = true;
            return;
        } else if (c0974e5.m22275e0()) {
            this.f5403h.f5359f = this.f5397b.f5169S[2].m22351f();
            this.f5404i.f5359f = -this.f5397b.f5169S[3].m22351f();
        } else {
            C0994f m22035h9 = m22035h(this.f5397b.f5169S[2]);
            C0994f m22035h10 = m22035h(this.f5397b.f5169S[3]);
            m22035h9.m22077b(this);
            m22035h10.m22077b(this);
            this.f5405j = AbstractC1008p.EnumC1010b.CENTER;
        }
        m22040c(c0994f, c0994f2, 1, c0996g);
        if (this.f5400e.f5365l.size() == 0) {
        }
    }

    @Override // p006b.p021e.p024b.p025k.p026n.AbstractC1008p
    /* renamed from: e */
    public void mo22038e() {
        C0994f c0994f = this.f5403h;
        if (c0994f.f5363j) {
            this.f5397b.m22282a1(c0994f.f5360g);
        }
    }

    @Override // p006b.p021e.p024b.p025k.p026n.AbstractC1008p
    /* renamed from: f */
    public void mo22037f() {
        this.f5398c = null;
        this.f5403h.m22076c();
        this.f5404i.m22076c();
        this.f5378k.m22076c();
        this.f5400e.m22076c();
        this.f5402g = false;
    }

    @Override // p006b.p021e.p024b.p025k.p026n.AbstractC1008p
    /* renamed from: m */
    public boolean mo22030m() {
        return this.f5399d != C0974e.EnumC0976b.MATCH_CONSTRAINT || this.f5397b.f5210r == 0;
    }

    /* renamed from: q */
    public void m22053q() {
        this.f5402g = false;
        this.f5403h.m22076c();
        this.f5403h.f5363j = false;
        this.f5404i.m22076c();
        this.f5404i.f5363j = false;
        this.f5378k.m22076c();
        this.f5378k.f5363j = false;
        this.f5400e.f5363j = false;
    }

    public String toString() {
        return "VerticalRun " + this.f5397b.m22252u();
    }
}
