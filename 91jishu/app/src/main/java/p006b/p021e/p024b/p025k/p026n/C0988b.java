package p006b.p021e.p024b.p025k.p026n;

import java.util.ArrayList;
import p006b.p021e.p024b.C0956d;
import p006b.p021e.p024b.p025k.AbstractC0982i;
import p006b.p021e.p024b.p025k.C0968a;
import p006b.p021e.p024b.p025k.C0971d;
import p006b.p021e.p024b.p025k.C0974e;
import p006b.p021e.p024b.p025k.C0977f;
import p006b.p021e.p024b.p025k.C0980h;
import p006b.p021e.p024b.p025k.C0984k;
import p006b.p021e.p024b.p025k.C0985l;

/* renamed from: b.e.b.k.n.b */
/* loaded from: classes.dex */
public class C0988b {

    /* renamed from: a */
    private final ArrayList<C0974e> f5327a = new ArrayList<>();

    /* renamed from: b */
    private C0989a f5328b = new C0989a();

    /* renamed from: c */
    private C0977f f5329c;

    /* renamed from: b.e.b.k.n.b$a */
    /* loaded from: classes.dex */
    public static class C0989a {

        /* renamed from: a */
        public static int f5330a = 0;

        /* renamed from: b */
        public static int f5331b = 1;

        /* renamed from: c */
        public static int f5332c = 2;

        /* renamed from: d */
        public C0974e.EnumC0976b f5333d;

        /* renamed from: e */
        public C0974e.EnumC0976b f5334e;

        /* renamed from: f */
        public int f5335f;

        /* renamed from: g */
        public int f5336g;

        /* renamed from: h */
        public int f5337h;

        /* renamed from: i */
        public int f5338i;

        /* renamed from: j */
        public int f5339j;

        /* renamed from: k */
        public boolean f5340k;

        /* renamed from: l */
        public boolean f5341l;

        /* renamed from: m */
        public int f5342m;
    }

    /* renamed from: b.e.b.k.n.b$b */
    /* loaded from: classes.dex */
    public interface AbstractC0990b {
        /* renamed from: a */
        void mo22096a();

        /* renamed from: b */
        void mo22095b(C0974e c0974e, C0989a c0989a);
    }

    public C0988b(C0977f c0977f) {
        this.f5329c = c0977f;
    }

