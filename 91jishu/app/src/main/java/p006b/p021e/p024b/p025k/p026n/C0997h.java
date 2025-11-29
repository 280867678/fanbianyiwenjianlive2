package p006b.p021e.p024b.p025k.p026n;

import java.util.ArrayList;
import java.util.Iterator;
import p006b.p021e.p024b.p025k.C0968a;
import p006b.p021e.p024b.p025k.C0971d;
import p006b.p021e.p024b.p025k.C0974e;
import p006b.p021e.p024b.p025k.C0977f;
import p006b.p021e.p024b.p025k.C0980h;
import p006b.p021e.p024b.p025k.p026n.C0988b;

/* renamed from: b.e.b.k.n.h */
/* loaded from: classes.dex */
public class C0997h {

    /* renamed from: a */
    private static C0988b.C0989a f5367a = new C0988b.C0989a();

    /* renamed from: a */
    private static boolean m22074a(C0974e c0974e) {
        C0974e.EnumC0976b m22333B = c0974e.m22333B();
        C0974e.EnumC0976b m22301R = c0974e.m22301R();
        C0977f c0977f = c0974e.m22313L() != null ? (C0977f) c0974e.m22313L() : null;
        if (c0977f != null) {
            c0977f.m22333B();
            C0974e.EnumC0976b enumC0976b = C0974e.EnumC0976b.FIXED;
        }
        if (c0977f != null) {
            c0977f.m22301R();
            C0974e.EnumC0976b enumC0976b2 = C0974e.EnumC0976b.FIXED;
        }
        C0974e.EnumC0976b enumC0976b3 = C0974e.EnumC0976b.FIXED;
        boolean z = m22333B == enumC0976b3 || m22333B == C0974e.EnumC0976b.WRAP_CONTENT || (m22333B == C0974e.EnumC0976b.MATCH_CONSTRAINT && c0974e.f5208q == 0 && c0974e.f5176Z == 0.0f && c0974e.m22287Y(0)) || c0974e.mo22147h0();
        boolean z2 = m22301R == enumC0976b3 || m22301R == C0974e.EnumC0976b.WRAP_CONTENT || (m22301R == C0974e.EnumC0976b.MATCH_CONSTRAINT && c0974e.f5210r == 0 && c0974e.f5176Z == 0.0f && c0974e.m22287Y(1)) || c0974e.mo22145i0();
        if (c0974e.f5176Z <= 0.0f || (!z && !z2)) {
            return z && z2;
        }
        return true;
    }

