package p006b.p021e.p024b.p025k.p026n;

import java.util.ArrayList;
import java.util.Iterator;
import p006b.p021e.p024b.p025k.C0976a;
import p006b.p021e.p024b.p025k.C0979d;
import p006b.p021e.p024b.p025k.C0982e;
import p006b.p021e.p024b.p025k.C0985f;
import p006b.p021e.p024b.p025k.C0988h;
import p006b.p021e.p024b.p025k.p026n.C0996b;

/* renamed from: b.e.b.k.n.h */
/* loaded from: classes.dex */
public class C1005h {

    /* renamed from: a */
    private static C0996b.C0997a f5352a = new C0996b.C0997a();

    /* renamed from: a */
    private static boolean m23119a(C0982e c0982e) {
        C0982e.EnumC0984b m23378B = c0982e.m23378B();
        C0982e.EnumC0984b m23346R = c0982e.m23346R();
        C0985f c0985f = c0982e.m23358L() != null ? (C0985f) c0982e.m23358L() : null;
        if (c0985f != null) {
            c0985f.m23378B();
            C0982e.EnumC0984b enumC0984b = C0982e.EnumC0984b.FIXED;
        }
        if (c0985f != null) {
            c0985f.m23346R();
            C0982e.EnumC0984b enumC0984b2 = C0982e.EnumC0984b.FIXED;
        }
        C0982e.EnumC0984b enumC0984b3 = C0982e.EnumC0984b.FIXED;
        boolean z = m23378B == enumC0984b3 || m23378B == C0982e.EnumC0984b.WRAP_CONTENT || (m23378B == C0982e.EnumC0984b.MATCH_CONSTRAINT && c0982e.f5193q == 0 && c0982e.f5161Z == 0.0f && c0982e.m23332Y(0)) || c0982e.mo23192h0();
        boolean z2 = m23346R == enumC0984b3 || m23346R == C0982e.EnumC0984b.WRAP_CONTENT || (m23346R == C0982e.EnumC0984b.MATCH_CONSTRAINT && c0982e.f5195r == 0 && c0982e.f5161Z == 0.0f && c0982e.m23332Y(1)) || c0982e.mo23190i0();
        if (c0982e.f5161Z <= 0.0f || (!z && !z2)) {
            return z && z2;
        }
        return true;
    }