    /* renamed from: a */
    private boolean m22101a(AbstractC0990b abstractC0990b, C0974e c0974e, int i) {
        this.f5328b.f5333d = c0974e.m22333B();
        this.f5328b.f5334e = c0974e.m22301R();
        this.f5328b.f5335f = c0974e.m22295U();
        this.f5328b.f5336g = c0974e.m22244y();
        C0989a c0989a = this.f5328b;
        c0989a.f5341l = false;
        c0989a.f5342m = i;
        C0974e.EnumC0976b enumC0976b = c0989a.f5333d;
        C0974e.EnumC0976b enumC0976b2 = C0974e.EnumC0976b.MATCH_CONSTRAINT;
        boolean z = enumC0976b == enumC0976b2;
        boolean z2 = c0989a.f5334e == enumC0976b2;
        boolean z3 = z && c0974e.f5176Z > 0.0f;
        boolean z4 = z2 && c0974e.f5176Z > 0.0f;
        if (z3 && c0974e.f5212s[0] == 4) {
            c0989a.f5333d = C0974e.EnumC0976b.FIXED;
        }
        if (z4 && c0974e.f5212s[1] == 4) {
            c0989a.f5334e = C0974e.EnumC0976b.FIXED;
        }
        abstractC0990b.mo22095b(c0974e, c0989a);
        c0974e.m22286Y0(this.f5328b.f5337h);
        c0974e.m22241z0(this.f5328b.f5338i);
        c0974e.m22243y0(this.f5328b.f5340k);
        c0974e.m22262o0(this.f5328b.f5339j);
        C0989a c0989a2 = this.f5328b;
        c0989a2.f5342m = C0989a.f5330a;
        return c0989a2.f5341l;
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x008d, code lost:
        if (r8 != r9) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0094, code lost:
        if (r5.f5176Z <= 0.0f) goto L60;
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m22100b(C0977f c0977f) {
        C1001l c1001l;
        C1004n c1004n;
        int size = c0977f.f5326N0.size();
        boolean m22234G1 = c0977f.m22234G1(64);
        AbstractC0990b m22213v1 = c0977f.m22213v1();
        for (int i = 0; i < size; i++) {
            C0974e c0974e = c0977f.f5326N0.get(i);
            if (!(c0974e instanceof C0980h) && !(c0974e instanceof C0968a) && !c0974e.m22273f0() && (!m22234G1 || (c1001l = c0974e.f5186f) == null || (c1004n = c0974e.f5188g) == null || !c1001l.f5400e.f5363j || !c1004n.f5400e.f5363j)) {
                C0974e.EnumC0976b m22250v = c0974e.m22250v(0);
                boolean z = true;
                C0974e.EnumC0976b m22250v2 = c0974e.m22250v(1);
                C0974e.EnumC0976b enumC0976b = C0974e.EnumC0976b.MATCH_CONSTRAINT;
                boolean z2 = m22250v == enumC0976b && c0974e.f5208q != 1 && m22250v2 == enumC0976b && c0974e.f5210r != 1;
                if (!z2 && c0977f.m22234G1(1) && !(c0974e instanceof C0985l)) {
                    if (m22250v == enumC0976b && c0974e.f5208q == 0 && m22250v2 != enumC0976b && !c0974e.m22279c0()) {
                        z2 = true;
                    }
                    if (m22250v2 == enumC0976b && c0974e.f5210r == 0 && m22250v != enumC0976b && !c0974e.m22279c0()) {
                        z2 = true;
                    }
                    if (m22250v != enumC0976b) {
                    }
                }
                z = z2;
                if (z) {
                    continue;
                } else {
                    m22101a(m22213v1, c0974e, C0989a.f5330a);
                    if (c0977f.f5234S0 != null) {
                        throw null;
                    }
                }
            }
        }
        m22213v1.mo22096a();
    }

    /* renamed from: c */
    private void m22099c(C0977f c0977f, String str, int i, int i2) {
        int m22317J = c0977f.m22317J();
        int m22319I = c0977f.m22319I();
        c0977f.m22306O0(0);
        c0977f.m22308N0(0);
        c0977f.m22286Y0(i);
        c0977f.m22241z0(i2);
        c0977f.m22306O0(m22317J);
        c0977f.m22308N0(m22319I);
        this.f5329c.mo22106f1();
    }

    /* renamed from: d */
    public long m22098d(C0977f c0977f, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        boolean z;
        int i10;
        int i11;
        boolean z2;
        boolean z3;
        boolean z4;
        int i12;
        boolean z5;
        int i13;
        int i14;
        boolean z6;
        AbstractC0990b m22213v1 = c0977f.m22213v1();
        int size = c0977f.f5326N0.size();
        int m22295U = c0977f.m22295U();
        int m22244y = c0977f.m22244y();
        boolean m22131b = C0984k.m22131b(i, 128);
        boolean z7 = m22131b || C0984k.m22131b(i, 64);
        if (z7) {
            for (int i15 = 0; i15 < size; i15++) {
                C0974e c0974e = c0977f.f5326N0.get(i15);
                C0974e.EnumC0976b m22333B = c0974e.m22333B();
                C0974e.EnumC0976b enumC0976b = C0974e.EnumC0976b.MATCH_CONSTRAINT;
                boolean z8 = (m22333B == enumC0976b) && (c0974e.m22301R() == enumC0976b) && c0974e.m22248w() > 0.0f;
                if ((c0974e.m22279c0() && z8) || ((c0974e.m22275e0() && z8) || (c0974e instanceof C0985l) || c0974e.m22279c0() || c0974e.m22275e0())) {
                    z7 = false;
                    break;
                }
            }
        }
        if (!z7 || C0956d.f5036g == null) {
            boolean z9 = z7 & ((i4 == 1073741824 && i6 == 1073741824) || m22131b);
            if (z9) {
                int min = Math.min(c0977f.m22321H(), i5);
                int min2 = Math.min(c0977f.m22323G(), i7);
                if (i4 == 1073741824 && c0977f.m22295U() != min) {
                    c0977f.m22286Y0(min);
                    c0977f.m22209z1();
                }
                if (i6 == 1073741824 && c0977f.m22244y() != min2) {
                    c0977f.m22241z0(min2);
                    c0977f.m22209z1();
                }
                if (i4 == 1073741824 && i6 == 1073741824) {
                    z = c0977f.m22216s1(m22131b);
                    i10 = 2;
                } else {
                    boolean m22215t1 = c0977f.m22215t1(m22131b);
                    if (i4 == 1073741824) {
                        m22215t1 &= c0977f.m22214u1(m22131b, 0);
                        i10 = 1;
                    } else {
                        i10 = 0;
                    }
                    if (i6 == 1073741824) {
                        z = c0977f.m22214u1(m22131b, 1) & m22215t1;
                        i10++;
                    } else {
                        z = m22215t1;
                    }
                }
                if (z) {
                    c0977f.mo22227c1(i4 == 1073741824, i6 == 1073741824);
                }
            } else {
                z = false;
                i10 = 0;
            }
            if (z && i10 == 2) {
                return 0L;
            }
            int m22212w1 = c0977f.m22212w1();
            if (size > 0) {
                m22100b(c0977f);
            }
            m22097e(c0977f);
            int size2 = this.f5327a.size();
            if (size > 0) {
                m22099c(c0977f, "First pass", m22295U, m22244y);
            }
            if (size2 > 0) {
                C0974e.EnumC0976b m22333B2 = c0977f.m22333B();
                C0974e.EnumC0976b enumC0976b2 = C0974e.EnumC0976b.WRAP_CONTENT;
                boolean z10 = m22333B2 == enumC0976b2;
                boolean z11 = c0977f.m22301R() == enumC0976b2;
                int max = Math.max(c0977f.m22295U(), this.f5329c.m22317J());
                int max2 = Math.max(c0977f.m22244y(), this.f5329c.m22319I());
                int i16 = 0;
                boolean z12 = false;
                while (i16 < size2) {
                    C0974e c0974e2 = this.f5327a.get(i16);
                    if (!(c0974e2 instanceof C0985l)) {
                        i13 = m22212w1;
                        i14 = m22295U;
                    } else {
                        int m22295U2 = c0974e2.m22295U();
                        i13 = m22212w1;
                        int m22244y2 = c0974e2.m22244y();
                        i14 = m22295U;
                        boolean m22101a = m22101a(m22213v1, c0974e2, C0989a.f5331b) | z12;
                        if (c0977f.f5234S0 != null) {
                            throw null;
                        }
                        int m22295U3 = c0974e2.m22295U();
                        int m22244y3 = c0974e2.m22244y();
                        if (m22295U3 != m22295U2) {
                            c0974e2.m22286Y0(m22295U3);
                            if (z10 && c0974e2.m22309N() > max) {
                                max = Math.max(max, c0974e2.m22309N() + c0974e2.mo22138p(C0971d.EnumC0973b.RIGHT).m22351f());
                            }
                            z6 = true;
                        } else {
                            z6 = m22101a;
                        }
                        if (m22244y3 != m22244y2) {
                            c0974e2.m22241z0(m22244y3);
                            if (z11 && c0974e2.m22256s() > max2) {
                                max2 = Math.max(max2, c0974e2.m22256s() + c0974e2.mo22138p(C0971d.EnumC0973b.BOTTOM).m22351f());
                            }
                            z6 = true;
                        }
                        z12 = z6 | ((C0985l) c0974e2).m22117r1();
                    }
                    i16++;
                    m22212w1 = i13;
                    m22295U = i14;
                }
                int i17 = m22212w1;
                int i18 = m22295U;
                int i19 = 0;
                int i20 = 2;
                while (i19 < i20) {
                    int i21 = 0;
                    while (i21 < size2) {
                        C0974e c0974e3 = this.f5327a.get(i21);
                        if ((!(c0974e3 instanceof AbstractC0982i) || (c0974e3 instanceof C0985l)) && !(c0974e3 instanceof C0980h) && c0974e3.m22297T() != 8 && ((!z9 || !c0974e3.f5186f.f5400e.f5363j || !c0974e3.f5188g.f5400e.f5363j) && !(c0974e3 instanceof C0985l))) {
                            int m22295U4 = c0974e3.m22295U();
                            int m22244y4 = c0974e3.m22244y();
                            z4 = z9;
                            int m22260q = c0974e3.m22260q();
                            int i22 = C0989a.f5331b;
                            i12 = size2;
                            if (i19 == 1) {
                                i22 = C0989a.f5332c;
                            }
                            boolean m22101a2 = m22101a(m22213v1, c0974e3, i22) | z12;
                            if (c0977f.f5234S0 != null) {
                                throw null;
                            }
                            int m22295U5 = c0974e3.m22295U();
                            int m22244y5 = c0974e3.m22244y();
                            if (m22295U5 != m22295U4) {
                                c0974e3.m22286Y0(m22295U5);
                                if (z10 && c0974e3.m22309N() > max) {
                                    max = Math.max(max, c0974e3.m22309N() + c0974e3.mo22138p(C0971d.EnumC0973b.RIGHT).m22351f());
                                }
                                z5 = true;
                            } else {
                                z5 = m22101a2;
                            }
                            if (m22244y5 != m22244y4) {
                                c0974e3.m22241z0(m22244y5);
                                if (z11 && c0974e3.m22256s() > max2) {
                                    max2 = Math.max(max2, c0974e3.m22256s() + c0974e3.mo22138p(C0971d.EnumC0973b.BOTTOM).m22351f());
                                }
                                z5 = true;
                            }
                            z12 = (!c0974e3.m22289X() || m22260q == c0974e3.m22260q()) ? z5 : true;
                        } else {
                            z4 = z9;
                            i12 = size2;
                        }
                        i21++;
                        size2 = i12;
                        z9 = z4;
                    }
                    boolean z13 = z9;
                    int i23 = size2;
                    if (!z12) {
                        break;
                    }
                    m22099c(c0977f, "intermediate pass", i18, m22244y);
                    i19++;
                    size2 = i23;
                    z9 = z13;
                    i20 = 2;
                    z12 = false;
                }
                if (z12) {
                    m22099c(c0977f, "2nd pass", i18, m22244y);
                    if (c0977f.m22295U() < max) {
                        c0977f.m22286Y0(max);
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (c0977f.m22244y() < max2) {
                        c0977f.m22241z0(max2);
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    if (z3) {
                        m22099c(c0977f, "3rd pass", i18, m22244y);
                    }
                }
                i11 = i17;
            } else {
                i11 = m22212w1;
            }
            c0977f.m22231J1(i11);
            return 0L;
        }
        throw null;
    }

    /* renamed from: e */
    public void m22097e(C0977f c0977f) {
        this.f5327a.clear();
        int size = c0977f.f5326N0.size();
        for (int i = 0; i < size; i++) {
            C0974e c0974e = c0977f.f5326N0.get(i);
            C0974e.EnumC0976b m22333B = c0974e.m22333B();
            C0974e.EnumC0976b enumC0976b = C0974e.EnumC0976b.MATCH_CONSTRAINT;
            if (m22333B == enumC0976b || c0974e.m22301R() == enumC0976b) {
                this.f5327a.add(c0974e);
            }
        }
        c0977f.m22209z1();
    }
}
