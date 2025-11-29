package p006b.p021e.p024b.p025k.p026n;

import java.util.ArrayList;
import p006b.p021e.p024b.C0964d;
import p006b.p021e.p024b.p025k.AbstractC0990i;
import p006b.p021e.p024b.p025k.C0976a;
import p006b.p021e.p024b.p025k.C0979d;
import p006b.p021e.p024b.p025k.C0982e;
import p006b.p021e.p024b.p025k.C0985f;
import p006b.p021e.p024b.p025k.C0988h;
import p006b.p021e.p024b.p025k.C0992k;
import p006b.p021e.p024b.p025k.C0993l;

/* renamed from: b.e.b.k.n.b */
/* loaded from: classes.dex */
public class C0996b {

    /* renamed from: a */
    private final ArrayList<C0982e> f5312a = new ArrayList<>();

    /* renamed from: b */
    private C0997a f5313b = new C0997a();

    /* renamed from: c */
    private C0985f f5314c;

    /* renamed from: b.e.b.k.n.b$a */
    /* loaded from: classes.dex */
    public static class C0997a {

        /* renamed from: a */
        public static int f5315a = 0;

        /* renamed from: b */
        public static int f5316b = 1;

        /* renamed from: c */
        public static int f5317c = 2;

        /* renamed from: d */
        public C0982e.EnumC0984b f5318d;

        /* renamed from: e */
        public C0982e.EnumC0984b f5319e;

        /* renamed from: f */
        public int f5320f;

        /* renamed from: g */
        public int f5321g;

        /* renamed from: h */
        public int f5322h;

        /* renamed from: i */
        public int f5323i;

        /* renamed from: j */
        public int f5324j;

        /* renamed from: k */
        public boolean f5325k;

        /* renamed from: l */
        public boolean f5326l;

        /* renamed from: m */
        public int f5327m;
    }

    /* renamed from: b.e.b.k.n.b$b */
    /* loaded from: classes.dex */
    public interface AbstractC0998b {
        /* renamed from: a */
        void mo23141a();

        /* renamed from: b */
        void mo23140b(C0982e c0982e, C0997a c0997a);
    }

    public C0996b(C0985f c0985f) {
        this.f5314c = c0985f;
    }