    /* renamed from: b */
    private static void m23118b(C0982e c0982e, C0996b.AbstractC0998b abstractC0998b, boolean z) {
        C0979d c0979d;
        C0979d c0979d2;
        C0979d c0979d3;
        C0979d c0979d4;
        C0979d c0979d5;
        if (!(c0982e instanceof C0985f) && c0982e.m23317g0() && m23119a(c0982e)) {
            C0985f.m23280F1(c0982e, abstractC0998b, new C0996b.C0997a(), C0996b.C0997a.f5315a);
        }
        C0979d mo23183p = c0982e.mo23183p(C0979d.EnumC0981b.LEFT);
        C0979d mo23183p2 = c0982e.mo23183p(C0979d.EnumC0981b.RIGHT);
        int m23397e = mo23183p.m23397e();
        int m23397e2 = mo23183p2.m23397e();
        if (mo23183p.m23398d() != null && mo23183p.m23388n()) {
            Iterator<C0979d> it = mo23183p.m23398d().iterator();
            while (it.hasNext()) {
                C0979d next = it.next();
                C0982e c0982e2 = next.f5115d;
                boolean m23119a = m23119a(c0982e2);
                if (c0982e2.m23317g0() && m23119a) {
                    C0985f.m23280F1(c0982e2, abstractC0998b, new C0996b.C0997a(), C0996b.C0997a.f5315a);
                }
                C0982e.EnumC0984b m23378B = c0982e2.m23378B();
                C0982e.EnumC0984b enumC0984b = C0982e.EnumC0984b.MATCH_CONSTRAINT;
                if (m23378B != enumC0984b || m23119a) {
                    if (!c0982e2.m23317g0()) {
                        C0979d c0979d6 = c0982e2.f5143K;
                        if (next == c0979d6 && c0982e2.f5147M.f5117f == null) {
                            int m23396f = c0979d6.m23396f() + m23397e;
                            c0982e2.m23298t0(m23396f, c0982e2.m23340U() + m23396f);
                        } else {
                            C0979d c0979d7 = c0982e2.f5147M;
                            if (next == c0979d7 && c0979d6.f5117f == null) {
                                int m23396f2 = m23397e - c0979d7.m23396f();
                                c0982e2.m23298t0(m23396f2 - c0982e2.m23340U(), m23396f2);
                            } else if (next == c0979d6 && (c0979d3 = c0979d7.f5117f) != null && c0979d3.m23388n() && !c0982e2.m23324c0()) {
                                m23116d(abstractC0998b, c0982e2, z);
                            }
                        }
                        m23118b(c0982e2, abstractC0998b, z);
                    }
                } else if (c0982e2.m23378B() == enumC0984b && c0982e2.f5201u >= 0 && c0982e2.f5199t >= 0 && (c0982e2.m23342T() == 8 || (c0982e2.f5193q == 0 && c0982e2.m23293w() == 0.0f))) {
                    if (!c0982e2.m23324c0() && !c0982e2.m23318f0()) {
                        if (((next == c0982e2.f5143K && (c0979d5 = c0982e2.f5147M.f5117f) != null && c0979d5.m23388n()) || (next == c0982e2.f5147M && (c0979d4 = c0982e2.f5143K.f5117f) != null && c0979d4.m23388n())) && !c0982e2.m23324c0()) {
                            m23115e(c0982e, abstractC0998b, c0982e2, z);
                        }
                    }
                }
            }
        }
        if (!(c0982e instanceof C0988h) && mo23183p2.m23398d() != null && mo23183p2.m23388n()) {
            Iterator<C0979d> it2 = mo23183p2.m23398d().iterator();
            while (it2.hasNext()) {
                C0979d next2 = it2.next();
                C0982e c0982e3 = next2.f5115d;
                boolean m23119a2 = m23119a(c0982e3);
                if (c0982e3.m23317g0() && m23119a2) {
                    C0985f.m23280F1(c0982e3, abstractC0998b, new C0996b.C0997a(), C0996b.C0997a.f5315a);
                }
                boolean z2 = (next2 == c0982e3.f5143K && (c0979d2 = c0982e3.f5147M.f5117f) != null && c0979d2.m23388n()) || (next2 == c0982e3.f5147M && (c0979d = c0982e3.f5143K.f5117f) != null && c0979d.m23388n());
                C0982e.EnumC0984b m23378B2 = c0982e3.m23378B();
                C0982e.EnumC0984b enumC0984b2 = C0982e.EnumC0984b.MATCH_CONSTRAINT;
                if (m23378B2 != enumC0984b2 || m23119a2) {
                    if (!c0982e3.m23317g0()) {
                        C0979d c0979d8 = c0982e3.f5143K;
                        if (next2 == c0979d8 && c0982e3.f5147M.f5117f == null) {
                            int m23396f3 = c0979d8.m23396f() + m23397e2;
                            c0982e3.m23298t0(m23396f3, c0982e3.m23340U() + m23396f3);
                        } else {
                            C0979d c0979d9 = c0982e3.f5147M;
                            if (next2 == c0979d9 && c0979d8.f5117f == null) {
                                int m23396f4 = m23397e2 - c0979d9.m23396f();
                                c0982e3.m23298t0(m23396f4 - c0982e3.m23340U(), m23396f4);
                            } else if (z2 && !c0982e3.m23324c0()) {
                                m23116d(abstractC0998b, c0982e3, z);
                            }
                        }
                        m23118b(c0982e3, abstractC0998b, z);
                    }
                } else if (c0982e3.m23378B() == enumC0984b2 && c0982e3.f5201u >= 0 && c0982e3.f5199t >= 0 && (c0982e3.m23342T() == 8 || (c0982e3.f5193q == 0 && c0982e3.m23293w() == 0.0f))) {
                    if (!c0982e3.m23324c0() && !c0982e3.m23318f0() && z2 && !c0982e3.m23324c0()) {
                        m23115e(c0982e, abstractC0998b, c0982e3, z);
                    }
                }
            }
        }
    }

    /* renamed from: c */
    private static void m23117c(C0976a c0976a, C0996b.AbstractC0998b abstractC0998b, int i, boolean z) {
        if (c0976a.m23415g1()) {
            if (i == 0) {
                m23118b(c0976a, abstractC0998b, z);
            } else {
                m23111i(c0976a, abstractC0998b);
            }
        }
    }

