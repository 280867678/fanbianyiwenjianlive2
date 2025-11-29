package p006b.p021e.p024b.p025k.p026n;

import java.util.ArrayList;
import p006b.p021e.p024b.C0938d;
import p006b.p021e.p024b.p025k.AbstractC0964i;
import p006b.p021e.p024b.p025k.C0950a;
import p006b.p021e.p024b.p025k.C0953d;
import p006b.p021e.p024b.p025k.C0956e;
import p006b.p021e.p024b.p025k.C0959f;
import p006b.p021e.p024b.p025k.C0962h;
import p006b.p021e.p024b.p025k.C0966k;
import p006b.p021e.p024b.p025k.C0967l;

/* renamed from: b.e.b.k.n.b */
/* loaded from: classes.dex */
public class C0970b {

    /* renamed from: a */
    private final ArrayList<C0956e> f5321a = new ArrayList<>();

    /* renamed from: b */
    private C0971a f5322b = new C0971a();

    /* renamed from: c */
    private C0959f f5323c;

    /* renamed from: b.e.b.k.n.b$a */
    /* loaded from: classes.dex */
    public static class C0971a {

        /* renamed from: a */
        public static int f5324a = 0;

        /* renamed from: b */
        public static int f5325b = 1;

        /* renamed from: c */
        public static int f5326c = 2;

        /* renamed from: d */
        public C0956e.EnumC0958b f5327d;

        /* renamed from: e */
        public C0956e.EnumC0958b f5328e;

        /* renamed from: f */
        public int f5329f;

        /* renamed from: g */
        public int f5330g;

        /* renamed from: h */
        public int f5331h;

        /* renamed from: i */
        public int f5332i;

        /* renamed from: j */
        public int f5333j;

        /* renamed from: k */
        public boolean f5334k;

        /* renamed from: l */
        public boolean f5335l;

        /* renamed from: m */
        public int f5336m;
    }

    /* renamed from: b.e.b.k.n.b$b */
    /* loaded from: classes.dex */
    public interface AbstractC0972b {
        /* renamed from: a */
        void mo2413a();

        /* renamed from: b */
        void mo2414b(C0956e c0956e, C0971a c0971a);
    }

    public C0970b(C0959f c0959f) {
        this.f5323c = c0959f;
    }

