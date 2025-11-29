package p006b.p021e.p024b.p025k.p026n;

import java.util.List;
import p006b.p021e.p024b.p025k.AbstractC0990i;
import p006b.p021e.p024b.p025k.C0979d;
import p006b.p021e.p024b.p025k.C0982e;
import p006b.p021e.p024b.p025k.p026n.AbstractC1016p;
import p006b.p021e.p024b.p025k.p026n.C1002f;

/* renamed from: b.e.b.k.n.l */
/* loaded from: classes.dex */
public class C1009l extends AbstractC1016p {

    /* renamed from: k */
    private static int[] f5353k = new int[2];

    /* renamed from: b.e.b.k.n.l$a */
    /* loaded from: classes.dex */
    static /* synthetic */ class C1010a {

        /* renamed from: a */
        static final /* synthetic */ int[] f5354a;

        static {
            int[] iArr = new int[AbstractC1016p.EnumC1018b.values().length];
            f5354a = iArr;
            try {
                iArr[AbstractC1016p.EnumC1018b.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f5354a[AbstractC1016p.EnumC1018b.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f5354a[AbstractC1016p.EnumC1018b.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public C1009l(C0982e c0982e) {
        super(c0982e);
        this.f5388h.f5343e = C1002f.EnumC1003a.LEFT;
        this.f5389i.f5343e = C1002f.EnumC1003a.RIGHT;
        this.f5386f = 0;
    }

    /* renamed from: q */
    private void m23104q(int[] iArr, int i, int i2, int i3, int i4, float f, int i5) {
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
    @Override // p006b.p021e.p024b.p025k.p026n.AbstractC1016p, p006b.p021e.p024b.p025k.p026n.AbstractC1000d
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo23087a(AbstractC1000d abstractC1000d) {
        int i;
        int m23081g;
        int m23081g2;
        float f;
        C1004g c1004g;
        int m23081g3;
        int m23081g4;
        float f2;
        float m23293w;
        int i2 = C1010a.f5354a[this.f5390j.ordinal()];
        if (i2 == 1) {
            m23072p(abstractC1000d);
        } else if (i2 == 2) {
            m23073o(abstractC1000d);
        } else if (i2 == 3) {
            C0982e c0982e = this.f5382b;
            m23074n(abstractC1000d, c0982e.f5143K, c0982e.f5147M, 0);
            return;
        }
        if (!this.f5385e.f5348j && this.f5384d == C0982e.EnumC0984b.MATCH_CONSTRAINT) {
            C0982e c0982e2 = this.f5382b;
            int i3 = c0982e2.f5193q;
            if (i3 == 2) {
                C0982e m23358L = c0982e2.m23358L();
                if (m23358L != null) {
                    C1004g c1004g2 = m23358L.f5171f.f5385e;
                    if (c1004g2.f5348j) {
                        i = (int) ((c1004g2.f5345g * this.f5382b.f5203v) + 0.5f);
                        this.f5385e.mo23120d(i);
                    }
                }
            } else if (i3 == 3) {
                int i4 = c0982e2.f5195r;
                if (i4 == 0 || i4 == 3) {
                    C1012n c1012n = c0982e2.f5173g;
                    C1002f c1002f = c1012n.f5388h;
                    C1002f c1002f2 = c1012n.f5389i;
                    boolean z = c0982e2.f5143K.f5117f != null;
                    boolean z2 = c0982e2.f5145L.f5117f != null;
                    boolean z3 = c0982e2.f5147M.f5117f != null;
                    boolean z4 = c0982e2.f5149N.f5117f != null;
                    int m23291x = c0982e2.m23291x();
                    if (z && z2 && z3 && z4) {
                        float m23293w2 = this.f5382b.m23293w();
                        if (c1002f.f5348j && c1002f2.f5348j) {
                            C1002f c1002f3 = this.f5388h;
                            if (!c1002f3.f5341c || !this.f5389i.f5341c) {
                                return;
                            }
                            m23104q(f5353k, c1002f3.f5350l.get(0).f5345g + this.f5388h.f5344f, this.f5389i.f5350l.get(0).f5345g - this.f5389i.f5344f, c1002f.f5345g + c1002f.f5344f, c1002f2.f5345g - c1002f2.f5344f, m23293w2, m23291x);
                            this.f5385e.mo23120d(f5353k[0]);
                            this.f5382b.f5173g.f5385e.mo23120d(f5353k[1]);
                            return;
                        }
                        C1002f c1002f4 = this.f5388h;
                        if (c1002f4.f5348j) {
                            C1002f c1002f5 = this.f5389i;
                            if (c1002f5.f5348j) {
                                if (!c1002f.f5341c || !c1002f2.f5341c) {
                                    return;
                                }
                                m23104q(f5353k, c1002f4.f5345g + c1002f4.f5344f, c1002f5.f5345g - c1002f5.f5344f, c1002f.f5350l.get(0).f5345g + c1002f.f5344f, c1002f2.f5350l.get(0).f5345g - c1002f2.f5344f, m23293w2, m23291x);
                                this.f5385e.mo23120d(f5353k[0]);
                                this.f5382b.f5173g.f5385e.mo23120d(f5353k[1]);
                            }
                        }
                        C1002f c1002f6 = this.f5388h;
                        if (!c1002f6.f5341c || !this.f5389i.f5341c || !c1002f.f5341c || !c1002f2.f5341c) {
                            return;
                        }
                        m23104q(f5353k, c1002f6.f5350l.get(0).f5345g + this.f5388h.f5344f, this.f5389i.f5350l.get(0).f5345g - this.f5389i.f5344f, c1002f.f5350l.get(0).f5345g + c1002f.f5344f, c1002f2.f5350l.get(0).f5345g - c1002f2.f5344f, m23293w2, m23291x);
                        this.f5385e.mo23120d(f5353k[0]);
                        c1004g = this.f5382b.f5173g.f5385e;
                        m23081g = f5353k[1];
                    } else if (!z || !z3) {
                        if (z2 && z4) {
                            if (!c1002f.f5341c || !c1002f2.f5341c) {
                                return;
                            }
                            float m23293w3 = this.f5382b.m23293w();
                            int i5 = c1002f.f5350l.get(0).f5345g + c1002f.f5344f;
                            int i6 = c1002f2.f5350l.get(0).f5345g - c1002f2.f5344f;
                            if (m23291x != -1) {
                                if (m23291x == 0) {
                                    m23081g = m23081g(i6 - i5, 1);
                                    int i7 = (int) ((m23081g * m23293w3) + 0.5f);
                                    m23081g2 = m23081g(i7, 0);
                                    if (i7 != m23081g2) {
                                        f = m23081g2 / m23293w3;
                                        m23081g = (int) (f + 0.5f);
                                    }
                                    this.f5385e.mo23120d(m23081g2);
                                    c1004g = this.f5382b.f5173g.f5385e;
                                }
                            }
                            m23081g = m23081g(i6 - i5, 1);
                            int i8 = (int) ((m23081g / m23293w3) + 0.5f);
                            m23081g2 = m23081g(i8, 0);
                            if (i8 != m23081g2) {
                                f = m23081g2 * m23293w3;
                                m23081g = (int) (f + 0.5f);
                            }
                            this.f5385e.mo23120d(m23081g2);
                            c1004g = this.f5382b.f5173g.f5385e;
                        }
                    } else if (!this.f5388h.f5341c || !this.f5389i.f5341c) {
                        return;
                    } else {
                        float m23293w4 = this.f5382b.m23293w();
                        int i9 = this.f5388h.f5350l.get(0).f5345g + this.f5388h.f5344f;
                        int i10 = this.f5389i.f5350l.get(0).f5345g - this.f5389i.f5344f;
                        if (m23291x == -1 || m23291x == 0) {
                            m23081g3 = m23081g(i10 - i9, 0);
                            int i11 = (int) ((m23081g3 * m23293w4) + 0.5f);
                            m23081g4 = m23081g(i11, 1);
                            if (i11 != m23081g4) {
                                f2 = m23081g4 / m23293w4;
                                m23081g3 = (int) (f2 + 0.5f);
                            }
                            this.f5385e.mo23120d(m23081g3);
                            this.f5382b.f5173g.f5385e.mo23120d(m23081g4);
                        } else if (m23291x == 1) {
                            m23081g3 = m23081g(i10 - i9, 0);
                            int i12 = (int) ((m23081g3 / m23293w4) + 0.5f);
                            m23081g4 = m23081g(i12, 1);
                            if (i12 != m23081g4) {
                                f2 = m23081g4 * m23293w4;
                                m23081g3 = (int) (f2 + 0.5f);
                            }
                            this.f5385e.mo23120d(m23081g3);
                            this.f5382b.f5173g.f5385e.mo23120d(m23081g4);
                        }
                    }
                    c1004g.mo23120d(m23081g);
                } else {
                    int m23291x2 = c0982e2.m23291x();
                    if (m23291x2 != -1) {
                        if (m23291x2 == 0) {
                            C0982e c0982e3 = this.f5382b;
                            m23293w = c0982e3.f5173g.f5385e.f5345g / c0982e3.m23293w();
                            i = (int) (m23293w + 0.5f);
                            this.f5385e.mo23120d(i);
                        } else if (m23291x2 != 1) {
                            i = 0;
                            this.f5385e.mo23120d(i);
                        }
                    }
                    C0982e c0982e4 = this.f5382b;
                    m23293w = c0982e4.f5173g.f5385e.f5345g * c0982e4.m23293w();
                    i = (int) (m23293w + 0.5f);
                    this.f5385e.mo23120d(i);
                }
            }
        }
        C1002f c1002f7 = this.f5388h;
        if (c1002f7.f5341c) {
            C1002f c1002f8 = this.f5389i;
            if (!c1002f8.f5341c) {
                return;
            }
            if (c1002f7.f5348j && c1002f8.f5348j && this.f5385e.f5348j) {
                return;
            }
            if (!this.f5385e.f5348j && this.f5384d == C0982e.EnumC0984b.MATCH_CONSTRAINT) {
                C0982e c0982e5 = this.f5382b;
                if (c0982e5.f5193q == 0 && !c0982e5.m23324c0()) {
                    int i13 = this.f5388h.f5350l.get(0).f5345g;
                    C1002f c1002f9 = this.f5388h;
                    int i14 = i13 + c1002f9.f5344f;
                    int i15 = this.f5389i.f5350l.get(0).f5345g + this.f5389i.f5344f;
                    c1002f9.mo23120d(i14);
                    this.f5389i.mo23120d(i15);
                    this.f5385e.mo23120d(i15 - i14);
                    return;
                }
            }
            if (!this.f5385e.f5348j && this.f5384d == C0982e.EnumC0984b.MATCH_CONSTRAINT && this.f5381a == 1 && this.f5388h.f5350l.size() > 0 && this.f5389i.f5350l.size() > 0) {
                int min = Math.min((this.f5389i.f5350l.get(0).f5345g + this.f5389i.f5344f) - (this.f5388h.f5350l.get(0).f5345g + this.f5388h.f5344f), this.f5385e.f5351m);
                C0982e c0982e6 = this.f5382b;
                int i16 = c0982e6.f5201u;
                int max = Math.max(c0982e6.f5199t, min);
                if (i16 > 0) {
                    max = Math.min(i16, max);
                }
                this.f5385e.mo23120d(max);
            }
            if (!this.f5385e.f5348j) {
                return;
            }
            C1002f c1002f10 = this.f5388h.f5350l.get(0);
            C1002f c1002f11 = this.f5389i.f5350l.get(0);
            int i17 = c1002f10.f5345g + this.f5388h.f5344f;
            int i18 = c1002f11.f5345g + this.f5389i.f5344f;
            float m23287z = this.f5382b.m23287z();
            if (c1002f10 == c1002f11) {
                i17 = c1002f10.f5345g;
                i18 = c1002f11.f5345g;
                m23287z = 0.5f;
            }
            this.f5388h.mo23120d((int) (i17 + 0.5f + (((i18 - i17) - this.f5385e.f5345g) * m23287z)));
            this.f5389i.mo23120d(this.f5388h.f5345g + this.f5385e.f5345g);
        }
    }

    @Override // p006b.p021e.p024b.p025k.p026n.AbstractC1016p
    /* renamed from: d */
    public void mo23084d() {
        C0982e m23358L;
        C1002f c1002f;
        C1002f c1002f2;
        int m23338V;
        C1002f c1002f3;
        C0979d c0979d;
        List<AbstractC1000d> list;
        AbstractC1000d abstractC1000d;
        C1002f c1002f4;
        C1002f c1002f5;
        C1002f c1002f6;
        int m23338V2;
        C1002f c1002f7;
        C1002f c1002f8;
        int i;
        C0982e m23358L2;
        C0982e c0982e = this.f5382b;
        if (c0982e.f5163b) {
            this.f5385e.mo23120d(c0982e.m23340U());
        }
        if (!this.f5385e.f5348j) {
            C0982e.EnumC0984b m23378B = this.f5382b.m23378B();
            this.f5384d = m23378B;
            if (m23378B != C0982e.EnumC0984b.MATCH_CONSTRAINT) {
                C0982e.EnumC0984b enumC0984b = C0982e.EnumC0984b.MATCH_PARENT;
                if (m23378B == enumC0984b && (((m23358L2 = this.f5382b.m23358L()) != null && m23358L2.m23378B() == C0982e.EnumC0984b.FIXED) || m23358L2.m23378B() == enumC0984b)) {
                    int m23340U = (m23358L2.m23340U() - this.f5382b.f5143K.m23396f()) - this.f5382b.f5147M.m23396f();
                    m23086b(this.f5388h, m23358L2.f5171f.f5388h, this.f5382b.f5143K.m23396f());
                    m23086b(this.f5389i, m23358L2.f5171f.f5389i, -this.f5382b.f5147M.m23396f());
                    this.f5385e.mo23120d(m23340U);
                    return;
                } else if (this.f5384d == C0982e.EnumC0984b.FIXED) {
                    this.f5385e.mo23120d(this.f5382b.m23340U());
                }
            }
        } else {
            C0982e.EnumC0984b enumC0984b2 = this.f5384d;
            C0982e.EnumC0984b enumC0984b3 = C0982e.EnumC0984b.MATCH_PARENT;
            if (enumC0984b2 == enumC0984b3 && (((m23358L = this.f5382b.m23358L()) != null && m23358L.m23378B() == C0982e.EnumC0984b.FIXED) || m23358L.m23378B() == enumC0984b3)) {
                m23086b(this.f5388h, m23358L.f5171f.f5388h, this.f5382b.f5143K.m23396f());
                m23086b(this.f5389i, m23358L.f5171f.f5389i, -this.f5382b.f5147M.m23396f());
                return;
            }
        }
        C1004g c1004g = this.f5385e;
        if (c1004g.f5348j) {
            C0982e c0982e2 = this.f5382b;
            if (c0982e2.f5163b) {
                C0979d[] c0979dArr = c0982e2.f5154S;
                if (c0979dArr[0].f5117f != null && c0979dArr[1].f5117f != null) {
                    if (c0982e2.m23324c0()) {
                        this.f5388h.f5344f = this.f5382b.f5154S[0].m23396f();
                        c1002f3 = this.f5389i;
                        c0979d = this.f5382b.f5154S[1];
                        c1002f3.f5344f = -c0979d.m23396f();
                        return;
                    }
                    C1002f m23080h = m23080h(this.f5382b.f5154S[0]);
                    if (m23080h != null) {
                        m23086b(this.f5388h, m23080h, this.f5382b.f5154S[0].m23396f());
                    }
                    C1002f m23080h2 = m23080h(this.f5382b.f5154S[1]);
                    if (m23080h2 != null) {
                        m23086b(this.f5389i, m23080h2, -this.f5382b.f5154S[1].m23396f());
                    }
                    this.f5388h.f5340b = true;
                    this.f5389i.f5340b = true;
                    return;
                }
                if (c0979dArr[0].f5117f != null) {
                    c1002f5 = m23080h(c0979dArr[0]);
                    if (c1002f5 == null) {
                        return;
                    }
                    c1002f6 = this.f5388h;
                    m23338V2 = this.f5382b.f5154S[0].m23396f();
                } else if (c0979dArr[1].f5117f != null) {
                    C1002f m23080h3 = m23080h(c0979dArr[1]);
                    if (m23080h3 == null) {
                        return;
                    }
                    m23086b(this.f5389i, m23080h3, -this.f5382b.f5154S[1].m23396f());
                    c1002f7 = this.f5388h;
                    c1002f8 = this.f5389i;
                    i = -this.f5385e.f5345g;
                    m23086b(c1002f7, c1002f8, i);
                    return;
                } else if ((c0982e2 instanceof AbstractC0990i) || c0982e2.m23358L() == null || this.f5382b.mo23183p(C0979d.EnumC0981b.CENTER).f5117f != null) {
                    return;
                } else {
                    c1002f5 = this.f5382b.m23358L().f5171f.f5388h;
                    c1002f6 = this.f5388h;
                    m23338V2 = this.f5382b.m23338V();
                }
                m23086b(c1002f6, c1002f5, m23338V2);
                c1002f7 = this.f5389i;
                c1002f8 = this.f5388h;
                i = this.f5385e.f5345g;
                m23086b(c1002f7, c1002f8, i);
                return;
            }
        }
        if (this.f5384d == C0982e.EnumC0984b.MATCH_CONSTRAINT) {
            C0982e c0982e3 = this.f5382b;
            int i2 = c0982e3.f5193q;
            if (i2 == 2) {
                C0982e m23358L3 = c0982e3.m23358L();
                if (m23358L3 != null) {
                    C1004g c1004g2 = m23358L3.f5173g.f5385e;
                    this.f5385e.f5350l.add(c1004g2);
                    c1004g2.f5349k.add(this.f5385e);
                    C1004g c1004g3 = this.f5385e;
                    c1004g3.f5340b = true;
                    c1004g3.f5349k.add(this.f5388h);
                    list = this.f5385e.f5349k;
                    abstractC1000d = this.f5389i;
                    list.add(abstractC1000d);
                }
            } else if (i2 == 3) {
                if (c0982e3.f5195r == 3) {
                    this.f5388h.f5339a = this;
                    this.f5389i.f5339a = this;
                    C1012n c1012n = c0982e3.f5173g;
                    c1012n.f5388h.f5339a = this;
                    c1012n.f5389i.f5339a = this;
                    c1004g.f5339a = this;
                    if (c0982e3.m23320e0()) {
                        this.f5385e.f5350l.add(this.f5382b.f5173g.f5385e);
                        this.f5382b.f5173g.f5385e.f5349k.add(this.f5385e);
                        C1012n c1012n2 = this.f5382b.f5173g;
                        c1012n2.f5385e.f5339a = this;
                        this.f5385e.f5350l.add(c1012n2.f5388h);
                        this.f5385e.f5350l.add(this.f5382b.f5173g.f5389i);
                        this.f5382b.f5173g.f5388h.f5349k.add(this.f5385e);
                        list = this.f5382b.f5173g.f5389i.f5349k;
                        abstractC1000d = this.f5385e;
                        list.add(abstractC1000d);
                    } else if (this.f5382b.m23324c0()) {
                        this.f5382b.f5173g.f5385e.f5350l.add(this.f5385e);
                        list = this.f5385e.f5349k;
                        abstractC1000d = this.f5382b.f5173g.f5385e;
                        list.add(abstractC1000d);
                    } else {
                        c1002f4 = this.f5382b.f5173g.f5385e;
                    }
                } else {
                    C1004g c1004g4 = c0982e3.f5173g.f5385e;
                    c1004g.f5350l.add(c1004g4);
                    c1004g4.f5349k.add(this.f5385e);
                    this.f5382b.f5173g.f5388h.f5349k.add(this.f5385e);
                    this.f5382b.f5173g.f5389i.f5349k.add(this.f5385e);
                    C1004g c1004g5 = this.f5385e;
                    c1004g5.f5340b = true;
                    c1004g5.f5349k.add(this.f5388h);
                    this.f5385e.f5349k.add(this.f5389i);
                    this.f5388h.f5350l.add(this.f5385e);
                    c1002f4 = this.f5389i;
                }
                list = c1002f4.f5350l;
                abstractC1000d = this.f5385e;
                list.add(abstractC1000d);
            }
            c1002f3.f5344f = -c0979d.m23396f();
            return;
        }
        C0982e c0982e4 = this.f5382b;
        C0979d[] c0979dArr2 = c0982e4.f5154S;
        if (c0979dArr2[0].f5117f != null && c0979dArr2[1].f5117f != null) {
            if (c0982e4.m23324c0()) {
                this.f5388h.f5344f = this.f5382b.f5154S[0].m23396f();
                c1002f3 = this.f5389i;
                c0979d = this.f5382b.f5154S[1];
                c1002f3.f5344f = -c0979d.m23396f();
                return;
            }
            C1002f m23080h4 = m23080h(this.f5382b.f5154S[0]);
            C1002f m23080h5 = m23080h(this.f5382b.f5154S[1]);
            m23080h4.m23122b(this);
            m23080h5.m23122b(this);
            this.f5390j = AbstractC1016p.EnumC1018b.CENTER;
            return;
        }
        if (c0979dArr2[0].f5117f != null) {
            c1002f = m23080h(c0979dArr2[0]);
            if (c1002f == null) {
                return;
            }
            c1002f2 = this.f5388h;
            m23338V = this.f5382b.f5154S[0].m23396f();
        } else if (c0979dArr2[1].f5117f != null) {
            C1002f m23080h6 = m23080h(c0979dArr2[1]);
            if (m23080h6 == null) {
                return;
            }
            m23086b(this.f5389i, m23080h6, -this.f5382b.f5154S[1].m23396f());
            m23085c(this.f5388h, this.f5389i, -1, this.f5385e);
            return;
        } else if ((c0982e4 instanceof AbstractC0990i) || c0982e4.m23358L() == null) {
            return;
        } else {
            c1002f = this.f5382b.m23358L().f5171f.f5388h;
            c1002f2 = this.f5388h;
            m23338V = this.f5382b.m23338V();
        }
        m23086b(c1002f2, c1002f, m23338V);
        m23085c(this.f5389i, this.f5388h, 1, this.f5385e);
    }

    @Override // p006b.p021e.p024b.p025k.p026n.AbstractC1016p
    /* renamed from: e */
    public void mo23083e() {
        C1002f c1002f = this.f5388h;
        if (c1002f.f5348j) {
            this.f5382b.m23329Z0(c1002f.f5345g);
        }
    }

    @Override // p006b.p021e.p024b.p025k.p026n.AbstractC1016p
    /* renamed from: f */
    public void mo23082f() {
        this.f5383c = null;
        this.f5388h.m23121c();
        this.f5389i.m23121c();
        this.f5385e.m23121c();
        this.f5387g = false;
    }

    @Override // p006b.p021e.p024b.p025k.p026n.AbstractC1016p
    /* renamed from: m */
    public boolean mo23075m() {
        return this.f5384d != C0982e.EnumC0984b.MATCH_CONSTRAINT || this.f5382b.f5193q == 0;
    }

    /* renamed from: r */
    public void m23103r() {
        this.f5387g = false;
        this.f5388h.m23121c();
        this.f5388h.f5348j = false;
        this.f5389i.m23121c();
        this.f5389i.f5348j = false;
        this.f5385e.f5348j = false;
    }

    public String toString() {
        return "HorizontalRun " + this.f5382b.m23297u();
    }
}