    /* renamed from: b */
    private static void m22073b(C0974e c0974e, C0988b.AbstractC0990b abstractC0990b, boolean z) {
        C0971d c0971d;
        C0971d c0971d2;
        C0971d c0971d3;
        C0971d c0971d4;
        C0971d c0971d5;
        if (!(c0974e instanceof C0977f) && c0974e.m22272g0() && m22074a(c0974e)) {
            C0977f.m22235F1(c0974e, abstractC0990b, new C0988b.C0989a(), C0988b.C0989a.f5330a);
        }
        C0971d mo22138p = c0974e.mo22138p(C0971d.EnumC0973b.LEFT);
        C0971d mo22138p2 = c0974e.mo22138p(C0971d.EnumC0973b.RIGHT);
        int m22352e = mo22138p.m22352e();
        int m22352e2 = mo22138p2.m22352e();
        if (mo22138p.m22353d() != null && mo22138p.m22343n()) {
            Iterator<C0971d> it = mo22138p.m22353d().iterator();
            while (it.hasNext()) {
                C0971d next = it.next();
                C0974e c0974e2 = next.f5130d;
                boolean m22074a = m22074a(c0974e2);
                if (c0974e2.m22272g0() && m22074a) {
                    C0977f.m22235F1(c0974e2, abstractC0990b, new C0988b.C0989a(), C0988b.C0989a.f5330a);
                }
                C0974e.EnumC0976b m22333B = c0974e2.m22333B();
                C0974e.EnumC0976b enumC0976b = C0974e.EnumC0976b.MATCH_CONSTRAINT;
                if (m22333B != enumC0976b || m22074a) {
                    if (!c0974e2.m22272g0()) {
                        C0971d c0971d6 = c0974e2.f5158K;
                        if (next == c0971d6 && c0974e2.f5162M.f5132f == null) {
                            int m22351f = c0971d6.m22351f() + m22352e;
                            c0974e2.m22253t0(m22351f, c0974e2.m22295U() + m22351f);
                        } else {
                            C0971d c0971d7 = c0974e2.f5162M;
                            if (next == c0971d7 && c0971d6.f5132f == null) {
                                int m22351f2 = m22352e - c0971d7.m22351f();
                                c0974e2.m22253t0(m22351f2 - c0974e2.m22295U(), m22351f2);
                            } else if (next == c0971d6 && (c0971d3 = c0971d7.f5132f) != null && c0971d3.m22343n() && !c0974e2.m22279c0()) {
                                m22071d(abstractC0990b, c0974e2, z);
                            }
                        }
                        m22073b(c0974e2, abstractC0990b, z);
                    }
                } else if (c0974e2.m22333B() == enumC0976b && c0974e2.f5216u >= 0 && c0974e2.f5214t >= 0 && (c0974e2.m22297T() == 8 || (c0974e2.f5208q == 0 && c0974e2.m22248w() == 0.0f))) {
                    if (!c0974e2.m22279c0() && !c0974e2.m22273f0()) {
                        if (((next == c0974e2.f5158K && (c0971d5 = c0974e2.f5162M.f5132f) != null && c0971d5.m22343n()) || (next == c0974e2.f5162M && (c0971d4 = c0974e2.f5158K.f5132f) != null && c0971d4.m22343n())) && !c0974e2.m22279c0()) {
                            m22070e(c0974e, abstractC0990b, c0974e2, z);
                        }
                    }
                }
            }
        }
        if (!(c0974e instanceof C0980h) && mo22138p2.m22353d() != null && mo22138p2.m22343n()) {
            Iterator<C0971d> it2 = mo22138p2.m22353d().iterator();
            while (it2.hasNext()) {
                C0971d next2 = it2.next();
                C0974e c0974e3 = next2.f5130d;
                boolean m22074a2 = m22074a(c0974e3);
                if (c0974e3.m22272g0() && m22074a2) {
                    C0977f.m22235F1(c0974e3, abstractC0990b, new C0988b.C0989a(), C0988b.C0989a.f5330a);
                }
                boolean z2 = (next2 == c0974e3.f5158K && (c0971d2 = c0974e3.f5162M.f5132f) != null && c0971d2.m22343n()) || (next2 == c0974e3.f5162M && (c0971d = c0974e3.f5158K.f5132f) != null && c0971d.m22343n());
                C0974e.EnumC0976b m22333B2 = c0974e3.m22333B();
                C0974e.EnumC0976b enumC0976b2 = C0974e.EnumC0976b.MATCH_CONSTRAINT;
                if (m22333B2 != enumC0976b2 || m22074a2) {
                    if (!c0974e3.m22272g0()) {
                        C0971d c0971d8 = c0974e3.f5158K;
                        if (next2 == c0971d8 && c0974e3.f5162M.f5132f == null) {
                            int m22351f3 = c0971d8.m22351f() + m22352e2;
                            c0974e3.m22253t0(m22351f3, c0974e3.m22295U() + m22351f3);
                        } else {
                            C0971d c0971d9 = c0974e3.f5162M;
                            if (next2 == c0971d9 && c0971d8.f5132f == null) {
                                int m22351f4 = m22352e2 - c0971d9.m22351f();
                                c0974e3.m22253t0(m22351f4 - c0974e3.m22295U(), m22351f4);
                            } else if (z2 && !c0974e3.m22279c0()) {
                                m22071d(abstractC0990b, c0974e3, z);
                            }
                        }
                        m22073b(c0974e3, abstractC0990b, z);
                    }
                } else if (c0974e3.m22333B() == enumC0976b2 && c0974e3.f5216u >= 0 && c0974e3.f5214t >= 0 && (c0974e3.m22297T() == 8 || (c0974e3.f5208q == 0 && c0974e3.m22248w() == 0.0f))) {
                    if (!c0974e3.m22279c0() && !c0974e3.m22273f0() && z2 && !c0974e3.m22279c0()) {
                        m22070e(c0974e, abstractC0990b, c0974e3, z);
                    }
                }
            }
        }
    }

    /* renamed from: c */
    private static void m22072c(C0968a c0968a, C0988b.AbstractC0990b abstractC0990b, int i, boolean z) {
        if (c0968a.m22370g1()) {
            if (i == 0) {
                m22073b(c0968a, abstractC0990b, z);
            } else {
                m22066i(c0968a, abstractC0990b);
            }
        }
    }

