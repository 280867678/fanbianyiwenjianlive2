package p006b.p021e.p024b.p025k.p026n;

import java.util.ArrayList;
import java.util.Iterator;
import p006b.p021e.p024b.p025k.C0950a;
import p006b.p021e.p024b.p025k.C0953d;
import p006b.p021e.p024b.p025k.C0956e;
import p006b.p021e.p024b.p025k.C0959f;
import p006b.p021e.p024b.p025k.C0962h;
import p006b.p021e.p024b.p025k.p026n.C0970b;

/* renamed from: b.e.b.k.n.h */
/* loaded from: classes.dex */
public class C0979h {

    /* renamed from: a */
    private static C0970b.C0971a f5361a = new C0970b.C0971a();

    /* renamed from: a */
    private static boolean m5691a(C0956e c0956e) {
        C0956e.EnumC0958b mo5577B = c0956e.mo5577B();
        C0956e.EnumC0958b mo5609R = c0956e.mo5609R();
        C0959f c0959f = c0956e.mo5597L() != null ? (C0959f) c0956e.mo5597L() : null;
        if (c0959f != null) {
            c0959f.mo5577B();
            C0956e.EnumC0958b enumC0958b = C0956e.EnumC0958b.FIXED;
        }
        if (c0959f != null) {
            c0959f.mo5609R();
            C0956e.EnumC0958b enumC0958b2 = C0956e.EnumC0958b.FIXED;
        }
        C0956e.EnumC0958b enumC0958b3 = C0956e.EnumC0958b.FIXED;
        boolean z = mo5577B == enumC0958b3 || mo5577B == C0956e.EnumC0958b.WRAP_CONTENT || (mo5577B == C0956e.EnumC0958b.MATCH_CONSTRAINT && c0956e.f5202q == 0 && c0956e.f5170Z == 0.0f && c0956e.mo5623Y(0)) || c0956e.mo5540h0();
        boolean z2 = mo5609R == enumC0958b3 || mo5609R == C0956e.EnumC0958b.WRAP_CONTENT || (mo5609R == C0956e.EnumC0958b.MATCH_CONSTRAINT && c0956e.f5204r == 0 && c0956e.f5170Z == 0.0f && c0956e.mo5623Y(1)) || c0956e.mo5542i0();
        if (c0956e.f5170Z <= 0.0f || (!z && !z2)) {
            return z && z2;
        }
        return true;
    }

