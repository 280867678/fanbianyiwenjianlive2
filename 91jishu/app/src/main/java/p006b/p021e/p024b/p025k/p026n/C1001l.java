package p006b.p021e.p024b.p025k.p026n;

import java.util.List;
import p006b.p021e.p024b.p025k.AbstractC0982i;
import p006b.p021e.p024b.p025k.C0971d;
import p006b.p021e.p024b.p025k.C0974e;
import p006b.p021e.p024b.p025k.p026n.AbstractC1008p;
import p006b.p021e.p024b.p025k.p026n.C0994f;

/* renamed from: b.e.b.k.n.l */
/* loaded from: classes.dex */
public class C1001l extends AbstractC1008p {

    /* renamed from: k */
    private static int[] f5368k = new int[2];

    /* renamed from: b.e.b.k.n.l$a */
    /* loaded from: classes.dex */
    static /* synthetic */ class C1002a {

        /* renamed from: a */
        static final /* synthetic */ int[] f5369a;

        static {
            int[] iArr = new int[AbstractC1008p.EnumC1010b.values().length];
            f5369a = iArr;
            try {
                iArr[AbstractC1008p.EnumC1010b.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f5369a[AbstractC1008p.EnumC1010b.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f5369a[AbstractC1008p.EnumC1010b.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public C1001l(C0974e c0974e) {
        super(c0974e);
        this.f5403h.f5358e = C0994f.EnumC0995a.LEFT;
        this.f5404i.f5358e = C0994f.EnumC0995a.RIGHT;
        this.f5401f = 0;
    }

    /* renamed from: q */
    private void m22059q(int[] iArr, int i, int i2, int i3, int i4, float f, int i5) {
        int i6 = i2 - i;
        int i7 = i4 - i3;
        if (i5 != -1) {
            if (i5 == 0) {
                iArr[0] = (int) ((i7 * f) + 0.5f);
                iArr[1] = i7;
                return;
            } else if (i5 != 1) {
                return;
            } else {
                iArr[0] = i6;
                iArr[1] = (int) ((i6 * f) + 0.5f);
                return;
            }
        }
        int i8 = (int) ((i7 * f) + 0.5f);
        int i9 = (int) ((i6 / f) + 0.5f);
        if (i8 <= i6 && i7 <= i7) {
            iArr[0] = i8;
            iArr[1] = i7;
        } else if (i6 > i6 || i9 > i7) {
        } else {
            iArr[0] = i6;
            iArr[1] = i9;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:110:0x0295, code lost:
        if (r14 != 1) goto L130;
     */
    @Override // p006b.p021e.p024b.p025k.p026n.AbstractC1008p, p006b.p021e.p024b.p025k.p026n.AbstractC0992d
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo22042a(AbstractC0992d abstractC0992d) {
        int i;
        int m22036g;
        int m22036g2;
        float f;
        C0996g c0996g;
        int m22036g3;
        int m22036g4;
        float f2;
        float m22248w;
        int i2 = C1002a.f5369a[this.f5405j.ordinal()];
        if (i2 == 1) {
            m22027p(abstractC0992d);
        } else if (i2 == 2) {
            m22028o(abstractC0992d);
        } else if (i2 == 3) {
            C0974e c0974e = this.f5397b;
            m22029n(abstractC0992d, c0974e.f5158K, c0974e.f5162M, 0);
            return;
        }
        if (!this.f5400e.f5363j && this.f5399d == C0974e.EnumC0976b.MATCH_CONSTRAINT) {
            C0974e c0974e2 = this.f5397b;
            int i3 = c0974e2.f5208q;
            if (i3 == 2) {
                C0974e m22313L = c0974e2.m22313L();
                if (m22313L != null) {
                    C0996g c0996g2 = m22313L.f5186f.f5400e;
                    if (c0996g2.f5363j) {
                        i = (int) ((c0996g2.f5360g * this.f5397b.f5218v) + 0.5f);
                        this.f5400e.mo22075d(i);
                    }
                }
            } else if (i3 == 3) {
                int i4 = c0974e2.f5210r;
                if (i4 == 0 || i4 == 3) {
                    C1004n c1004n = c0974e2.f5188g;
                    C0994f c0994f = c1004n.f5403h;
                    C0994f c0994f2 = c1004n.f5404i;
                    boolean z = c0974e2.f5158K.f5132f != null;
                    boolean z2 = c0974e2.f5160L.f5132f != null;
                    boolean z3 = c0974e2.f5162M.f5132f != null;
                    boolean z4 = c0974e2.f5164N.f5132f != null;
                    int m22246x = c0974e2.m22246x();
                    if (z && z2 && z3 && z4) {
                        float m22248w2 = this.f5397b.m22248w();
                        if (c0994f.f5363j && c0994f2.f5363j) {
                            C0994f c0994f3 = this.f5403h;
                            if (!c0994f3.f5356c || !this.f5404i.f5356c) {
                                return;
                            }
                            m22059q(f5368k, c0994f3.f5365l.get(0).f5360g + this.f5403h.f5359f, this.f5404i.f5365l.get(0).f5360g - this.f5404i.f5359f, c0994f.f5360g + c0994f.f5359f, c0994f2.f5360g - c0994f2.f5359f, m22248w2, m22246x);
                            this.f5400e.mo22075d(f5368k[0]);
                            this.f5397b.f5188g.f5400e.mo22075d(f5368k[1]);
                            return;
                        }
                        C0994f c0994f4 = this.f5403h;
                        if (c0994f4.f5363j) {
                            C0994f c0994f5 = this.f5404i;
                            if (c0994f5.f5363j) {
                                if (!c0994f.f5356c || !c0994f2.f5356c) {
                                    return;
                                }
                                m22059q(f5368k, c0994f4.f5360g + c0994f4.f5359f, c0994f5.f5360g - c0994f5.f5359f, c0994f.f5365l.get(0).f5360g + c0994f.f5359f, c0994f2.f5365l.get(0).f5360g - c0994f2.f5359f, m22248w2, m22246x);
                                this.f5400e.mo22075d(f5368k[0]);
                                this.f5397b.f5188g.f5400e.mo22075d(f5368k[1]);
                            }
                        }
                        C0994f c0994f6 = this.f5403h;
                        if (!c0994f6.f5356c || !this.f5404i.f5356c || !c0994f.f5356c || !c0994f2.f5356c) {
                            return;
                        }
                        m22059q(f5368k, c0994f6.f5365l.get(0).f5360g + this.f5403h.f5359f, this.f5404i.f5365l.get(0).f5360g - this.f5404i.f5359f, c0994f.f5365l.get(0).f5360g + c0994f.f5359f, c0994f2.f5365l.get(0).f5360g - c0994f2.f5359f, m22248w2, m22246x);
                        this.f5400e.mo22075d(f5368k[0]);
                        c0996g = this.f5397b.f5188g.f5400e;
                        m22036g = f5368k[1];
                    } else if (!z || !z3) {
                        if (z2 && z4) {
                            if (!c0994f.f5356c || !c0994f2.f5356c) {
                                return;
                            }
                            float m22248w3 = this.f5397b.m22248w();
                            int i5 = c0994f.f5365l.get(0).f5360g + c0994f.f5359f;
                            int i6 = c0994f2.f5365l.get(0).f5360g - c0994f2.f5359f;
                            if (m22246x != -1) {
                                if (m22246x == 0) {
                                    m22036g = m22036g(i6 - i5, 1);
                                    int i7 = (int) ((m22036g * m22248w3) + 0.5f);
                                    m22036g2 = m22036g(i7, 0);
                                    if (i7 != m22036g2) {
                                        f = m22036g2 / m22248w3;
                                        m22036g = (int) (f + 0.5f);
                                    }
                                    this.f5400e.mo22075d(m22036g2);
                                    c0996g = this.f5397b.f5188g.f5400e;
                                }
                            }
                            m22036g = m22036g(i6 - i5, 1);
                            int i8 = (int) ((m22036g / m22248w3) + 0.5f);
                            m22036g2 = m22036g(i8, 0);
                            if (i8 != m22036g2) {
                                f = m22036g2 * m22248w3;
                                m22036g = (int) (f + 0.5f);
                            }
                            this.f5400e.mo22075d(m22036g2);
                            c0996g = this.f5397b.f5188g.f5400e;
                        }
                    } else if (!this.f5403h.f5356c || !this.f5404i.f5356c) {
                        return;
                    } else {
                        float m22248w4 = this.f5397b.m22248w();
                        int i9 = this.f5403h.f5365l.get(0).f5360g + this.f5403h.f5359f;
                        int i10 = this.f5404i.f5365l.get(0).f5360g - this.f5404i.f5359f;
                        if (m22246x == -1 || m22246x == 0) {
                            m22036g3 = m22036g(i10 - i9, 0);
                            int i11 = (int) ((m22036g3 * m22248w4) + 0.5f);
                            m22036g4 = m22036g(i11, 1);
                            if (i11 != m22036g4) {
                                f2 = m22036g4 / m22248w4;
                                m22036g3 = (int) (f2 + 0.5f);
                            }
                            this.f5400e.mo22075d(m22036g3);
                            this.f5397b.f5188g.f5400e.mo22075d(m22036g4);
                        } else if (m22246x == 1) {
                            m22036g3 = m22036g(i10 - i9, 0);
                            int i12 = (int) ((m22036g3 / m22248w4) + 0.5f);
                            m22036g4 = m22036g(i12, 1);
                            if (i12 != m22036g4) {
                                f2 = m22036g4 * m22248w4;
                                m22036g3 = (int) (f2 + 0.5f);
                            }
                            this.f5400e.mo22075d(m22036g3);
                            this.f5397b.f5188g.f5400e.mo22075d(m22036g4);
                        }
                    }
                    c0996g.mo22075d(m22036g);
                } else {
                    int m22246x2 = c0974e2.m22246x();
                    if (m22246x2 != -1) {
                        if (m22246x2 == 0) {
                            C0974e c0974e3 = this.f5397b;
                            m22248w = c0974e3.f5188g.f5400e.f5360g / c0974e3.m22248w();
                            i = (int) (m22248w + 0.5f);
                            this.f5400e.mo22075d(i);
                        } else if (m22246x2 != 1) {
                            i = 0;
                            this.f5400e.mo22075d(i);
                        }
                    }
                    C0974e c0974e4 = this.f5397b;
                    m22248w = c0974e4.f5188g.f5400e.f5360g * c0974e4.m22248w();
                    i = (int) (m22248w + 0.5f);
                    this.f5400e.mo22075d(i);
                }
            }
        }
        C0994f c0994f7 = this.f5403h;
        if (c0994f7.f5356c) {
            C0994f c0994f8 = this.f5404i;
            if (!c0994f8.f5356c) {
                return;
            }
            if (c0994f7.f5363j && c0994f8.f5363j && this.f5400e.f5363j) {
                return;
            }
            if (!this.f5400e.f5363j && this.f5399d == C0974e.EnumC0976b.MATCH_CONSTRAINT) {
                C0974e c0974e5 = this.f5397b;
                if (c0974e5.f5208q == 0 && !c0974e5.m22279c0()) {
                    int i13 = this.f5403h.f5365l.get(0).f5360g;
                    C0994f c0994f9 = this.f5403h;
                    int i14 = i13 + c0994f9.f5359f;
                    int i15 = this.f5404i.f5365l.get(0).f5360g + this.f5404i.f5359f;
                    c0994f9.mo22075d(i14);
                    this.f5404i.mo22075d(i15);
                    this.f5400e.mo22075d(i15 - i14);
                    return;
                }
            }
            if (!this.f5400e.f5363j && this.f5399d == C0974e.EnumC0976b.MATCH_CONSTRAINT && this.f5396a == 1 && this.f5403h.f5365l.size() > 0 && this.f5404i.f5365l.size() > 0) {
                int min = Math.min((this.f5404i.f5365l.get(0).f5360g + this.f5404i.f5359f) - (this.f5403h.f5365l.get(0).f5360g + this.f5403h.f5359f), this.f5400e.f5366m);
                C0974e c0974e6 = this.f5397b;
                int i16 = c0974e6.f5216u;
                int max = Math.max(c0974e6.f5214t, min);
                if (i16 > 0) {
                    max = Math.min(i16, max);
                }
                this.f5400e.mo22075d(max);
            }
            if (!this.f5400e.f5363j) {
                return;
            }
            C0994f c0994f10 = this.f5403h.f5365l.get(0);
            C0994f c0994f11 = this.f5404i.f5365l.get(0);
            int i17 = c0994f10.f5360g + this.f5403h.f5359f;
            int i18 = c0994f11.f5360g + this.f5404i.f5359f;
            float m22242z = this.f5397b.m22242z();
            if (c0994f10 == c0994f11) {
                i17 = c0994f10.f5360g;
                i18 = c0994f11.f5360g;
                m22242z = 0.5f;
            }
            this.f5403h.mo22075d((int) (i17 + 0.5f + (((i18 - i17) - this.f5400e.f5360g) * m22242z)));
            this.f5404i.mo22075d(this.f5403h.f5360g + this.f5400e.f5360g);
        }
    }

    @Override // p006b.p021e.p024b.p025k.p026n.AbstractC1008p
    /* renamed from: d */
    public void mo22039d() {
        C0974e m22313L;
        C0994f c0994f;
        C0994f c0994f2;
        int m22293V;
        C0994f c0994f3;
        C0971d c0971d;
        List<AbstractC0992d> list;
        AbstractC0992d abstractC0992d;
        C0994f c0994f4;
        C0994f c0994f5;
        C0994f c0994f6;
        int m22293V2;
        C0994f c0994f7;
        C0994f c0994f8;
        int i;
        C0974e m22313L2;
        C0974e c0974e = this.f5397b;
        if (c0974e.f5178b) {
            this.f5400e.mo22075d(c0974e.m22295U());
        }
        if (!this.f5400e.f5363j) {
            C0974e.EnumC0976b m22333B = this.f5397b.m22333B();
            this.f5399d = m22333B;
            if (m22333B != C0974e.EnumC0976b.MATCH_CONSTRAINT) {
                C0974e.EnumC0976b enumC0976b = C0974e.EnumC0976b.MATCH_PARENT;
                if (m22333B == enumC0976b && (((m22313L2 = this.f5397b.m22313L()) != null && m22313L2.m22333B() == C0974e.EnumC0976b.FIXED) || m22313L2.m22333B() == enumC0976b)) {
                    int m22295U = (m22313L2.m22295U() - this.f5397b.f5158K.m22351f()) - this.f5397b.f5162M.m22351f();
                    m22041b(this.f5403h, m22313L2.f5186f.f5403h, this.f5397b.f5158K.m22351f());
                    m22041b(this.f5404i, m22313L2.f5186f.f5404i, -this.f5397b.f5162M.m22351f());
                    this.f5400e.mo22075d(m22295U);
                    return;
                } else if (this.f5399d == C0974e.EnumC0976b.FIXED) {
                    this.f5400e.mo22075d(this.f5397b.m22295U());
                }
            }
        } else {
            C0974e.EnumC0976b enumC0976b2 = this.f5399d;
            C0974e.EnumC0976b enumC0976b3 = C0974e.EnumC0976b.MATCH_PARENT;
            if (enumC0976b2 == enumC0976b3 && (((m22313L = this.f5397b.m22313L()) != null && m22313L.m22333B() == C0974e.EnumC0976b.FIXED) || m22313L.m22333B() == enumC0976b3)) {
                m22041b(this.f5403h, m22313L.f5186f.f5403h, this.f5397b.f5158K.m22351f());
                m22041b(this.f5404i, m22313L.f5186f.f5404i, -this.f5397b.f5162M.m22351f());
                return;
            }
        }
        C0996g c0996g = this.f5400e;
        if (c0996g.f5363j) {
            C0974e c0974e2 = this.f5397b;
            if (c0974e2.f5178b) {
                C0971d[] c0971dArr = c0974e2.f5169S;
                if (c0971dArr[0].f5132f != null && c0971dArr[1].f5132f != null) {
                    if (c0974e2.m22279c0()) {
                        this.f5403h.f5359f = this.f5397b.f5169S[0].m22351f();
                        c0994f3 = this.f5404i;
                        c0971d = this.f5397b.f5169S[1];
                        c0994f3.f5359f = -c0971d.m22351f();
                        return;
                    }
                    C0994f m22035h = m22035h(this.f5397b.f5169S[0]);
                    if (m22035h != null) {
                        m22041b(this.f5403h, m22035h, this.f5397b.f5169S[0].m22351f());
                    }
                    C0994f m22035h2 = m22035h(this.f5397b.f5169S[1]);
                    if (m22035h2 != null) {
                        m22041b(this.f5404i, m22035h2, -this.f5397b.f5169S[1].m22351f());
                    }
                    this.f5403h.f5355b = true;
                    this.f5404i.f5355b = true;
                    return;
                }
                if (c0971dArr[0].f5132f != null) {
                    c0994f5 = m22035h(c0971dArr[0]);
                    if (c0994f5 == null) {
                        return;
                    }
                    c0994f6 = this.f5403h;
                    m22293V2 = this.f5397b.f5169S[0].m22351f();
                } else if (c0971dArr[1].f5132f != null) {
                    C0994f m22035h3 = m22035h(c0971dArr[1]);
                    if (m22035h3 == null) {
                        return;
                    }
                    m22041b(this.f5404i, m22035h3, -this.f5397b.f5169S[1].m22351f());
                    c0994f7 = this.f5403h;
                    c0994f8 = this.f5404i;
                    i = -this.f5400e.f5360g;
                    m22041b(c0994f7, c0994f8, i);
                    return;
                } else if ((c0974e2 instanceof AbstractC0982i) || c0974e2.m22313L() == null || this.f5397b.mo22138p(C0971d.EnumC0973b.CENTER).f5132f != null) {
                    return;
                } else {
                    c0994f5 = this.f5397b.m22313L().f5186f.f5403h;
                    c0994f6 = this.f5403h;
                    m22293V2 = this.f5397b.m22293V();
                }
                m22041b(c0994f6, c0994f5, m22293V2);
                c0994f7 = this.f5404i;
                c0994f8 = this.f5403h;
                i = this.f5400e.f5360g;
                m22041b(c0994f7, c0994f8, i);
                return;
            }
        }
        if (this.f5399d == C0974e.EnumC0976b.MATCH_CONSTRAINT) {
            C0974e c0974e3 = this.f5397b;
            int i2 = c0974e3.f5208q;
            if (i2 == 2) {
                C0974e m22313L3 = c0974e3.m22313L();
                if (m22313L3 != null) {
                    C0996g c0996g2 = m22313L3.f5188g.f5400e;
                    this.f5400e.f5365l.add(c0996g2);
                    c0996g2.f5364k.add(this.f5400e);
                    C0996g c0996g3 = this.f5400e;
                    c0996g3.f5355b = true;
                    c0996g3.f5364k.add(this.f5403h);
                    list = this.f5400e.f5364k;
                    abstractC0992d = this.f5404i;
                    list.add(abstractC0992d);
                }
            } else if (i2 == 3) {
                if (c0974e3.f5210r == 3) {
                    this.f5403h.f5354a = this;
                    this.f5404i.f5354a = this;
                    C1004n c1004n = c0974e3.f5188g;
                    c1004n.f5403h.f5354a = this;
                    c1004n.f5404i.f5354a = this;
                    c0996g.f5354a = this;
                    if (c0974e3.m22275e0()) {
                        this.f5400e.f5365l.add(this.f5397b.f5188g.f5400e);
                        this.f5397b.f5188g.f5400e.f5364k.add(this.f5400e);
                        C1004n c1004n2 = this.f5397b.f5188g;
                        c1004n2.f5400e.f5354a = this;
                        this.f5400e.f5365l.add(c1004n2.f5403h);
                        this.f5400e.f5365l.add(this.f5397b.f5188g.f5404i);
                        this.f5397b.f5188g.f5403h.f5364k.add(this.f5400e);
                        list = this.f5397b.f5188g.f5404i.f5364k;
                        abstractC0992d = this.f5400e;
                        list.add(abstractC0992d);
                    } else if (this.f5397b.m22279c0()) {
                        this.f5397b.f5188g.f5400e.f5365l.add(this.f5400e);
                        list = this.f5400e.f5364k;
                        abstractC0992d = this.f5397b.f5188g.f5400e;
                        list.add(abstractC0992d);
                    } else {
                        c0994f4 = this.f5397b.f5188g.f5400e;
                    }
                } else {
                    C0996g c0996g4 = c0974e3.f5188g.f5400e;
                    c0996g.f5365l.add(c0996g4);
                    c0996g4.f5364k.add(this.f5400e);
                    this.f5397b.f5188g.f5403h.f5364k.add(this.f5400e);
                    this.f5397b.f5188g.f5404i.f5364k.add(this.f5400e);
                    C0996g c0996g5 = this.f5400e;
                    c0996g5.f5355b = true;
                    c0996g5.f5364k.add(this.f5403h);
                    this.f5400e.f5364k.add(this.f5404i);
                    this.f5403h.f5365l.add(this.f5400e);
                    c0994f4 = this.f5404i;
                }
                list = c0994f4.f5365l;
                abstractC0992d = this.f5400e;
                list.add(abstractC0992d);
            }
            c0994f3.f5359f = -c0971d.m22351f();
            return;
        }
        C0974e c0974e4 = this.f5397b;
        C0971d[] c0971dArr2 = c0974e4.f5169S;
        if (c0971dArr2[0].f5132f != null && c0971dArr2[1].f5132f != null) {
            if (c0974e4.m22279c0()) {
                this.f5403h.f5359f = this.f5397b.f5169S[0].m22351f();
                c0994f3 = this.f5404i;
                c0971d = this.f5397b.f5169S[1];
                c0994f3.f5359f = -c0971d.m22351f();
                return;
            }
            C0994f m22035h4 = m22035h(this.f5397b.f5169S[0]);
            C0994f m22035h5 = m22035h(this.f5397b.f5169S[1]);
            m22035h4.m22077b(this);
            m22035h5.m22077b(this);
            this.f5405j = AbstractC1008p.EnumC1010b.CENTER;
            return;
        }
        if (c0971dArr2[0].f5132f != null) {
            c0994f = m22035h(c0971dArr2[0]);
            if (c0994f == null) {
                return;
            }
            c0994f2 = this.f5403h;
            m22293V = this.f5397b.f5169S[0].m22351f();
        } else if (c0971dArr2[1].f5132f != null) {
            C0994f m22035h6 = m22035h(c0971dArr2[1]);
            if (m22035h6 == null) {
                return;
            }
            m22041b(this.f5404i, m22035h6, -this.f5397b.f5169S[1].m22351f());
            m22040c(this.f5403h, this.f5404i, -1, this.f5400e);
            return;
        } else if ((c0974e4 instanceof AbstractC0982i) || c0974e4.m22313L() == null) {
            return;
        } else {
            c0994f = this.f5397b.m22313L().f5186f.f5403h;
            c0994f2 = this.f5403h;
            m22293V = this.f5397b.m22293V();
        }
        m22041b(c0994f2, c0994f, m22293V);
        m22040c(this.f5404i, this.f5403h, 1, this.f5400e);
    }

    @Override // p006b.p021e.p024b.p025k.p026n.AbstractC1008p
    /* renamed from: e */
    public void mo22038e() {
        C0994f c0994f = this.f5403h;
        if (c0994f.f5363j) {
            this.f5397b.m22284Z0(c0994f.f5360g);
        }
    }

    @Override // p006b.p021e.p024b.p025k.p026n.AbstractC1008p
    /* renamed from: f */
    public void mo22037f() {
        this.f5398c = null;
        this.f5403h.m22076c();
        this.f5404i.m22076c();
        this.f5400e.m22076c();
        this.f5402g = false;
    }

    @Override // p006b.p021e.p024b.p025k.p026n.AbstractC1008p
    /* renamed from: m */
    public boolean mo22030m() {
        return this.f5399d != C0974e.EnumC0976b.MATCH_CONSTRAINT || this.f5397b.f5208q == 0;
    }

    /* renamed from: r */
    public void m22058r() {
        this.f5402g = false;
        this.f5403h.m22076c();
        this.f5403h.f5363j = false;
        this.f5404i.m22076c();
        this.f5404i.f5363j = false;
        this.f5400e.f5363j = false;
    }

    public String toString() {
        return "HorizontalRun " + this.f5397b.m22252u();
    }
}