    /* renamed from: d */
    private static void m22071d(C0988b.AbstractC0990b abstractC0990b, C0974e c0974e, boolean z) {
        float m22242z = c0974e.m22242z();
        int m22352e = c0974e.f5158K.f5132f.m22352e();
        int m22352e2 = c0974e.f5162M.f5132f.m22352e();
        int m22351f = c0974e.f5158K.m22351f() + m22352e;
        int m22351f2 = m22352e2 - c0974e.f5162M.m22351f();
        if (m22352e == m22352e2) {
            m22242z = 0.5f;
        } else {
            m22352e = m22351f;
            m22352e2 = m22351f2;
        }
        int m22295U = c0974e.m22295U();
        int i = (m22352e2 - m22352e) - m22295U;
        if (m22352e > m22352e2) {
            i = (m22352e - m22352e2) - m22295U;
        }
        int i2 = ((int) ((m22242z * i) + 0.5f)) + m22352e;
        int i3 = i2 + m22295U;
        if (m22352e > m22352e2) {
            i3 = i2 - m22295U;
        }
        c0974e.m22253t0(i2, i3);
        m22073b(c0974e, abstractC0990b, z);
    }

    /* renamed from: e */
    private static void m22070e(C0974e c0974e, C0988b.AbstractC0990b abstractC0990b, C0974e c0974e2, boolean z) {
        float m22242z = c0974e2.m22242z();
        int m22352e = c0974e2.f5158K.f5132f.m22352e() + c0974e2.f5158K.m22351f();
        int m22352e2 = c0974e2.f5162M.f5132f.m22352e() - c0974e2.f5162M.m22351f();
        if (m22352e2 >= m22352e) {
            int m22295U = c0974e2.m22295U();
            if (c0974e2.m22297T() != 8) {
                int i = c0974e2.f5208q;
                if (i == 2) {
                    if (!(c0974e instanceof C0977f)) {
                        c0974e = c0974e.m22313L();
                    }
                    m22295U = (int) (c0974e2.m22242z() * 0.5f * c0974e.m22295U());
                } else if (i == 0) {
                    m22295U = m22352e2 - m22352e;
                }
                m22295U = Math.max(c0974e2.f5214t, m22295U);
                int i2 = c0974e2.f5216u;
                if (i2 > 0) {
                    m22295U = Math.min(i2, m22295U);
                }
            }
            int i3 = m22352e + ((int) ((m22242z * ((m22352e2 - m22352e) - m22295U)) + 0.5f));
            c0974e2.m22253t0(i3, m22295U + i3);
            m22073b(c0974e2, abstractC0990b, z);
        }
    }

    /* renamed from: f */
    private static void m22069f(C0988b.AbstractC0990b abstractC0990b, C0974e c0974e) {
        float m22305P = c0974e.m22305P();
        int m22352e = c0974e.f5160L.f5132f.m22352e();
        int m22352e2 = c0974e.f5164N.f5132f.m22352e();
        int m22351f = c0974e.f5160L.m22351f() + m22352e;
        int m22351f2 = m22352e2 - c0974e.f5164N.m22351f();
        if (m22352e == m22352e2) {
            m22305P = 0.5f;
        } else {
            m22352e = m22351f;
            m22352e2 = m22351f2;
        }
        int m22244y = c0974e.m22244y();
        int i = (m22352e2 - m22352e) - m22244y;
        if (m22352e > m22352e2) {
            i = (m22352e - m22352e2) - m22244y;
        }
        int i2 = (int) ((m22305P * i) + 0.5f);
        int i3 = m22352e + i2;
        int i4 = i3 + m22244y;
        if (m22352e > m22352e2) {
            i3 = m22352e - i2;
            i4 = i3 - m22244y;
        }
        c0974e.m22247w0(i3, i4);
        m22066i(c0974e, abstractC0990b);
    }