    /* renamed from: b */
    private static void m5692b(C0956e c0956e, C0970b.AbstractC0972b abstractC0972b, boolean z) {
        C0953d c0953d;
        C0953d c0953d2;
        C0953d c0953d3;
        C0953d c0953d4;
        C0953d c0953d5;
        if (!(c0956e instanceof C0959f) && c0956e.mo5638g0() && m5691a(c0956e)) {
            C0959f.m5506F1(c0956e, abstractC0972b, new C0970b.C0971a(), C0970b.C0971a.f5324a);
        }
        C0953d mo5650p = c0956e.mo5650p(C0953d.EnumC0955b.LEFT);
        C0953d mo5650p2 = c0956e.mo5650p(C0953d.EnumC0955b.RIGHT);
        int mo5557e = mo5650p.mo5557e();
        int mo5557e2 = mo5650p2.mo5557e();
        if (mo5650p.mo5556d() != null && mo5650p.mo5566n()) {
            Iterator<C0953d> it = mo5650p.mo5556d().iterator();
            while (it.hasNext()) {
                C0953d next = it.next();
                C0956e c0956e2 = next.f5124d;
                boolean m5691a = m5691a(c0956e2);
                if (c0956e2.mo5638g0() && m5691a) {
                    C0959f.m5506F1(c0956e2, abstractC0972b, new C0970b.C0971a(), C0970b.C0971a.f5324a);
                }
                C0956e.EnumC0958b mo5577B = c0956e2.mo5577B();
                C0956e.EnumC0958b enumC0958b = C0956e.EnumC0958b.MATCH_CONSTRAINT;
                if (mo5577B != enumC0958b || m5691a) {
                    if (!c0956e2.mo5638g0()) {
                        C0953d c0953d6 = c0956e2.f5152K;
                        if (next == c0953d6 && c0956e2.f5156M.f5126f == null) {
                            int mo5558f = c0953d6.mo5558f() + mo5557e;
                            c0956e2.mo5659t0(mo5558f, c0956e2.mo5615U() + mo5558f);
                        } else {
                            C0953d c0953d7 = c0956e2.f5156M;
                            if (next == c0953d7 && c0953d6.f5126f == null) {
                                int mo5558f2 = mo5557e - c0953d7.mo5558f();
                                c0956e2.mo5659t0(mo5558f2 - c0956e2.mo5615U(), mo5558f2);
                            } else if (next == c0953d6 && (c0953d3 = c0953d7.f5126f) != null && c0953d3.mo5566n() && !c0956e2.mo5630c0()) {
                                m5694d(abstractC0972b, c0956e2, z);
                            }
                        }
                        m5692b(c0956e2, abstractC0972b, z);
                    }
                } else if (c0956e2.mo5577B() == enumC0958b && c0956e2.f5210u >= 0 && c0956e2.f5208t >= 0 && (c0956e2.mo5613T() == 8 || (c0956e2.f5202q == 0 && c0956e2.mo5664w() == 0.0f))) {
                    if (!c0956e2.mo5630c0() && !c0956e2.mo5637f0()) {
                        if (((next == c0956e2.f5152K && (c0953d5 = c0956e2.f5156M.f5126f) != null && c0953d5.mo5566n()) || (next == c0956e2.f5156M && (c0953d4 = c0956e2.f5152K.f5126f) != null && c0953d4.mo5566n())) && !c0956e2.mo5630c0()) {
                            m5695e(c0956e, abstractC0972b, c0956e2, z);
                        }
                    }
                }
            }
        }
        if (!(c0956e instanceof C0962h) && mo5650p2.mo5556d() != null && mo5650p2.mo5566n()) {
            Iterator<C0953d> it2 = mo5650p2.mo5556d().iterator();
            while (it2.hasNext()) {
                C0953d next2 = it2.next();
                C0956e c0956e3 = next2.f5124d;
                boolean m5691a2 = m5691a(c0956e3);
                if (c0956e3.mo5638g0() && m5691a2) {
                    C0959f.m5506F1(c0956e3, abstractC0972b, new C0970b.C0971a(), C0970b.C0971a.f5324a);
                }
                boolean z2 = (next2 == c0956e3.f5152K && (c0953d2 = c0956e3.f5156M.f5126f) != null && c0953d2.mo5566n()) || (next2 == c0956e3.f5156M && (c0953d = c0956e3.f5152K.f5126f) != null && c0953d.mo5566n());
                C0956e.EnumC0958b mo5577B2 = c0956e3.mo5577B();
                C0956e.EnumC0958b enumC0958b2 = C0956e.EnumC0958b.MATCH_CONSTRAINT;
                if (mo5577B2 != enumC0958b2 || m5691a2) {
                    if (!c0956e3.mo5638g0()) {
                        C0953d c0953d8 = c0956e3.f5152K;
                        if (next2 == c0953d8 && c0956e3.f5156M.f5126f == null) {
                            int mo5558f3 = c0953d8.mo5558f() + mo5557e2;
                            c0956e3.mo5659t0(mo5558f3, c0956e3.mo5615U() + mo5558f3);
                        } else {
                            C0953d c0953d9 = c0956e3.f5156M;
                            if (next2 == c0953d9 && c0953d8.f5126f == null) {
                                int mo5558f4 = mo5557e2 - c0953d9.mo5558f();
                                c0956e3.mo5659t0(mo5558f4 - c0956e3.mo5615U(), mo5558f4);
                            } else if (z2 && !c0956e3.mo5630c0()) {
                                m5694d(abstractC0972b, c0956e3, z);
                            }
                        }
                        m5692b(c0956e3, abstractC0972b, z);
                    }
                } else if (c0956e3.mo5577B() == enumC0958b2 && c0956e3.f5210u >= 0 && c0956e3.f5208t >= 0 && (c0956e3.mo5613T() == 8 || (c0956e3.f5202q == 0 && c0956e3.mo5664w() == 0.0f))) {
                    if (!c0956e3.mo5630c0() && !c0956e3.mo5637f0() && z2 && !c0956e3.mo5630c0()) {
                        m5695e(c0956e, abstractC0972b, c0956e3, z);
                    }
                }
            }
        }
    }