    /* renamed from: d */
    private static void m23116d(C0996b.AbstractC0998b abstractC0998b, C0982e c0982e, boolean z) {
        float m23287z = c0982e.m23287z();
        int m23397e = c0982e.f5143K.f5117f.m23397e();
        int m23397e2 = c0982e.f5147M.f5117f.m23397e();
        int m23396f = c0982e.f5143K.m23396f() + m23397e;
        int m23396f2 = m23397e2 - c0982e.f5147M.m23396f();
        if (m23397e == m23397e2) {
            m23287z = 0.5f;
        } else {
            m23397e = m23396f;
            m23397e2 = m23396f2;
        }
        int m23340U = c0982e.m23340U();
        int i = (m23397e2 - m23397e) - m23340U;
        if (m23397e > m23397e2) {
            i = (m23397e - m23397e2) - m23340U;
        }
        int i2 = ((int) ((m23287z * i) + 0.5f)) + m23397e;
        int i3 = i2 + m23340U;
        if (m23397e > m23397e2) {
            i3 = i2 - m23340U;
        }
        c0982e.m23298t0(i2, i3);
        m23118b(c0982e, abstractC0998b, z);
    }

    /* renamed from: e */
    private static void m23115e(C0982e c0982e, C0996b.AbstractC0998b abstractC0998b, C0982e c0982e2, boolean z) {
        float m23287z = c0982e2.m23287z();
        int m23397e = c0982e2.f5143K.f5117f.m23397e() + c0982e2.f5143K.m23396f();
        int m23397e2 = c0982e2.f5147M.f5117f.m23397e() - c0982e2.f5147M.m23396f();
        if (m23397e2 >= m23397e) {
            int m23340U = c0982e2.m23340U();
            if (c0982e2.m23342T() != 8) {
                int i = c0982e2.f5193q;
                if (i == 2) {
                    if (!(c0982e instanceof C0985f)) {
                        c0982e = c0982e.m23358L();
                    }
                    m23340U = (int) (c0982e2.m23287z() * 0.5f * c0982e.m23340U());
                } else if (i == 0) {
                    m23340U = m23397e2 - m23397e;
                }
                m23340U = Math.max(c0982e2.f5199t, m23340U);
                int i2 = c0982e2.f5201u;
                if (i2 > 0) {
                    m23340U = Math.min(i2, m23340U);
                }
            }
            int i3 = m23397e + ((int) ((m23287z * ((m23397e2 - m23397e) - m23340U)) + 0.5f));
            c0982e2.m23298t0(i3, m23340U + i3);
            m23118b(c0982e2, abstractC0998b, z);
        }
    }

    /* renamed from: f */
    private static void m23114f(C0996b.AbstractC0998b abstractC0998b, C0982e c0982e) {
        float m23350P = c0982e.m23350P();
        int m23397e = c0982e.f5145L.f5117f.m23397e();
        int m23397e2 = c0982e.f5149N.f5117f.m23397e();
        int m23396f = c0982e.f5145L.m23396f() + m23397e;
        int m23396f2 = m23397e2 - c0982e.f5149N.m23396f();
        if (m23397e == m23397e2) {
            m23350P = 0.5f;
        } else {
            m23397e = m23396f;
            m23397e2 = m23396f2;
        }
        int m23289y = c0982e.m23289y();
        int i = (m23397e2 - m23397e) - m23289y;
        if (m23397e > m23397e2) {
            i = (m23397e - m23397e2) - m23289y;
        }
        int i2 = (int) ((m23350P * i) + 0.5f);
        int i3 = m23397e + i2;
        int i4 = i3 + m23289y;
        if (m23397e > m23397e2) {
            i3 = m23397e - i2;
            i4 = i3 - m23289y;
        }
        c0982e.m23292w0(i3, i4);
        m23111i(c0982e, abstractC0998b);
    }