    /* renamed from: g */
    private static void m22068g(C0974e c0974e, C0988b.AbstractC0990b abstractC0990b, C0974e c0974e2) {
        float m22305P = c0974e2.m22305P();
        int m22352e = c0974e2.f5160L.f5132f.m22352e() + c0974e2.f5160L.m22351f();
        int m22352e2 = c0974e2.f5164N.f5132f.m22352e() - c0974e2.f5164N.m22351f();
        if (m22352e2 >= m22352e) {
            int m22244y = c0974e2.m22244y();
            if (c0974e2.m22297T() != 8) {
                int i = c0974e2.f5210r;
                if (i == 2) {
                    if (!(c0974e instanceof C0977f)) {
                        c0974e = c0974e.m22313L();
                    }
                    m22244y = (int) (m22305P * 0.5f * c0974e.m22244y());
                } else if (i == 0) {
                    m22244y = m22352e2 - m22352e;
                }
                m22244y = Math.max(c0974e2.f5220w, m22244y);
                int i2 = c0974e2.f5222x;
                if (i2 > 0) {
                    m22244y = Math.min(i2, m22244y);
                }
            }
            int i3 = m22352e + ((int) ((m22305P * ((m22352e2 - m22352e) - m22244y)) + 0.5f));
            c0974e2.m22247w0(i3, m22244y + i3);
            m22066i(c0974e2, abstractC0990b);
        }
    }

    /* renamed from: h */
    public static void m22067h(C0977f c0977f, C0988b.AbstractC0990b abstractC0990b) {
        int m22144i1;
        int m22144i12;
        C0974e.EnumC0976b m22333B = c0977f.m22333B();
        C0974e.EnumC0976b m22301R = c0977f.m22301R();
        c0977f.m22265m0();
        ArrayList<C0974e> m22107e1 = c0977f.m22107e1();
        int size = m22107e1.size();
        for (int i = 0; i < size; i++) {
            m22107e1.get(i).m22265m0();
        }
        boolean m22238C1 = c0977f.m22238C1();
        if (m22333B == C0974e.EnumC0976b.FIXED) {
            c0977f.m22253t0(0, c0977f.m22295U());
        } else {
            c0977f.m22251u0(0);
        }
        boolean z = false;
        boolean z2 = false;
        for (int i2 = 0; i2 < size; i2++) {
            C0974e c0974e = m22107e1.get(i2);
            if (c0974e instanceof C0980h) {
                C0980h c0980h = (C0980h) c0974e;
                if (c0980h.m22151f1() == 1) {
                    if (c0980h.m22149g1() != -1) {
                        m22144i12 = c0980h.m22149g1();
                    } else if (c0980h.m22146h1() == -1 || !c0977f.mo22147h0()) {
                        if (c0977f.mo22147h0()) {
                            m22144i12 = (int) ((c0980h.m22144i1() * c0977f.m22295U()) + 0.5f);
                        }
                        z = true;
                    } else {
                        m22144i12 = c0977f.m22295U() - c0980h.m22146h1();
                    }
                    c0980h.m22143j1(m22144i12);
                    z = true;
                }
            } else if ((c0974e instanceof C0968a) && ((C0968a) c0974e).m22366k1() == 0) {
                z2 = true;
            }
        }
        if (z) {
            for (int i3 = 0; i3 < size; i3++) {
                C0974e c0974e2 = m22107e1.get(i3);
                if (c0974e2 instanceof C0980h) {
                    C0980h c0980h2 = (C0980h) c0974e2;
                    if (c0980h2.m22151f1() == 1) {
                        m22073b(c0980h2, abstractC0990b, m22238C1);
                    }
                }
            }
        }
        m22073b(c0977f, abstractC0990b, m22238C1);
        if (z2) {
            for (int i4 = 0; i4 < size; i4++) {
                C0974e c0974e3 = m22107e1.get(i4);
                if (c0974e3 instanceof C0968a) {
                    C0968a c0968a = (C0968a) c0974e3;
                    if (c0968a.m22366k1() == 0) {
                        m22072c(c0968a, abstractC0990b, 0, m22238C1);
                    }
                }
            }
        }
        if (m22301R == C0974e.EnumC0976b.FIXED) {
            c0977f.m22247w0(0, c0977f.m22244y());
        } else {
            c0977f.m22249v0(0);
        }
        boolean z3 = false;
        boolean z4 = false;
        for (int i5 = 0; i5 < size; i5++) {
            C0974e c0974e4 = m22107e1.get(i5);
            if (c0974e4 instanceof C0980h) {
                C0980h c0980h3 = (C0980h) c0974e4;
                if (c0980h3.m22151f1() == 0) {
                    if (c0980h3.m22149g1() != -1) {
                        m22144i1 = c0980h3.m22149g1();
                    } else if (c0980h3.m22146h1() == -1 || !c0977f.mo22145i0()) {
                        if (c0977f.mo22145i0()) {
                            m22144i1 = (int) ((c0980h3.m22144i1() * c0977f.m22244y()) + 0.5f);
                        }
                        z3 = true;
                    } else {
                        m22144i1 = c0977f.m22244y() - c0980h3.m22146h1();
                    }
                    c0980h3.m22143j1(m22144i1);
                    z3 = true;
                }
            } else if ((c0974e4 instanceof C0968a) && ((C0968a) c0974e4).m22366k1() == 1) {
                z4 = true;
            }
        }
        if (z3) {
            for (int i6 = 0; i6 < size; i6++) {
                C0974e c0974e5 = m22107e1.get(i6);
                if (c0974e5 instanceof C0980h) {
                    C0980h c0980h4 = (C0980h) c0974e5;
                    if (c0980h4.m22151f1() == 0) {
                        m22066i(c0980h4, abstractC0990b);
                    }
                }
            }
        }
        m22066i(c0977f, abstractC0990b);
        if (z4) {
            for (int i7 = 0; i7 < size; i7++) {
                C0974e c0974e6 = m22107e1.get(i7);
                if (c0974e6 instanceof C0968a) {
                    C0968a c0968a2 = (C0968a) c0974e6;
                    if (c0968a2.m22366k1() == 1) {
                        m22072c(c0968a2, abstractC0990b, 1, m22238C1);
                    }
                }
            }
        }
        for (int i8 = 0; i8 < size; i8++) {
            C0974e c0974e7 = m22107e1.get(i8);
            if (c0974e7.m22272g0() && m22074a(c0974e7)) {
                C0977f.m22235F1(c0974e7, abstractC0990b, f5367a, C0988b.C0989a.f5330a);
                m22073b(c0974e7, abstractC0990b, m22238C1);
                m22066i(c0974e7, abstractC0990b);
            }
        }
    }