    /* renamed from: c */
    private static void m5693c(C0950a c0950a, C0970b.AbstractC0972b abstractC0972b, int i, boolean z) {
        if (c0950a.mo5538g1()) {
            if (i == 0) {
                m5692b(c0950a, abstractC0972b, z);
            } else {
                m5699i(c0950a, abstractC0972b);
            }
        }
    }

    /* renamed from: d */
    private static void m5694d(C0970b.AbstractC0972b abstractC0972b, C0956e c0956e, boolean z) {
        float mo5670z = c0956e.mo5670z();
        int mo5557e = c0956e.f5152K.f5126f.mo5557e();
        int mo5557e2 = c0956e.f5156M.f5126f.mo5557e();
        int mo5558f = c0956e.f5152K.mo5558f() + mo5557e;
        int mo5558f2 = mo5557e2 - c0956e.f5156M.mo5558f();
        if (mo5557e == mo5557e2) {
            mo5670z = 0.5f;
        } else {
            mo5557e = mo5558f;
            mo5557e2 = mo5558f2;
        }
        int mo5615U = c0956e.mo5615U();
        int i = (mo5557e2 - mo5557e) - mo5615U;
        if (mo5557e > mo5557e2) {
            i = (mo5557e - mo5557e2) - mo5615U;
        }
        int i2 = ((int) ((mo5670z * i) + 0.5f)) + mo5557e;
        int i3 = i2 + mo5615U;
        if (mo5557e > mo5557e2) {
            i3 = i2 - mo5615U;
        }
        c0956e.mo5659t0(i2, i3);
        m5692b(c0956e, abstractC0972b, z);
    }

    /* renamed from: e */
    private static void m5695e(C0956e c0956e, C0970b.AbstractC0972b abstractC0972b, C0956e c0956e2, boolean z) {
        float mo5670z = c0956e2.mo5670z();
        int mo5557e = c0956e2.f5152K.f5126f.mo5557e() + c0956e2.f5152K.mo5558f();
        int mo5557e2 = c0956e2.f5156M.f5126f.mo5557e() - c0956e2.f5156M.mo5558f();
        if (mo5557e2 >= mo5557e) {
            int mo5615U = c0956e2.mo5615U();
            if (c0956e2.mo5613T() != 8) {
                int i = c0956e2.f5202q;
                if (i == 2) {
                    if (!(c0956e instanceof C0959f)) {
                        c0956e = c0956e.mo5597L();
                    }
                    mo5615U = (int) (c0956e2.mo5670z() * 0.5f * c0956e.mo5615U());
                } else if (i == 0) {
                    mo5615U = mo5557e2 - mo5557e;
                }
                mo5615U = Math.max(c0956e2.f5208t, mo5615U);
                int i2 = c0956e2.f5210u;
                if (i2 > 0) {
                    mo5615U = Math.min(i2, mo5615U);
                }
            }
            int i3 = mo5557e + ((int) ((mo5670z * ((mo5557e2 - mo5557e) - mo5615U)) + 0.5f));
            c0956e2.mo5659t0(i3, mo5615U + i3);
            m5692b(c0956e2, abstractC0972b, z);
        }
    }

