package p006b.p021e.p024b.p025k.p026n;

import p006b.p021e.p024b.p025k.AbstractC0990i;
import p006b.p021e.p024b.p025k.C0979d;
import p006b.p021e.p024b.p025k.C0982e;
import p006b.p021e.p024b.p025k.p026n.AbstractC1016p;
import p006b.p021e.p024b.p025k.p026n.C1002f;

/* renamed from: b.e.b.k.n.n */
/* loaded from: classes.dex */
public class C1012n extends AbstractC1016p {

    /* renamed from: k */
    public C1002f f5363k;

    /* renamed from: l */
    C1004g f5364l = null;

    /* renamed from: b.e.b.k.n.n$a */
    /* loaded from: classes.dex */
    static /* synthetic */ class C1013a {

        /* renamed from: a */
        static final /* synthetic */ int[] f5365a;

        static {
            int[] iArr = new int[AbstractC1016p.EnumC1018b.values().length];
            f5365a = iArr;
            try {
                iArr[AbstractC1016p.EnumC1018b.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f5365a[AbstractC1016p.EnumC1018b.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f5365a[AbstractC1016p.EnumC1018b.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public C1012n(C0982e c0982e) {
        super(c0982e);
        C1002f c1002f = new C1002f(this);
        this.f5363k = c1002f;
        this.f5388h.f5343e = C1002f.EnumC1003a.TOP;
        this.f5389i.f5343e = C1002f.EnumC1003a.BOTTOM;
        c1002f.f5343e = C1002f.EnumC1003a.BASELINE;
        this.f5386f = 1;
    }

    @Override // p006b.p021e.p024b.p025k.p026n.AbstractC1016p, p006b.p021e.p024b.p025k.p026n.AbstractC1000d
    /* renamed from: a */
    public void mo23087a(AbstractC1000d abstractC1000d) {
        int i;
        float m23293w;
        int i2 = C1013a.f5365a[this.f5390j.ordinal()];
        if (i2 == 1) {
            m23072p(abstractC1000d);
        } else if (i2 == 2) {
            m23073o(abstractC1000d);
        } else if (i2 == 3) {
            C0982e c0982e = this.f5382b;
            m23074n(abstractC1000d, c0982e.f5145L, c0982e.f5149N, 1);
            return;
        }
        C1004g c1004g = this.f5385e;
        if (c1004g.f5341c && !c1004g.f5348j && this.f5384d == C0982e.EnumC0984b.MATCH_CONSTRAINT) {
            C0982e c0982e2 = this.f5382b;
            int i3 = c0982e2.f5195r;
            if (i3 == 2) {
                C0982e m23358L = c0982e2.m23358L();
                if (m23358L != null) {
                    C1004g c1004g2 = m23358L.f5173g.f5385e;
                    if (c1004g2.f5348j) {
                        i = (int) ((c1004g2.f5345g * this.f5382b.f5209y) + 0.5f);
                        this.f5385e.mo23120d(i);
                    }
                }
            } else if (i3 == 3 && c0982e2.f5171f.f5385e.f5348j) {
                int m23291x = c0982e2.m23291x();
                if (m23291x != -1) {
                    if (m23291x == 0) {
                        C0982e c0982e3 = this.f5382b;
                        m23293w = c0982e3.f5171f.f5385e.f5345g * c0982e3.m23293w();
                        i = (int) (m23293w + 0.5f);
                        this.f5385e.mo23120d(i);
                    } else if (m23291x != 1) {
                        i = 0;
                        this.f5385e.mo23120d(i);
                    }
                }
                C0982e c0982e4 = this.f5382b;
                m23293w = c0982e4.f5171f.f5385e.f5345g / c0982e4.m23293w();
                i = (int) (m23293w + 0.5f);
                this.f5385e.mo23120d(i);
            }
        }
        C1002f c1002f = this.f5388h;
        if (c1002f.f5341c) {
            C1002f c1002f2 = this.f5389i;
            if (!c1002f2.f5341c) {
                return;
            }
            if (c1002f.f5348j && c1002f2.f5348j && this.f5385e.f5348j) {
                return;
            }
            if (!this.f5385e.f5348j && this.f5384d == C0982e.EnumC0984b.MATCH_CONSTRAINT) {
                C0982e c0982e5 = this.f5382b;
                if (c0982e5.f5193q == 0 && !c0982e5.m23320e0()) {
                    int i4 = this.f5388h.f5350l.get(0).f5345g;
                    C1002f c1002f3 = this.f5388h;
                    int i5 = i4 + c1002f3.f5344f;
                    int i6 = this.f5389i.f5350l.get(0).f5345g + this.f5389i.f5344f;
                    c1002f3.mo23120d(i5);
                    this.f5389i.mo23120d(i6);
                    this.f5385e.mo23120d(i6 - i5);
                    return;
                }
            }
            if (!this.f5385e.f5348j && this.f5384d == C0982e.EnumC0984b.MATCH_CONSTRAINT && this.f5381a == 1 && this.f5388h.f5350l.size() > 0 && this.f5389i.f5350l.size() > 0) {
                int i7 = (this.f5389i.f5350l.get(0).f5345g + this.f5389i.f5344f) - (this.f5388h.f5350l.get(0).f5345g + this.f5388h.f5344f);
                C1004g c1004g3 = this.f5385e;
                int i8 = c1004g3.f5351m;
                if (i7 < i8) {
                    c1004g3.mo23120d(i7);
                } else {
                    c1004g3.mo23120d(i8);
                }
            }
            if (!this.f5385e.f5348j || this.f5388h.f5350l.size() <= 0 || this.f5389i.f5350l.size() <= 0) {
                return;
            }
            C1002f c1002f4 = this.f5388h.f5350l.get(0);
            C1002f c1002f5 = this.f5389i.f5350l.get(0);
            int i9 = c1002f4.f5345g + this.f5388h.f5344f;
            int i10 = c1002f5.f5345g + this.f5389i.f5344f;
            float m23350P = this.f5382b.m23350P();
            if (c1002f4 == c1002f5) {
                i9 = c1002f4.f5345g;
                i10 = c1002f5.f5345g;
                m23350P = 0.5f;
            }
            this.f5388h.mo23120d((int) (i9 + 0.5f + (((i10 - i9) - this.f5385e.f5345g) * m23350P)));
            this.f5389i.mo23120d(this.f5388h.f5345g + this.f5385e.f5345g);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x02e3, code lost:
        if (r9.f5382b.m23334X() != false) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x02e5, code lost:
        r0 = r9.f5363k;
        r1 = r9.f5388h;
        r2 = r9.f5364l;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x033e, code lost:
        if (r0.f5384d == r1) goto L123;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x03e9, code lost:
        r0.f5385e.f5349k.add(r9.f5385e);
        r9.f5385e.f5350l.add(r9.f5382b.f5171f.f5385e);
        r9.f5385e.f5339a = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x0370, code lost:
        if (r9.f5382b.m23334X() != false) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x03e7, code lost:
        if (r0.f5384d == r1) goto L123;
     */
    /* JADX WARN: Removed duplicated region for block: B:106:0x040d  */
    /* JADX WARN: Removed duplicated region for block: B:108:? A[RETURN, SYNTHETIC] */
    @Override // p006b.p021e.p024b.p025k.p026n.AbstractC1016p
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo23084d() {
        C0982e m23358L;
        C1009l c1009l;
        C1002f c1002f;
        C1002f c1002f2;
        C1004g c1004g;
        AbstractC1016p abstractC1016p;
        C1002f c1002f3;
        C1002f c1002f4;
        int i;
        C0982e m23358L2;
        C0982e c0982e = this.f5382b;
        if (c0982e.f5163b) {
            this.f5385e.mo23120d(c0982e.m23289y());
        }
        if (!this.f5385e.f5348j) {
            this.f5384d = this.f5382b.m23346R();
            if (this.f5382b.m23334X()) {
                this.f5364l = new C0995a(this);
            }
            C0982e.EnumC0984b enumC0984b = this.f5384d;
            if (enumC0984b != C0982e.EnumC0984b.MATCH_CONSTRAINT) {
                if (enumC0984b == C0982e.EnumC0984b.MATCH_PARENT && (m23358L2 = this.f5382b.m23358L()) != null && m23358L2.m23346R() == C0982e.EnumC0984b.FIXED) {
                    int m23289y = (m23358L2.m23289y() - this.f5382b.f5145L.m23396f()) - this.f5382b.f5149N.m23396f();
                    m23086b(this.f5388h, m23358L2.f5173g.f5388h, this.f5382b.f5145L.m23396f());
                    m23086b(this.f5389i, m23358L2.f5173g.f5389i, -this.f5382b.f5149N.m23396f());
                    this.f5385e.mo23120d(m23289y);
                    return;
                } else if (this.f5384d == C0982e.EnumC0984b.FIXED) {
                    this.f5385e.mo23120d(this.f5382b.m23289y());
                }
            }
        } else if (this.f5384d == C0982e.EnumC0984b.MATCH_PARENT && (m23358L = this.f5382b.m23358L()) != null && m23358L.m23346R() == C0982e.EnumC0984b.FIXED) {
            m23086b(this.f5388h, m23358L.f5173g.f5388h, this.f5382b.f5145L.m23396f());
            m23086b(this.f5389i, m23358L.f5173g.f5389i, -this.f5382b.f5149N.m23396f());
            return;
        }
        C1004g c1004g2 = this.f5385e;
        boolean z = c1004g2.f5348j;
        if (z) {
            C0982e c0982e2 = this.f5382b;
            if (c0982e2.f5163b) {
                C0979d[] c0979dArr = c0982e2.f5154S;
                if (c0979dArr[2].f5117f != null && c0979dArr[3].f5117f != null) {
                    if (c0982e2.m23320e0()) {
                        this.f5388h.f5344f = this.f5382b.f5154S[2].m23396f();
                        this.f5389i.f5344f = -this.f5382b.f5154S[3].m23396f();
                    } else {
                        C1002f m23080h = m23080h(this.f5382b.f5154S[2]);
                        if (m23080h != null) {
                            m23086b(this.f5388h, m23080h, this.f5382b.f5154S[2].m23396f());
                        }
                        C1002f m23080h2 = m23080h(this.f5382b.f5154S[3]);
                        if (m23080h2 != null) {
                            m23086b(this.f5389i, m23080h2, -this.f5382b.f5154S[3].m23396f());
                        }
                        this.f5388h.f5340b = true;
                        this.f5389i.f5340b = true;
                    }
                    if (!this.f5382b.m23334X()) {
                        return;
                    }
                } else if (c0979dArr[2].f5117f != null) {
                    C1002f m23080h3 = m23080h(c0979dArr[2]);
                    if (m23080h3 == null) {
                        return;
                    }
                    m23086b(this.f5388h, m23080h3, this.f5382b.f5154S[2].m23396f());
                    m23086b(this.f5389i, this.f5388h, this.f5385e.f5345g);
                    if (!this.f5382b.m23334X()) {
                        return;
                    }
                } else if (c0979dArr[3].f5117f != null) {
                    C1002f m23080h4 = m23080h(c0979dArr[3]);
                    if (m23080h4 != null) {
                        m23086b(this.f5389i, m23080h4, -this.f5382b.f5154S[3].m23396f());
                        m23086b(this.f5388h, this.f5389i, -this.f5385e.f5345g);
                    }
                    if (!this.f5382b.m23334X()) {
                        return;
                    }
                } else if (c0979dArr[4].f5117f != null) {
                    C1002f m23080h5 = m23080h(c0979dArr[4]);
                    if (m23080h5 == null) {
                        return;
                    }
                    m23086b(this.f5363k, m23080h5, 0);
                    m23086b(this.f5388h, this.f5363k, -this.f5382b.m23305q());
                    c1002f3 = this.f5389i;
                    c1002f4 = this.f5388h;
                    i = this.f5385e.f5345g;
                    m23086b(c1002f3, c1002f4, i);
                    return;
                } else if ((c0982e2 instanceof AbstractC0990i) || c0982e2.m23358L() == null || this.f5382b.mo23183p(C0979d.EnumC0981b.CENTER).f5117f != null) {
                    return;
                } else {
                    m23086b(this.f5388h, this.f5382b.m23358L().f5173g.f5388h, this.f5382b.m23336W());
                    m23086b(this.f5389i, this.f5388h, this.f5385e.f5345g);
                    if (!this.f5382b.m23334X()) {
                        return;
                    }
                }
                c1002f3 = this.f5363k;
                c1002f4 = this.f5388h;
                i = this.f5382b.m23305q();
                m23086b(c1002f3, c1002f4, i);
                return;
            }
        }
        if (z || this.f5384d != C0982e.EnumC0984b.MATCH_CONSTRAINT) {
            c1004g2.m23122b(this);
        } else {
            C0982e c0982e3 = this.f5382b;
            int i2 = c0982e3.f5195r;
            if (i2 == 2) {
                C0982e m23358L3 = c0982e3.m23358L();
                if (m23358L3 != null) {
                    abstractC1016p = m23358L3.f5173g;
                    C1004g c1004g3 = abstractC1016p.f5385e;
                    this.f5385e.f5350l.add(c1004g3);
                    c1004g3.f5349k.add(this.f5385e);
                    C1004g c1004g4 = this.f5385e;
                    c1004g4.f5340b = true;
                    c1004g4.f5349k.add(this.f5388h);
                    this.f5385e.f5349k.add(this.f5389i);
                }
            } else if (i2 == 3 && !c0982e3.m23320e0()) {
                C0982e c0982e4 = this.f5382b;
                if (c0982e4.f5193q != 3) {
                    abstractC1016p = c0982e4.f5171f;
                    C1004g c1004g32 = abstractC1016p.f5385e;
                    this.f5385e.f5350l.add(c1004g32);
                    c1004g32.f5349k.add(this.f5385e);
                    C1004g c1004g42 = this.f5385e;
                    c1004g42.f5340b = true;
                    c1004g42.f5349k.add(this.f5388h);
                    this.f5385e.f5349k.add(this.f5389i);
                }
            }
        }
        C0982e c0982e5 = this.f5382b;
        C0979d[] c0979dArr2 = c0982e5.f5154S;
        if (c0979dArr2[2].f5117f == null || c0979dArr2[3].f5117f == null) {
            if (c0979dArr2[2].f5117f != null) {
                C1002f m23080h6 = m23080h(c0979dArr2[2]);
                if (m23080h6 != null) {
                    m23086b(this.f5388h, m23080h6, this.f5382b.f5154S[2].m23396f());
                    m23085c(this.f5389i, this.f5388h, 1, this.f5385e);
                    if (this.f5382b.m23334X()) {
                        m23085c(this.f5363k, this.f5388h, 1, this.f5364l);
                    }
                    C0982e.EnumC0984b enumC0984b2 = this.f5384d;
                    C0982e.EnumC0984b enumC0984b3 = C0982e.EnumC0984b.MATCH_CONSTRAINT;
                    if (enumC0984b2 == enumC0984b3 && this.f5382b.m23293w() > 0.0f) {
                        c1009l = this.f5382b.f5171f;
                    }
                }
            } else if (c0979dArr2[3].f5117f != null) {
                C1002f m23080h7 = m23080h(c0979dArr2[3]);
                if (m23080h7 != null) {
                    m23086b(this.f5389i, m23080h7, -this.f5382b.f5154S[3].m23396f());
                    m23085c(this.f5388h, this.f5389i, -1, this.f5385e);
                }
            } else if (c0979dArr2[4].f5117f != null) {
                C1002f m23080h8 = m23080h(c0979dArr2[4]);
                if (m23080h8 != null) {
                    m23086b(this.f5363k, m23080h8, 0);
                    m23085c(this.f5388h, this.f5363k, -1, this.f5364l);
                    c1002f = this.f5389i;
                    c1002f2 = this.f5388h;
                    c1004g = this.f5385e;
                }
            } else if (!(c0982e5 instanceof AbstractC0990i) && c0982e5.m23358L() != null) {
                m23086b(this.f5388h, this.f5382b.m23358L().f5173g.f5388h, this.f5382b.m23336W());
                m23085c(this.f5389i, this.f5388h, 1, this.f5385e);
                if (this.f5382b.m23334X()) {
                    m23085c(this.f5363k, this.f5388h, 1, this.f5364l);
                }
                C0982e.EnumC0984b enumC0984b4 = this.f5384d;
                C0982e.EnumC0984b enumC0984b5 = C0982e.EnumC0984b.MATCH_CONSTRAINT;
                if (enumC0984b4 == enumC0984b5 && this.f5382b.m23293w() > 0.0f) {
                    c1009l = this.f5382b.f5171f;
                }
            }
            if (this.f5385e.f5350l.size() == 0) {
                return;
            }
            this.f5385e.f5341c = true;
            return;
        } else if (c0982e5.m23320e0()) {
            this.f5388h.f5344f = this.f5382b.f5154S[2].m23396f();
            this.f5389i.f5344f = -this.f5382b.f5154S[3].m23396f();
        } else {
            C1002f m23080h9 = m23080h(this.f5382b.f5154S[2]);
            C1002f m23080h10 = m23080h(this.f5382b.f5154S[3]);
            m23080h9.m23122b(this);
            m23080h10.m23122b(this);
            this.f5390j = AbstractC1016p.EnumC1018b.CENTER;
        }
        m23085c(c1002f, c1002f2, 1, c1004g);
        if (this.f5385e.f5350l.size() == 0) {
        }
    }

    @Override // p006b.p021e.p024b.p025k.p026n.AbstractC1016p
    /* renamed from: e */
    public void mo23083e() {
        C1002f c1002f = this.f5388h;
        if (c1002f.f5348j) {
            this.f5382b.m23327a1(c1002f.f5345g);
        }
    }

    @Override // p006b.p021e.p024b.p025k.p026n.AbstractC1016p
    /* renamed from: f */
    public void mo23082f() {
        this.f5383c = null;
        this.f5388h.m23121c();
        this.f5389i.m23121c();
        this.f5363k.m23121c();
        this.f5385e.m23121c();
        this.f5387g = false;
    }

    @Override // p006b.p021e.p024b.p025k.p026n.AbstractC1016p
    /* renamed from: m */
    public boolean mo23075m() {
        return this.f5384d != C0982e.EnumC0984b.MATCH_CONSTRAINT || this.f5382b.f5195r == 0;
    }

    /* renamed from: q */
    public void m23098q() {
        this.f5387g = false;
        this.f5388h.m23121c();
        this.f5388h.f5348j = false;
        this.f5389i.m23121c();
        this.f5389i.f5348j = false;
        this.f5363k.m23121c();
        this.f5363k.f5348j = false;
        this.f5385e.f5348j = false;
    }

    public String toString() {
        return "VerticalRun " + this.f5382b.m23297u();
    }
}