    /* renamed from: a */
    private boolean m23146a(AbstractC0998b abstractC0998b, C0982e c0982e, int i) {
        this.f5313b.f5318d = c0982e.m23378B();
        this.f5313b.f5319e = c0982e.m23346R();
        this.f5313b.f5320f = c0982e.m23340U();
        this.f5313b.f5321g = c0982e.m23289y();
        C0997a c0997a = this.f5313b;
        c0997a.f5326l = false;
        c0997a.f5327m = i;
        C0982e.EnumC0984b enumC0984b = c0997a.f5318d;
        C0982e.EnumC0984b enumC0984b2 = C0982e.EnumC0984b.MATCH_CONSTRAINT;
        boolean z = enumC0984b == enumC0984b2;
        boolean z2 = c0997a.f5319e == enumC0984b2;
        boolean z3 = z && c0982e.f5161Z > 0.0f;
        boolean z4 = z2 && c0982e.f5161Z > 0.0f;
        if (z3 && c0982e.f5197s[0] == 4) {
            c0997a.f5318d = C0982e.EnumC0984b.FIXED;
        }
        if (z4 && c0982e.f5197s[1] == 4) {
            c0997a.f5319e = C0982e.EnumC0984b.FIXED;
        }
        abstractC0998b.mo23140b(c0982e, c0997a);
        c0982e.m23331Y0(this.f5313b.f5322h);
        c0982e.m23286z0(this.f5313b.f5323i);
        c0982e.m23288y0(this.f5313b.f5325k);
        c0982e.m23307o0(this.f5313b.f5324j);
        C0997a c0997a2 = this.f5313b;
        c0997a2.f5327m = C0997a.f5315a;
        return c0997a2.f5326l;
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x008d, code lost:
        if (r8 != r9) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0094, code lost:
        if (r5.f5161Z <= 0.0f) goto L60;
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m23145b(C0985f c0985f) {
        C1009l c1009l;
        C1012n c1012n;
        int size = c0985f.f5311N0.size();
        boolean m23279G1 = c0985f.m23279G1(64);
        AbstractC0998b m23258v1 = c0985f.m23258v1();
        for (int i = 0; i < size; i++) {
            C0982e c0982e = c0985f.f5311N0.get(i);
            if (!(c0982e instanceof C0988h) && !(c0982e instanceof C0976a) && !c0982e.m23318f0() && (!m23279G1 || (c1009l = c0982e.f5171f) == null || (c1012n = c0982e.f5173g) == null || !c1009l.f5385e.f5348j || !c1012n.f5385e.f5348j)) {
                C0982e.EnumC0984b m23295v = c0982e.m23295v(0);
                boolean z = true;
                C0982e.EnumC0984b m23295v2 = c0982e.m23295v(1);
                C0982e.EnumC0984b enumC0984b = C0982e.EnumC0984b.MATCH_CONSTRAINT;
                boolean z2 = m23295v == enumC0984b && c0982e.f5193q != 1 && m23295v2 == enumC0984b && c0982e.f5195r != 1;
                if (!z2 && c0985f.m23279G1(1) && !(c0982e instanceof C0993l)) {
                    if (m23295v == enumC0984b && c0982e.f5193q == 0 && m23295v2 != enumC0984b && !c0982e.m23324c0()) {
                        z2 = true;
                    }
                    if (m23295v2 == enumC0984b && c0982e.f5195r == 0 && m23295v != enumC0984b && !c0982e.m23324c0()) {
                        z2 = true;
                    }
                    if (m23295v != enumC0984b) {
                    }
                }
                z = z2;
                if (z) {
                    continue;
                } else {
                    m23146a(m23258v1, c0982e, C0997a.f5315a);
                    if (c0985f.f5219S0 != null) {
                        throw null;
                    }
                }
            }
        }
        m23258v1.mo23141a();
    }

    /* renamed from: c */
    private void m23144c(C0985f c0985f, String str, int i, int i2) {
        int m23362J = c0985f.m23362J();
        int m23364I = c0985f.m23364I();
        c0985f.m23351O0(0);
        c0985f.m23353N0(0);
        c0985f.m23331Y0(i);
        c0985f.m23286z0(i2);
        c0985f.m23351O0(m23362J);
        c0985f.m23353N0(m23364I);
        this.f5314c.mo23151f1();
    }

    /* renamed from: d */
    public long m23143d(C0985f c0985f, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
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
        AbstractC0998b m23258v1 = c0985f.m23258v1();
        int size = c0985f.f5311N0.size();
        int m23340U = c0985f.m23340U();
        int m23289y = c0985f.m23289y();
        boolean m23176b = C0992k.m23176b(i, 128);
        boolean z7 = m23176b || C0992k.m23176b(i, 64);
        if (z7) {
            for (int i15 = 0; i15 < size; i15++) {
                C0982e c0982e = c0985f.f5311N0.get(i15);
                C0982e.EnumC0984b m23378B = c0982e.m23378B();
                C0982e.EnumC0984b enumC0984b = C0982e.EnumC0984b.MATCH_CONSTRAINT;
                boolean z8 = (m23378B == enumC0984b) && (c0982e.m23346R() == enumC0984b) && c0982e.m23293w() > 0.0f;
                if ((c0982e.m23324c0() && z8) || ((c0982e.m23320e0() && z8) || (c0982e instanceof C0993l) || c0982e.m23324c0() || c0982e.m23320e0())) {
                    z7 = false;
                    break;
                }
            }
        }
        if (!z7 || C0964d.f5021g == null) {
            boolean z9 = z7 & ((i4 == 1073741824 && i6 == 1073741824) || m23176b);
            if (z9) {
                int min = Math.min(c0985f.m23366H(), i5);
                int min2 = Math.min(c0985f.m23368G(), i7);
                if (i4 == 1073741824 && c0985f.m23340U() != min) {
                    c0985f.m23331Y0(min);
                    c0985f.m23254z1();
                }
                if (i6 == 1073741824 && c0985f.m23289y() != min2) {
                    c0985f.m23286z0(min2);
                    c0985f.m23254z1();
                }
                if (i4 == 1073741824 && i6 == 1073741824) {
                    z = c0985f.m23261s1(m23176b);
                    i10 = 2;
                } else {
                    boolean m23260t1 = c0985f.m23260t1(m23176b);
                    if (i4 == 1073741824) {
                        m23260t1 &= c0985f.m23259u1(m23176b, 0);
                        i10 = 1;
                    } else {
                        i10 = 0;
                    }
                    if (i6 == 1073741824) {
                        z = c0985f.m23259u1(m23176b, 1) & m23260t1;
                        i10++;
                    } else {
                        z = m23260t1;
                    }
                }
                if (z) {
                    c0985f.mo23272c1(i4 == 1073741824, i6 == 1073741824);
                }
            } else {
                z = false;
                i10 = 0;
            }
            if (z && i10 == 2) {
                return 0L;
            }
            int m23257w1 = c0985f.m23257w1();
            if (size > 0) {
                m23145b(c0985f);
            }
            m23142e(c0985f);
            int size2 = this.f5312a.size();
            if (size > 0) {
                m23144c(c0985f, "First pass", m23340U, m23289y);
            }
            if (size2 > 0) {
                C0982e.EnumC0984b m23378B2 = c0985f.m23378B();
                C0982e.EnumC0984b enumC0984b2 = C0982e.EnumC0984b.WRAP_CONTENT;
                boolean z10 = m23378B2 == enumC0984b2;
                boolean z11 = c0985f.m23346R() == enumC0984b2;
                int max = Math.max(c0985f.m23340U(), this.f5314c.m23362J());
                int max2 = Math.max(c0985f.m23289y(), this.f5314c.m23364I());
                int i16 = 0;
                boolean z12 = false;
                while (i16 < size2) {
                    C0982e c0982e2 = this.f5312a.get(i16);
                    if (!(c0982e2 instanceof C0993l)) {
                        i13 = m23257w1;
                        i14 = m23340U;
                    } else {
                        int m23340U2 = c0982e2.m23340U();
                        i13 = m23257w1;
                        int m23289y2 = c0982e2.m23289y();
                        i14 = m23340U;
                        boolean m23146a = m23146a(m23258v1, c0982e2, C0997a.f5316b) | z12;
                        if (c0985f.f5219S0 != null) {
                            throw null;
                        }
                        int m23340U3 = c0982e2.m23340U();
                        int m23289y3 = c0982e2.m23289y();
                        if (m23340U3 != m23340U2) {
                            c0982e2.m23331Y0(m23340U3);
                            if (z10 && c0982e2.m23354N() > max) {
                                max = Math.max(max, c0982e2.m23354N() + c0982e2.mo23183p(C0979d.EnumC0981b.RIGHT).m23396f());
                            }
                            z6 = true;
                        } else {
                            z6 = m23146a;
                        }
                        if (m23289y3 != m23289y2) {
                            c0982e2.m23286z0(m23289y3);
                            if (z11 && c0982e2.m23301s() > max2) {
                                max2 = Math.max(max2, c0982e2.m23301s() + c0982e2.mo23183p(C0979d.EnumC0981b.BOTTOM).m23396f());
                            }
                            z6 = true;
                        }
                        z12 = z6 | ((C0993l) c0982e2).m23162r1();
                    }
                    i16++;
                    m23257w1 = i13;
                    m23340U = i14;
                }
                int i17 = m23257w1;
                int i18 = m23340U;
                int i19 = 0;
                int i20 = 2;
                while (i19 < i20) {
                    int i21 = 0;
                    while (i21 < size2) {
                        C0982e c0982e3 = this.f5312a.get(i21);
                        if ((!(c0982e3 instanceof AbstractC0990i) || (c0982e3 instanceof C0993l)) && !(c0982e3 instanceof C0988h) && c0982e3.m23342T() != 8 && ((!z9 || !c0982e3.f5171f.f5385e.f5348j || !c0982e3.f5173g.f5385e.f5348j) && !(c0982e3 instanceof C0993l))) {
                            int m23340U4 = c0982e3.m23340U();
                            int m23289y4 = c0982e3.m23289y();
                            z4 = z9;
                            int m23305q = c0982e3.m23305q();
                            int i22 = C0997a.f5316b;
                            i12 = size2;
                            if (i19 == 1) {
                                i22 = C0997a.f5317c;
                            }
                            boolean m23146a2 = m23146a(m23258v1, c0982e3, i22) | z12;
                            if (c0985f.f5219S0 != null) {
                                throw null;
                            }
                            int m23340U5 = c0982e3.m23340U();
                            int m23289y5 = c0982e3.m23289y();
                            if (m23340U5 != m23340U4) {
                                c0982e3.m23331Y0(m23340U5);
                                if (z10 && c0982e3.m23354N() > max) {
                                    max = Math.max(max, c0982e3.m23354N() + c0982e3.mo23183p(C0979d.EnumC0981b.RIGHT).m23396f());
                                }
                                z5 = true;
                            } else {
                                z5 = m23146a2;
                            }
                            if (m23289y5 != m23289y4) {
                                c0982e3.m23286z0(m23289y5);
                                if (z11 && c0982e3.m23301s() > max2) {
                                    max2 = Math.max(max2, c0982e3.m23301s() + c0982e3.mo23183p(C0979d.EnumC0981b.BOTTOM).m23396f());
                                }
                                z5 = true;
                            }
                            z12 = (!c0982e3.m23334X() || m23305q == c0982e3.m23305q()) ? z5 : true;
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
                    m23144c(c0985f, "intermediate pass", i18, m23289y);
                    i19++;
                    size2 = i23;
                    z9 = z13;
                    i20 = 2;
                    z12 = false;
                }
                if (z12) {
                    m23144c(c0985f, "2nd pass", i18, m23289y);
                    if (c0985f.m23340U() < max) {
                        c0985f.m23331Y0(max);
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (c0985f.m23289y() < max2) {
                        c0985f.m23286z0(max2);
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    if (z3) {
                        m23144c(c0985f, "3rd pass", i18, m23289y);
                    }
                }
                i11 = i17;
            } else {
                i11 = m23257w1;
            }
            c0985f.m23276J1(i11);
            return 0L;
        }
        throw null;
    }

    /* renamed from: e */
    public void m23142e(C0985f c0985f) {
        this.f5312a.clear();
        int size = c0985f.f5311N0.size();
        for (int i = 0; i < size; i++) {
            C0982e c0982e = c0985f.f5311N0.get(i);
            C0982e.EnumC0984b m23378B = c0982e.m23378B();
            C0982e.EnumC0984b enumC0984b = C0982e.EnumC0984b.MATCH_CONSTRAINT;
            if (m23378B == enumC0984b || c0982e.m23346R() == enumC0984b) {
                this.f5312a.add(c0982e);
            }
        }
        c0985f.m23254z1();
    }
}