    /* renamed from: f */
    private static void m5696f(C0970b.AbstractC0972b abstractC0972b, C0956e c0956e) {
        float mo5605P = c0956e.mo5605P();
        int mo5557e = c0956e.f5154L.f5126f.mo5557e();
        int mo5557e2 = c0956e.f5158N.f5126f.mo5557e();
        int mo5558f = c0956e.f5154L.mo5558f() + mo5557e;
        int mo5558f2 = mo5557e2 - c0956e.f5158N.mo5558f();
        if (mo5557e == mo5557e2) {
            mo5605P = 0.5f;
        } else {
            mo5557e = mo5558f;
            mo5557e2 = mo5558f2;
        }
        int mo5668y = c0956e.mo5668y();
        int i = (mo5557e2 - mo5557e) - mo5668y;
        if (mo5557e > mo5557e2) {
            i = (mo5557e - mo5557e2) - mo5668y;
        }
        int i2 = (int) ((mo5605P * i) + 0.5f);
        int i3 = mo5557e + i2;
        int i4 = i3 + mo5668y;
        if (mo5557e > mo5557e2) {
            i3 = mo5557e - i2;
            i4 = i3 - mo5668y;
        }
        c0956e.mo5665w0(i3, i4);
        m5699i(c0956e, abstractC0972b);
    }

    /* renamed from: g */
    private static void m5697g(C0956e c0956e, C0970b.AbstractC0972b abstractC0972b, C0956e c0956e2) {
        float mo5605P = c0956e2.mo5605P();
        int mo5557e = c0956e2.f5154L.f5126f.mo5557e() + c0956e2.f5154L.mo5558f();
        int mo5557e2 = c0956e2.f5158N.f5126f.mo5557e() - c0956e2.f5158N.mo5558f();
        if (mo5557e2 >= mo5557e) {
            int mo5668y = c0956e2.mo5668y();
            if (c0956e2.mo5613T() != 8) {
                int i = c0956e2.f5204r;
                if (i == 2) {
                    if (!(c0956e instanceof C0959f)) {
                        c0956e = c0956e.mo5597L();
                    }
                    mo5668y = (int) (mo5605P * 0.5f * c0956e.mo5668y());
                } else if (i == 0) {
                    mo5668y = mo5557e2 - mo5557e;
                }
                mo5668y = Math.max(c0956e2.f5214w, mo5668y);
                int i2 = c0956e2.f5216x;
                if (i2 > 0) {
                    mo5668y = Math.min(i2, mo5668y);
                }
            }
            int i3 = mo5557e + ((int) ((mo5605P * ((mo5557e2 - mo5557e) - mo5668y)) + 0.5f));
            c0956e2.mo5665w0(i3, mo5668y + i3);
            m5699i(c0956e2, abstractC0972b);
        }
    }