    /* renamed from: g */
    private static void m23113g(C0982e c0982e, C0996b.AbstractC0998b abstractC0998b, C0982e c0982e2) {
        float m23350P = c0982e2.m23350P();
        int m23397e = c0982e2.f5145L.f5117f.m23397e() + c0982e2.f5145L.m23396f();
        int m23397e2 = c0982e2.f5149N.f5117f.m23397e() - c0982e2.f5149N.m23396f();
        if (m23397e2 >= m23397e) {
            int m23289y = c0982e2.m23289y();
            if (c0982e2.m23342T() != 8) {
                int i = c0982e2.f5195r;
                if (i == 2) {
                    if (!(c0982e instanceof C0985f)) {
                        c0982e = c0982e.m23358L();
                    }
                    m23289y = (int) (m23350P * 0.5f * c0982e.m23289y());
                } else if (i == 0) {
                    m23289y = m23397e2 - m23397e;
                }
                m23289y = Math.max(c0982e2.f5205w, m23289y);
                int i2 = c0982e2.f5207x;
                if (i2 > 0) {
                    m23289y = Math.min(i2, m23289y);
                }
            }
            int i3 = m23397e + ((int) ((m23350P * ((m23397e2 - m23397e) - m23289y)) + 0.5f));
            c0982e2.m23292w0(i3, m23289y + i3);
            m23111i(c0982e2, abstractC0998b);
        }
    }

    /* renamed from: h */
    public static void m23112h(C0985f c0985f, C0996b.AbstractC0998b abstractC0998b) {
        int m23189i1;
        int m23189i12;
        C0982e.EnumC0984b m23378B = c0985f.m23378B();
        C0982e.EnumC0984b m23346R = c0985f.m23346R();
        c0985f.m23310m0();
        ArrayList<C0982e> m23152e1 = c0985f.m23152e1();
        int size = m23152e1.size();
        for (int i = 0; i < size; i++) {
            m23152e1.get(i).m23310m0();
        }
        boolean m23283C1 = c0985f.m23283C1();
        if (m23378B == C0982e.EnumC0984b.FIXED) {
            c0985f.m23298t0(0, c0985f.m23340U());
        } else {
            c0985f.m23296u0(0);
        }
        boolean z = false;
        boolean z2 = false;
        for (int i2 = 0; i2 < size; i2++) {
            C0982e c0982e = m23152e1.get(i2);
            if (c0982e instanceof C0988h) {
                C0988h c0988h = (C0988h) c0982e;
                if (c0988h.m23196f1() == 1) {
                    if (c0988h.m23194g1() != -1) {
                        m23189i12 = c0988h.m23194g1();
                    } else if (c0988h.m23191h1() == -1 || !c0985f.mo23192h0()) {
                        if (c0985f.mo23192h0()) {
                            m23189i12 = (int) ((c0988h.m23189i1() * c0985f.m23340U()) + 0.5f);
                        }
                        z = true;
                    } else {
                        m23189i12 = c0985f.m23340U() - c0988h.m23191h1();
                    }
                    c0988h.m23188j1(m23189i12);
                    z = true;
                }
            } else if ((c0982e instanceof C0976a) && ((C0976a) c0982e).m23411k1() == 0) {
                z2 = true;
            }
        }
        if (z) {
            for (int i3 = 0; i3 < size; i3++) {
                C0982e c0982e2 = m23152e1.get(i3);
                if (c0982e2 instanceof C0988h) {
                    C0988h c0988h2 = (C0988h) c0982e2;
                    if (c0988h2.m23196f1() == 1) {
                        m23118b(c0988h2, abstractC0998b, m23283C1);
                    }
                }
            }
        }
        m23118b(c0985f, abstractC0998b, m23283C1);
        if (z2) {
            for (int i4 = 0; i4 < size; i4++) {
                C0982e c0982e3 = m23152e1.get(i4);
                if (c0982e3 instanceof C0976a) {
                    C0976a c0976a = (C0976a) c0982e3;
                    if (c0976a.m23411k1() == 0) {
                        m23117c(c0976a, abstractC0998b, 0, m23283C1);
                    }
                }
            }
        }
        if (m23346R == C0982e.EnumC0984b.FIXED) {
            c0985f.m23292w0(0, c0985f.m23289y());
        } else {
            c0985f.m23294v0(0);
        }
        boolean z3 = false;
        boolean z4 = false;
        for (int i5 = 0; i5 < size; i5++) {
            C0982e c0982e4 = m23152e1.get(i5);
            if (c0982e4 instanceof C0988h) {
                C0988h c0988h3 = (C0988h) c0982e4;
                if (c0988h3.m23196f1() == 0) {
                    if (c0988h3.m23194g1() != -1) {
                        m23189i1 = c0988h3.m23194g1();
                    } else if (c0988h3.m23191h1() == -1 || !c0985f.mo23190i0()) {
                        if (c0985f.mo23190i0()) {
                            m23189i1 = (int) ((c0988h3.m23189i1() * c0985f.m23289y()) + 0.5f);
                        }
                        z3 = true;
                    } else {
                        m23189i1 = c0985f.m23289y() - c0988h3.m23191h1();
                    }
                    c0988h3.m23188j1(m23189i1);
                    z3 = true;
                }
            } else if ((c0982e4 instanceof C0976a) && ((C0976a) c0982e4).m23411k1() == 1) {
                z4 = true;
            }
        }
        if (z3) {
            for (int i6 = 0; i6 < size; i6++) {
                C0982e c0982e5 = m23152e1.get(i6);
                if (c0982e5 instanceof C0988h) {
                    C0988h c0988h4 = (C0988h) c0982e5;
                    if (c0988h4.m23196f1() == 0) {
                        m23111i(c0988h4, abstractC0998b);
                    }
                }
            }
        }
        m23111i(c0985f, abstractC0998b);
        if (z4) {
            for (int i7 = 0; i7 < size; i7++) {
                C0982e c0982e6 = m23152e1.get(i7);
                if (c0982e6 instanceof C0976a) {
                    C0976a c0976a2 = (C0976a) c0982e6;
                    if (c0976a2.m23411k1() == 1) {
                        m23117c(c0976a2, abstractC0998b, 1, m23283C1);
                    }
                }
            }
        }
        for (int i8 = 0; i8 < size; i8++) {
            C0982e c0982e7 = m23152e1.get(i8);
            if (c0982e7.m23317g0() && m23119a(c0982e7)) {
                C0985f.m23280F1(c0982e7, abstractC0998b, f5352a, C0996b.C0997a.f5315a);
                m23118b(c0982e7, abstractC0998b, m23283C1);
                m23111i(c0982e7, abstractC0998b);
            }
        }
    }