    /* renamed from: i */
    private static void m22066i(C0974e c0974e, C0988b.AbstractC0990b abstractC0990b) {
        C0971d c0971d;
        C0971d c0971d2;
        C0971d c0971d3;
        C0971d c0971d4;
        C0971d c0971d5;
        if (!(c0974e instanceof C0977f) && c0974e.m22272g0() && m22074a(c0974e)) {
            C0977f.m22235F1(c0974e, abstractC0990b, new C0988b.C0989a(), C0988b.C0989a.f5330a);
        }
        C0971d mo22138p = c0974e.mo22138p(C0971d.EnumC0973b.TOP);
        C0971d mo22138p2 = c0974e.mo22138p(C0971d.EnumC0973b.BOTTOM);
        int m22352e = mo22138p.m22352e();
        int m22352e2 = mo22138p2.m22352e();
        if (mo22138p.m22353d() != null && mo22138p.m22343n()) {
            Iterator<C0971d> it = mo22138p.m22353d().iterator();
            while (it.hasNext()) {
                C0971d next = it.next();
                C0974e c0974e2 = next.f5130d;
                boolean m22074a = m22074a(c0974e2);
                if (c0974e2.m22272g0() && m22074a) {
                    C0977f.m22235F1(c0974e2, abstractC0990b, new C0988b.C0989a(), C0988b.C0989a.f5330a);
                }
                C0974e.EnumC0976b m22301R = c0974e2.m22301R();
                C0974e.EnumC0976b enumC0976b = C0974e.EnumC0976b.MATCH_CONSTRAINT;
                if (m22301R != enumC0976b || m22074a) {
                    if (!c0974e2.m22272g0()) {
                        C0971d c0971d6 = c0974e2.f5160L;
                        if (next == c0971d6 && c0974e2.f5164N.f5132f == null) {
                            int m22351f = c0971d6.m22351f() + m22352e;
                            c0974e2.m22247w0(m22351f, c0974e2.m22244y() + m22351f);
                        } else {
                            C0971d c0971d7 = c0974e2.f5164N;
                            if (next == c0971d7 && c0971d7.f5132f == null) {
                                int m22351f2 = m22352e - c0971d7.m22351f();
                                c0974e2.m22247w0(m22351f2 - c0974e2.m22244y(), m22351f2);
                            } else if (next == c0971d6 && (c0971d3 = c0971d7.f5132f) != null && c0971d3.m22343n()) {
                                m22069f(abstractC0990b, c0974e2);
                            }
                        }
                        m22066i(c0974e2, abstractC0990b);
                    }
                } else if (c0974e2.m22301R() == enumC0976b && c0974e2.f5222x >= 0 && c0974e2.f5220w >= 0 && (c0974e2.m22297T() == 8 || (c0974e2.f5210r == 0 && c0974e2.m22248w() == 0.0f))) {
                    if (!c0974e2.m22275e0() && !c0974e2.m22273f0()) {
                        if (((next == c0974e2.f5160L && (c0971d5 = c0974e2.f5164N.f5132f) != null && c0971d5.m22343n()) || (next == c0974e2.f5164N && (c0971d4 = c0974e2.f5160L.f5132f) != null && c0971d4.m22343n())) && !c0974e2.m22275e0()) {
                            m22068g(c0974e, abstractC0990b, c0974e2);
                        }
                    }
                }
            }
        }
        if (c0974e instanceof C0980h) {
            return;
        }
        if (mo22138p2.m22353d() != null && mo22138p2.m22343n()) {
            Iterator<C0971d> it2 = mo22138p2.m22353d().iterator();
            while (it2.hasNext()) {
                C0971d next2 = it2.next();
                C0974e c0974e3 = next2.f5130d;
                boolean m22074a2 = m22074a(c0974e3);
                if (c0974e3.m22272g0() && m22074a2) {
                    C0977f.m22235F1(c0974e3, abstractC0990b, new C0988b.C0989a(), C0988b.C0989a.f5330a);
                }
                boolean z = (next2 == c0974e3.f5160L && (c0971d2 = c0974e3.f5164N.f5132f) != null && c0971d2.m22343n()) || (next2 == c0974e3.f5164N && (c0971d = c0974e3.f5160L.f5132f) != null && c0971d.m22343n());
                C0974e.EnumC0976b m22301R2 = c0974e3.m22301R();
                C0974e.EnumC0976b enumC0976b2 = C0974e.EnumC0976b.MATCH_CONSTRAINT;
                if (m22301R2 != enumC0976b2 || m22074a2) {
                    if (!c0974e3.m22272g0()) {
                        C0971d c0971d8 = c0974e3.f5160L;
                        if (next2 == c0971d8 && c0974e3.f5164N.f5132f == null) {
                            int m22351f3 = c0971d8.m22351f() + m22352e2;
                            c0974e3.m22247w0(m22351f3, c0974e3.m22244y() + m22351f3);
                        } else {
                            C0971d c0971d9 = c0974e3.f5164N;
                            if (next2 == c0971d9 && c0971d8.f5132f == null) {
                                int m22351f4 = m22352e2 - c0971d9.m22351f();
                                c0974e3.m22247w0(m22351f4 - c0974e3.m22244y(), m22351f4);
                            } else if (z && !c0974e3.m22275e0()) {
                                m22069f(abstractC0990b, c0974e3);
                            }
                        }
                        m22066i(c0974e3, abstractC0990b);
                    }
                } else if (c0974e3.m22301R() == enumC0976b2 && c0974e3.f5222x >= 0 && c0974e3.f5220w >= 0 && (c0974e3.m22297T() == 8 || (c0974e3.f5210r == 0 && c0974e3.m22248w() == 0.0f))) {
                    if (!c0974e3.m22275e0() && !c0974e3.m22273f0() && z && !c0974e3.m22275e0()) {
                        m22068g(c0974e, abstractC0990b, c0974e3);
                    }
                }
            }
        }
        C0971d mo22138p3 = c0974e.mo22138p(C0971d.EnumC0973b.BASELINE);
        if (mo22138p3.m22353d() == null || !mo22138p3.m22343n()) {
            return;
        }
        int m22352e3 = mo22138p3.m22352e();
        Iterator<C0971d> it3 = mo22138p3.m22353d().iterator();
        while (it3.hasNext()) {
            C0971d next3 = it3.next();
            C0974e c0974e4 = next3.f5130d;
            boolean m22074a3 = m22074a(c0974e4);
            if (c0974e4.m22272g0() && m22074a3) {
                C0977f.m22235F1(c0974e4, abstractC0990b, new C0988b.C0989a(), C0988b.C0989a.f5330a);
            }
            if (c0974e4.m22301R() != C0974e.EnumC0976b.MATCH_CONSTRAINT || m22074a3) {
                if (!c0974e4.m22272g0() && next3 == c0974e4.f5165O) {
                    c0974e4.m22255s0(m22352e3);
                    m22066i(c0974e4, abstractC0990b);
                }
            }
        }
    }
}