    /* renamed from: h */
    public static void m5698h(C0959f c0959f, C0970b.AbstractC0972b abstractC0972b) {
        int mo5730i1;
        int mo5730i12;
        C0956e.EnumC0958b mo5577B = c0959f.mo5577B();
        C0956e.EnumC0958b mo5609R = c0959f.mo5609R();
        c0959f.mo5645m0();
        ArrayList<C0956e> mo5762e1 = c0959f.mo5762e1();
        int size = mo5762e1.size();
        for (int i = 0; i < size; i++) {
            mo5762e1.get(i).mo5645m0();
        }
        boolean mo5674C1 = c0959f.mo5674C1();
        if (mo5577B == C0956e.EnumC0958b.FIXED) {
            c0959f.mo5659t0(0, c0959f.mo5615U());
        } else {
            c0959f.mo5661u0(0);
        }
        boolean z = false;
        boolean z2 = false;
        for (int i2 = 0; i2 < size; i2++) {
            C0956e c0956e = mo5762e1.get(i2);
            if (c0956e instanceof C0962h) {
                C0962h c0962h = (C0962h) c0956e;
                if (c0962h.mo5727f1() == 1) {
                    if (c0962h.mo5728g1() != -1) {
                        mo5730i12 = c0962h.mo5728g1();
                    } else if (c0962h.mo5729h1() == -1 || !c0959f.mo5540h0()) {
                        if (c0959f.mo5540h0()) {
                            mo5730i12 = (int) ((c0962h.mo5730i1() * c0959f.mo5615U()) + 0.5f);
                        }
                        z = true;
                    } else {
                        mo5730i12 = c0959f.mo5615U() - c0962h.mo5729h1();
                    }
                    c0962h.mo5731j1(mo5730i12);
                    z = true;
                }
            } else if ((c0956e instanceof C0950a) && ((C0950a) c0956e).mo5545k1() == 0) {
                z2 = true;
            }
        }
        if (z) {
            for (int i3 = 0; i3 < size; i3++) {
                C0956e c0956e2 = mo5762e1.get(i3);
                if (c0956e2 instanceof C0962h) {
                    C0962h c0962h2 = (C0962h) c0956e2;
                    if (c0962h2.mo5727f1() == 1) {
                        m5692b(c0962h2, abstractC0972b, mo5674C1);
                    }
                }
            }
        }
        m5692b(c0959f, abstractC0972b, mo5674C1);
        if (z2) {
            for (int i4 = 0; i4 < size; i4++) {
                C0956e c0956e3 = mo5762e1.get(i4);
                if (c0956e3 instanceof C0950a) {
                    C0950a c0950a = (C0950a) c0956e3;
                    if (c0950a.mo5545k1() == 0) {
                        m5693c(c0950a, abstractC0972b, 0, mo5674C1);
                    }
                }
            }
        }
        if (mo5609R == C0956e.EnumC0958b.FIXED) {
            c0959f.mo5665w0(0, c0959f.mo5668y());
        } else {
            c0959f.mo5663v0(0);
        }
        boolean z3 = false;
        boolean z4 = false;
        for (int i5 = 0; i5 < size; i5++) {
            C0956e c0956e4 = mo5762e1.get(i5);
            if (c0956e4 instanceof C0962h) {
                C0962h c0962h3 = (C0962h) c0956e4;
                if (c0962h3.mo5727f1() == 0) {
                    if (c0962h3.mo5728g1() != -1) {
                        mo5730i1 = c0962h3.mo5728g1();
                    } else if (c0962h3.mo5729h1() == -1 || !c0959f.mo5542i0()) {
                        if (c0959f.mo5542i0()) {
                            mo5730i1 = (int) ((c0962h3.mo5730i1() * c0959f.mo5668y()) + 0.5f);
                        }
                        z3 = true;
                    } else {
                        mo5730i1 = c0959f.mo5668y() - c0962h3.mo5729h1();
                    }
                    c0962h3.mo5731j1(mo5730i1);
                    z3 = true;
                }
            } else if ((c0956e4 instanceof C0950a) && ((C0950a) c0956e4).mo5545k1() == 1) {
                z4 = true;
            }
        }
        if (z3) {
            for (int i6 = 0; i6 < size; i6++) {
                C0956e c0956e5 = mo5762e1.get(i6);
                if (c0956e5 instanceof C0962h) {
                    C0962h c0962h4 = (C0962h) c0956e5;
                    if (c0962h4.mo5727f1() == 0) {
                        m5699i(c0962h4, abstractC0972b);
                    }
                }
            }
        }
        m5699i(c0959f, abstractC0972b);
        if (z4) {
            for (int i7 = 0; i7 < size; i7++) {
                C0956e c0956e6 = mo5762e1.get(i7);
                if (c0956e6 instanceof C0950a) {
                    C0950a c0950a2 = (C0950a) c0956e6;
                    if (c0950a2.mo5545k1() == 1) {
                        m5693c(c0950a2, abstractC0972b, 1, mo5674C1);
                    }
                }
            }
        }
        for (int i8 = 0; i8 < size; i8++) {
            C0956e c0956e7 = mo5762e1.get(i8);
            if (c0956e7.mo5638g0() && m5691a(c0956e7)) {
                C0959f.m5506F1(c0956e7, abstractC0972b, f5361a, C0970b.C0971a.f5324a);
                m5692b(c0956e7, abstractC0972b, mo5674C1);
                m5699i(c0956e7, abstractC0972b);
            }
        }
    }