    /* renamed from: i */
    private static void m23111i(C0982e c0982e, C0996b.AbstractC0998b abstractC0998b) {
        C0979d c0979d;
        C0979d c0979d2;
        C0979d c0979d3;
        C0979d c0979d4;
        C0979d c0979d5;
        if (!(c0982e instanceof C0985f) && c0982e.m23317g0() && m23119a(c0982e)) {
            C0985f.m23280F1(c0982e, abstractC0998b, new C0996b.C0997a(), C0996b.C0997a.f5315a);
        }
        C0979d mo23183p = c0982e.mo23183p(C0979d.EnumC0981b.TOP);
        C0979d mo23183p2 = c0982e.mo23183p(C0979d.EnumC0981b.BOTTOM);
        int m23397e = mo23183p.m23397e();
        int m23397e2 = mo23183p2.m23397e();
        if (mo23183p.m23398d() != null && mo23183p.m23388n()) {
            Iterator<C0979d> it = mo23183p.m23398d().iterator();
            while (it.hasNext()) {
                C0979d next = it.next();
                C0982e c0982e2 = next.f5115d;
                boolean m23119a = m23119a(c0982e2);
                if (c0982e2.m23317g0() && m23119a) {
                    C0985f.m23280F1(c0982e2, abstractC0998b, new C0996b.C0997a(), C0996b.C0997a.f5315a);
                }
                C0982e.EnumC0984b m23346R = c0982e2.m23346R();
                C0982e.EnumC0984b enumC0984b = C0982e.EnumC0984b.MATCH_CONSTRAINT;
                if (m23346R != enumC0984b || m23119a) {
                    if (!c0982e2.m23317g0()) {
                        C0979d c0979d6 = c0982e2.f5145L;
                        if (next == c0979d6 && c0982e2.f5149N.f5117f == null) {
                            int m23396f = c0979d6.m23396f() + m23397e;
                            c0982e2.m23292w0(m23396f, c0982e2.m23289y() + m23396f);
                        } else {
                            C0979d c0979d7 = c0982e2.f5149N;
                            if (next == c0979d7 && c0979d7.f5117f == null) {
                                int m23396f2 = m23397e - c0979d7.m23396f();
                                c0982e2.m23292w0(m23396f2 - c0982e2.m23289y(), m23396f2);
                            } else if (next == c0979d6 && (c0979d3 = c0979d7.f5117f) != null && c0979d3.m23388n()) {
                                m23114f(abstractC0998b, c0982e2);
                            }
                        }
                        m23111i(c0982e2, abstractC0998b);
                    }
                } else if (c0982e2.m23346R() == enumC0984b && c0982e2.f5207x >= 0 && c0982e2.f5205w >= 0 && (c0982e2.m23342T() == 8 || (c0982e2.f5195r == 0 && c0982e2.m23293w() == 0.0f))) {
                    if (!c0982e2.m23320e0() && !c0982e2.m23318f0()) {
                        if (((next == c0982e2.f5145L && (c0979d5 = c0982e2.f5149N.f5117f) != null && c0979d5.m23388n()) || (next == c0982e2.f5149N && (c0979d4 = c0982e2.f5145L.f5117f) != null && c0979d4.m23388n())) && !c0982e2.m23320e0()) {
                            m23113g(c0982e, abstractC0998b, c0982e2);
                        }
                    }
                }
            }
        }
        if (c0982e instanceof C0988h) {
            return;
        }
        if (mo23183p2.m23398d() != null && mo23183p2.m23388n()) {
            Iterator<C0979d> it2 = mo23183p2.m23398d().iterator();
            while (it2.hasNext()) {
                C0979d next2 = it2.next();
                C0982e c0982e3 = next2.f5115d;
                boolean m23119a2 = m23119a(c0982e3);
                if (c0982e3.m23317g0() && m23119a2) {
                    C0985f.m23280F1(c0982e3, abstractC0998b, new C0996b.C0997a(), C0996b.C0997a.f5315a);
                }
                boolean z = (next2 == c0982e3.f5145L && (c0979d2 = c0982e3.f5149N.f5117f) != null && c0979d2.m23388n()) || (next2 == c0982e3.f5149N && (c0979d = c0982e3.f5145L.f5117f) != null && c0979d.m23388n());
                C0982e.EnumC0984b m23346R2 = c0982e3.m23346R();
                C0982e.EnumC0984b enumC0984b2 = C0982e.EnumC0984b.MATCH_CONSTRAINT;
                if (m23346R2 != enumC0984b2 || m23119a2) {
                    if (!c0982e3.m23317g0()) {
                        C0979d c0979d8 = c0982e3.f5145L;
                        if (next2 == c0979d8 && c0982e3.f5149N.f5117f == null) {
                            int m23396f3 = c0979d8.m23396f() + m23397e2;
                            c0982e3.m23292w0(m23396f3, c0982e3.m23289y() + m23396f3);
                        } else {
                            C0979d c0979d9 = c0982e3.f5149N;
                            if (next2 == c0979d9 && c0979d8.f5117f == null) {
                                int m23396f4 = m23397e2 - c0979d9.m23396f();
                                c0982e3.m23292w0(m23396f4 - c0982e3.m23289y(), m23396f4);
                            } else if (z && !c0982e3.m23320e0()) {
                                m23114f(abstractC0998b, c0982e3);
                            }
                        }
                        m23111i(c0982e3, abstractC0998b);
                    }
                } else if (c0982e3.m23346R() == enumC0984b2 && c0982e3.f5207x >= 0 && c0982e3.f5205w >= 0 && (c0982e3.m23342T() == 8 || (c0982e3.f5195r == 0 && c0982e3.m23293w() == 0.0f))) {
                    if (!c0982e3.m23320e0() && !c0982e3.m23318f0() && z && !c0982e3.m23320e0()) {
                        m23113g(c0982e, abstractC0998b, c0982e3);
                    }
                }
            }
        }
        C0979d mo23183p3 = c0982e.mo23183p(C0979d.EnumC0981b.BASELINE);
        if (mo23183p3.m23398d() == null || !mo23183p3.m23388n()) {
            return;
        }
        int m23397e3 = mo23183p3.m23397e();
        Iterator<C0979d> it3 = mo23183p3.m23398d().iterator();
        while (it3.hasNext()) {
            C0979d next3 = it3.next();
            C0982e c0982e4 = next3.f5115d;
            boolean m23119a3 = m23119a(c0982e4);
            if (c0982e4.m23317g0() && m23119a3) {
                C0985f.m23280F1(c0982e4, abstractC0998b, new C0996b.C0997a(), C0996b.C0997a.f5315a);
            }
            if (c0982e4.m23346R() != C0982e.EnumC0984b.MATCH_CONSTRAINT || m23119a3) {
                if (!c0982e4.m23317g0() && next3 == c0982e4.f5150O) {
                    c0982e4.m23300s0(m23397e3);
                    m23111i(c0982e4, abstractC0998b);
                }
            }
        }
    }
}