    /* renamed from: a */
    private boolean m5655a(AbstractC0972b abstractC0972b, C0956e c0956e, int i) {
        this.f5322b.f5327d = c0956e.mo5577B();
        this.f5322b.f5328e = c0956e.mo5609R();
        this.f5322b.f5329f = c0956e.mo5615U();
        this.f5322b.f5330g = c0956e.mo5668y();
        C0971a c0971a = this.f5322b;
        c0971a.f5335l = false;
        c0971a.f5336m = i;
        C0956e.EnumC0958b enumC0958b = c0971a.f5327d;
        C0956e.EnumC0958b enumC0958b2 = C0956e.EnumC0958b.MATCH_CONSTRAINT;
        boolean z = enumC0958b == enumC0958b2;
        boolean z2 = c0971a.f5328e == enumC0958b2;
        boolean z3 = z && c0956e.f5170Z > 0.0f;
        boolean z4 = z2 && c0956e.f5170Z > 0.0f;
        if (z3 && c0956e.f5206s[0] == 4) {
            c0971a.f5327d = C0956e.EnumC0958b.FIXED;
        }
        if (z4 && c0956e.f5206s[1] == 4) {
            c0971a.f5328e = C0956e.EnumC0958b.FIXED;
        }
        abstractC0972b.mo2414b(c0956e, c0971a);
        c0956e.mo5624Y0(this.f5322b.f5331h);
        c0956e.mo5671z0(this.f5322b.f5332i);
        c0956e.mo5669y0(this.f5322b.f5334k);
        c0956e.mo5649o0(this.f5322b.f5333j);
        C0971a c0971a2 = this.f5322b;
        c0971a2.f5336m = C0971a.f5324a;
        return c0971a2.f5335l;
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x008d, code lost:
        if (r8 != r9) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0094, code lost:
        if (r5.f5170Z <= 0.0f) goto L60;
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m5656b(C0959f c0959f) {
        C0983l c0983l;
        C0986n c0986n;
        int size = c0959f.f5320N0.size();
        boolean mo5677G1 = c0959f.mo5677G1(64);
        AbstractC0972b mo5693v1 = c0959f.mo5693v1();
        for (int i = 0; i < size; i++) {
            C0956e c0956e = c0959f.f5320N0.get(i);
            if (!(c0956e instanceof C0962h) && !(c0956e instanceof C0950a) && !c0956e.mo5637f0() && (!mo5677G1 || (c0983l = c0956e.f5180f) == null || (c0986n = c0956e.f5182g) == null || !c0983l.f5394e.f5357j || !c0986n.f5394e.f5357j)) {
                C0956e.EnumC0958b mo5662v = c0956e.mo5662v(0);
                boolean z = true;
                C0956e.EnumC0958b mo5662v2 = c0956e.mo5662v(1);
                C0956e.EnumC0958b enumC0958b = C0956e.EnumC0958b.MATCH_CONSTRAINT;
                boolean z2 = mo5662v == enumC0958b && c0956e.f5202q != 1 && mo5662v2 == enumC0958b && c0956e.f5204r != 1;
                if (!z2 && c0959f.mo5677G1(1) && !(c0956e instanceof C0967l)) {
                    if (mo5662v == enumC0958b && c0956e.f5202q == 0 && mo5662v2 != enumC0958b && !c0956e.mo5630c0()) {
                        z2 = true;
                    }
                    if (mo5662v2 == enumC0958b && c0956e.f5204r == 0 && mo5662v != enumC0958b && !c0956e.mo5630c0()) {
                        z2 = true;
                    }
                    if (mo5662v != enumC0958b) {
                    }
                }
                z = z2;
                if (z) {
                    continue;
                } else {
                    m5655a(mo5693v1, c0956e, C0971a.f5324a);
                    if (c0959f.f5228S0 != null) {
                        throw null;
                    }
                }
            }
        }
        mo5693v1.mo2413a();
    }

    /* renamed from: c */
    private void m5657c(C0959f c0959f, String str, int i, int i2) {
        int mo5593J = c0959f.mo5593J();
        int mo5591I = c0959f.mo5591I();
        c0959f.mo5604O0(0);
        c0959f.mo5602N0(0);
        c0959f.mo5624Y0(i);
        c0959f.mo5671z0(i2);
        c0959f.mo5604O0(mo5593J);
        c0959f.mo5602N0(mo5591I);
        this.f5323c.mo5683f1();
    }

    /* renamed from: d */
    public long mo5765d(C0959f c0959f, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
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
        AbstractC0972b mo5693v1 = c0959f.mo5693v1();
        int size = c0959f.f5320N0.size();
        int mo5615U = c0959f.mo5615U();
        int mo5668y = c0959f.mo5668y();
        boolean m5625b = C0966k.m5625b(i, 128);
        boolean z7 = m5625b || C0966k.m5625b(i, 64);
        if (z7) {
            for (int i15 = 0; i15 < size; i15++) {
                C0956e c0956e = c0959f.f5320N0.get(i15);
                C0956e.EnumC0958b mo5577B = c0956e.mo5577B();
                C0956e.EnumC0958b enumC0958b = C0956e.EnumC0958b.MATCH_CONSTRAINT;
                boolean z8 = (mo5577B == enumC0958b) && (c0956e.mo5609R() == enumC0958b) && c0956e.mo5664w() > 0.0f;
                if ((c0956e.mo5630c0() && z8) || ((c0956e.mo5635e0() && z8) || (c0956e instanceof C0967l) || c0956e.mo5630c0() || c0956e.mo5635e0())) {
                    z7 = false;
                    break;
                }
            }
        }
        if (!z7 || C0938d.f5030g == null) {
            boolean z9 = z7 & ((i4 == 1073741824 && i6 == 1073741824) || m5625b);
            if (z9) {
                int min = Math.min(c0959f.mo5589H(), i5);
                int min2 = Math.min(c0959f.mo5587G(), i7);
                if (i4 == 1073741824 && c0959f.mo5615U() != min) {
                    c0959f.mo5624Y0(min);
                    c0959f.mo5697z1();
                }
                if (i6 == 1073741824 && c0959f.mo5668y() != min2) {
                    c0959f.mo5671z0(min2);
                    c0959f.mo5697z1();
                }
                if (i4 == 1073741824 && i6 == 1073741824) {
                    z = c0959f.mo5690s1(m5625b);
                    i10 = 2;
                } else {
                    boolean mo5691t1 = c0959f.mo5691t1(m5625b);
                    if (i4 == 1073741824) {
                        mo5691t1 &= c0959f.mo5692u1(m5625b, 0);
                        i10 = 1;
                    } else {
                        i10 = 0;
                    }
                    if (i6 == 1073741824) {
                        z = c0959f.mo5692u1(m5625b, 1) & mo5691t1;
                        i10++;
                    } else {
                        z = mo5691t1;
                    }
                }
                if (z) {
                    c0959f.mo5631c1(i4 == 1073741824, i6 == 1073741824);
                }
            } else {
                z = false;
                i10 = 0;
            }
            if (z && i10 == 2) {
                return 0L;
            }
            int mo5694w1 = c0959f.mo5694w1();
            if (size > 0) {
                m5656b(c0959f);
            }
            mo5766e(c0959f);
            int size2 = this.f5321a.size();
            if (size > 0) {
                m5657c(c0959f, "First pass", mo5615U, mo5668y);
            }
            if (size2 > 0) {
                C0956e.EnumC0958b mo5577B2 = c0959f.mo5577B();
                C0956e.EnumC0958b enumC0958b2 = C0956e.EnumC0958b.WRAP_CONTENT;
                boolean z10 = mo5577B2 == enumC0958b2;
                boolean z11 = c0959f.mo5609R() == enumC0958b2;
                int max = Math.max(c0959f.mo5615U(), this.f5323c.mo5593J());
                int max2 = Math.max(c0959f.mo5668y(), this.f5323c.mo5591I());
                int i16 = 0;
                boolean z12 = false;
                while (i16 < size2) {
                    C0956e c0956e2 = this.f5321a.get(i16);
                    if (!(c0956e2 instanceof C0967l)) {
                        i13 = mo5694w1;
                        i14 = mo5615U;
                    } else {
                        int mo5615U2 = c0956e2.mo5615U();
                        i13 = mo5694w1;
                        int mo5668y2 = c0956e2.mo5668y();
                        i14 = mo5615U;
                        boolean m5655a = m5655a(mo5693v1, c0956e2, C0971a.f5325b) | z12;
                        if (c0959f.f5228S0 != null) {
                            throw null;
                        }
                        int mo5615U3 = c0956e2.mo5615U();
                        int mo5668y3 = c0956e2.mo5668y();
                        if (mo5615U3 != mo5615U2) {
                            c0956e2.mo5624Y0(mo5615U3);
                            if (z10 && c0956e2.mo5601N() > max) {
                                max = Math.max(max, c0956e2.mo5601N() + c0956e2.mo5650p(C0953d.EnumC0955b.RIGHT).mo5558f());
                            }
                            z6 = true;
                        } else {
                            z6 = m5655a;
                        }
                        if (mo5668y3 != mo5668y2) {
                            c0956e2.mo5671z0(mo5668y3);
                            if (z11 && c0956e2.mo5656s() > max2) {
                                max2 = Math.max(max2, c0956e2.mo5656s() + c0956e2.mo5650p(C0953d.EnumC0955b.BOTTOM).mo5558f());
                            }
                            z6 = true;
                        }
                        z12 = z6 | ((C0967l) c0956e2).mo5752r1();
                    }
                    i16++;
                    mo5694w1 = i13;
                    mo5615U = i14;
                }
                int i17 = mo5694w1;
                int i18 = mo5615U;
                int i19 = 0;
                int i20 = 2;
                while (i19 < i20) {
                    int i21 = 0;
                    while (i21 < size2) {
                        C0956e c0956e3 = this.f5321a.get(i21);
                        if ((!(c0956e3 instanceof AbstractC0964i) || (c0956e3 instanceof C0967l)) && !(c0956e3 instanceof C0962h) && c0956e3.mo5613T() != 8 && ((!z9 || !c0956e3.f5180f.f5394e.f5357j || !c0956e3.f5182g.f5394e.f5357j) && !(c0956e3 instanceof C0967l))) {
                            int mo5615U4 = c0956e3.mo5615U();
                            int mo5668y4 = c0956e3.mo5668y();
                            z4 = z9;
                            int mo5652q = c0956e3.mo5652q();
                            int i22 = C0971a.f5325b;
                            i12 = size2;
                            if (i19 == 1) {
                                i22 = C0971a.f5326c;
                            }
                            boolean m5655a2 = m5655a(mo5693v1, c0956e3, i22) | z12;
                            if (c0959f.f5228S0 != null) {
                                throw null;
                            }
                            int mo5615U5 = c0956e3.mo5615U();
                            int mo5668y5 = c0956e3.mo5668y();
                            if (mo5615U5 != mo5615U4) {
                                c0956e3.mo5624Y0(mo5615U5);
                                if (z10 && c0956e3.mo5601N() > max) {
                                    max = Math.max(max, c0956e3.mo5601N() + c0956e3.mo5650p(C0953d.EnumC0955b.RIGHT).mo5558f());
                                }
                                z5 = true;
                            } else {
                                z5 = m5655a2;
                            }
                            if (mo5668y5 != mo5668y4) {
                                c0956e3.mo5671z0(mo5668y5);
                                if (z11 && c0956e3.mo5656s() > max2) {
                                    max2 = Math.max(max2, c0956e3.mo5656s() + c0956e3.mo5650p(C0953d.EnumC0955b.BOTTOM).mo5558f());
                                }
                                z5 = true;
                            }
                            z12 = (!c0956e3.mo5621X() || mo5652q == c0956e3.mo5652q()) ? z5 : true;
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
                    m5657c(c0959f, "intermediate pass", i18, mo5668y);
                    i19++;
                    size2 = i23;
                    z9 = z13;
                    i20 = 2;
                    z12 = false;
                }
                if (z12) {
                    m5657c(c0959f, "2nd pass", i18, mo5668y);
                    if (c0959f.mo5615U() < max) {
                        c0959f.mo5624Y0(max);
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (c0959f.mo5668y() < max2) {
                        c0959f.mo5671z0(max2);
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    if (z3) {
                        m5657c(c0959f, "3rd pass", i18, mo5668y);
                    }
                }
                i11 = i17;
            } else {
                i11 = mo5694w1;
            }
            c0959f.mo5679J1(i11);
            return 0L;
        }
        throw null;
    }

    /* renamed from: e */
    public void mo5766e(C0959f c0959f) {
        this.f5321a.clear();
        int size = c0959f.f5320N0.size();
        for (int i = 0; i < size; i++) {
            C0956e c0956e = c0959f.f5320N0.get(i);
            C0956e.EnumC0958b mo5577B = c0956e.mo5577B();
            C0956e.EnumC0958b enumC0958b = C0956e.EnumC0958b.MATCH_CONSTRAINT;
            if (mo5577B == enumC0958b || c0956e.mo5609R() == enumC0958b) {
                this.f5321a.add(c0956e);
            }
        }
        c0959f.mo5697z1();
    }
}