    /* renamed from: i */
    private static void m5699i(C0956e c0956e, C0970b.AbstractC0972b abstractC0972b) {
        C0953d c0953d;
        C0953d c0953d2;
        C0953d c0953d3;
        C0953d c0953d4;
        C0953d c0953d5;
        if (!(c0956e instanceof C0959f) && c0956e.mo5638g0() && m5691a(c0956e)) {
            C0959f.m5506F1(c0956e, abstractC0972b, new C0970b.C0971a(), C0970b.C0971a.f5324a);
        }
        C0953d mo5650p = c0956e.mo5650p(C0953d.EnumC0955b.TOP);
        C0953d mo5650p2 = c0956e.mo5650p(C0953d.EnumC0955b.BOTTOM);
        int mo5557e = mo5650p.mo5557e();
        int mo5557e2 = mo5650p2.mo5557e();
        if (mo5650p.mo5556d() != null && mo5650p.mo5566n()) {
            Iterator<C0953d> it = mo5650p.mo5556d().iterator();
            while (it.hasNext()) {
                C0953d next = it.next();
                C0956e c0956e2 = next.f5124d;
                boolean m5691a = m5691a(c0956e2);
                if (c0956e2.mo5638g0() && m5691a) {
                    C0959f.m5506F1(c0956e2, abstractC0972b, new C0970b.C0971a(), C0970b.C0971a.f5324a);
                }
                C0956e.EnumC0958b mo5609R = c0956e2.mo5609R();
                C0956e.EnumC0958b enumC0958b = C0956e.EnumC0958b.MATCH_CONSTRAINT;
                if (mo5609R != enumC0958b || m5691a) {
                    if (!c0956e2.mo5638g0()) {
                        C0953d c0953d6 = c0956e2.f5154L;
                        if (next == c0953d6 && c0956e2.f5158N.f5126f == null) {
                            int mo5558f = c0953d6.mo5558f() + mo5557e;
                            c0956e2.mo5665w0(mo5558f, c0956e2.mo5668y() + mo5558f);
                        } else {
                            C0953d c0953d7 = c0956e2.f5158N;
                            if (next == c0953d7 && c0953d7.f5126f == null) {
                                int mo5558f2 = mo5557e - c0953d7.mo5558f();
                                c0956e2.mo5665w0(mo5558f2 - c0956e2.mo5668y(), mo5558f2);
                            } else if (next == c0953d6 && (c0953d3 = c0953d7.f5126f) != null && c0953d3.mo5566n()) {
                                m5696f(abstractC0972b, c0956e2);
                            }
                        }
                        m5699i(c0956e2, abstractC0972b);
                    }
                } else if (c0956e2.mo5609R() == enumC0958b && c0956e2.f5216x >= 0 && c0956e2.f5214w >= 0 && (c0956e2.mo5613T() == 8 || (c0956e2.f5204r == 0 && c0956e2.mo5664w() == 0.0f))) {
                    if (!c0956e2.mo5635e0() && !c0956e2.mo5637f0()) {
                        if (((next == c0956e2.f5154L && (c0953d5 = c0956e2.f5158N.f5126f) != null && c0953d5.mo5566n()) || (next == c0956e2.f5158N && (c0953d4 = c0956e2.f5154L.f5126f) != null && c0953d4.mo5566n())) && !c0956e2.mo5635e0()) {
                            m5697g(c0956e, abstractC0972b, c0956e2);
                        }
                    }
                }
            }
        }
        if (c0956e instanceof C0962h) {
            return;
        }
        if (mo5650p2.mo5556d() != null && mo5650p2.mo5566n()) {
            Iterator<C0953d> it2 = mo5650p2.mo5556d().iterator();
            while (it2.hasNext()) {
                C0953d next2 = it2.next();
                C0956e c0956e3 = next2.f5124d;
                boolean m5691a2 = m5691a(c0956e3);
                if (c0956e3.mo5638g0() && m5691a2) {
                    C0959f.m5506F1(c0956e3, abstractC0972b, new C0970b.C0971a(), C0970b.C0971a.f5324a);
                }
                boolean z = (next2 == c0956e3.f5154L && (c0953d2 = c0956e3.f5158N.f5126f) != null && c0953d2.mo5566n()) || (next2 == c0956e3.f5158N && (c0953d = c0956e3.f5154L.f5126f) != null && c0953d.mo5566n());
                C0956e.EnumC0958b mo5609R2 = c0956e3.mo5609R();
                C0956e.EnumC0958b enumC0958b2 = C0956e.EnumC0958b.MATCH_CONSTRAINT;
                if (mo5609R2 != enumC0958b2 || m5691a2) {
                    if (!c0956e3.mo5638g0()) {
                        C0953d c0953d8 = c0956e3.f5154L;
                        if (next2 == c0953d8 && c0956e3.f5158N.f5126f == null) {
                            int mo5558f3 = c0953d8.mo5558f() + mo5557e2;
                            c0956e3.mo5665w0(mo5558f3, c0956e3.mo5668y() + mo5558f3);
                        } else {
                            C0953d c0953d9 = c0956e3.f5158N;
                            if (next2 == c0953d9 && c0953d8.f5126f == null) {
                                int mo5558f4 = mo5557e2 - c0953d9.mo5558f();
                                c0956e3.mo5665w0(mo5558f4 - c0956e3.mo5668y(), mo5558f4);
                            } else if (z && !c0956e3.mo5635e0()) {
                                m5696f(abstractC0972b, c0956e3);
                            }
                        }
                        m5699i(c0956e3, abstractC0972b);
                    }
                } else if (c0956e3.mo5609R() == enumC0958b2 && c0956e3.f5216x >= 0 && c0956e3.f5214w >= 0 && (c0956e3.mo5613T() == 8 || (c0956e3.f5204r == 0 && c0956e3.mo5664w() == 0.0f))) {
                    if (!c0956e3.mo5635e0() && !c0956e3.mo5637f0() && z && !c0956e3.mo5635e0()) {
                        m5697g(c0956e, abstractC0972b, c0956e3);
                    }
                }
            }
        }
        C0953d mo5650p3 = c0956e.mo5650p(C0953d.EnumC0955b.BASELINE);
        if (mo5650p3.mo5556d() == null || !mo5650p3.mo5566n()) {
            return;
        }
        int mo5557e3 = mo5650p3.mo5557e();
        Iterator<C0953d> it3 = mo5650p3.mo5556d().iterator();
        while (it3.hasNext()) {
            C0953d next3 = it3.next();
            C0956e c0956e4 = next3.f5124d;
            boolean m5691a3 = m5691a(c0956e4);
            if (c0956e4.mo5638g0() && m5691a3) {
                C0959f.m5506F1(c0956e4, abstractC0972b, new C0970b.C0971a(), C0970b.C0971a.f5324a);
            }
            if (c0956e4.mo5609R() != C0956e.EnumC0958b.MATCH_CONSTRAINT || m5691a3) {
                if (!c0956e4.mo5638g0() && next3 == c0956e4.f5159O) {
                    c0956e4.mo5657s0(mo5557e3);
                    m5699i(c0956e4, abstractC0972b);
                }
            }
        }
    }
}
