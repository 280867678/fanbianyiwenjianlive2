package p063c.p120j.p121a.p122a.p131i2.p141n0;

import android.util.SparseArray;
import java.util.ArrayList;
import java.util.List;
import p063c.p120j.p121a.p122a.C2545v0;
import p063c.p120j.p121a.p122a.p131i2.p141n0.AbstractC2029i0;
import p063c.p120j.p121a.p122a.p167p2.C2461b0;
import p063c.p120j.p121a.p122a.p167p2.C2482i;
import p063c.p120j.p184b.p186b.AbstractC2758q;

/* renamed from: c.j.a.a.i2.n0.l */
/* loaded from: classes.dex */
public final class C2038l implements AbstractC2029i0.AbstractC2032c {

    /* renamed from: a */
    private final int f8780a;

    /* renamed from: b */
    private final List<C2545v0> f8781b;

    public C2038l(int i) {
        this(i, AbstractC2758q.m17206p());
    }

    public C2038l(int i, List<C2545v0> list) {
        this.f8780a = i;
        this.f8781b = list;
    }

    /* renamed from: c */
    private C2018e0 m20045c(AbstractC2029i0.C2031b c2031b) {
        return new C2018e0(m20043e(c2031b));
    }

    /* renamed from: d */
    private C2037k0 m20044d(AbstractC2029i0.C2031b c2031b) {
        return new C2037k0(m20043e(c2031b));
    }

    /* renamed from: e */
    private List<C2545v0> m20043e(AbstractC2029i0.C2031b c2031b) {
        String str;
        int i;
        if (m20042f(32)) {
            return this.f8781b;
        }
        C2461b0 c2461b0 = new C2461b0(c2031b.f8737d);
        List<C2545v0> list = this.f8781b;
        while (c2461b0.m18614a() > 0) {
            int m18628D = c2461b0.m18628D();
            int m18610e = c2461b0.m18610e() + c2461b0.m18628D();
            if (m18628D == 134) {
                list = new ArrayList<>();
                int m18628D2 = c2461b0.m18628D() & 31;
                for (int i2 = 0; i2 < m18628D2; i2++) {
                    String m18631A = c2461b0.m18631A(3);
                    int m18628D3 = c2461b0.m18628D();
                    boolean z = true;
                    boolean z2 = (m18628D3 & 128) != 0;
                    if (z2) {
                        i = m18628D3 & 63;
                        str = "application/cea-708";
                    } else {
                        str = "application/cea-608";
                        i = 1;
                    }
                    byte m18628D4 = (byte) c2461b0.m18628D();
                    c2461b0.m18615Q(1);
                    List<byte[]> list2 = null;
                    if (z2) {
                        if ((m18628D4 & 64) == 0) {
                            z = false;
                        }
                        list2 = C2482i.m18532b(z);
                    }
                    list.add(new C2545v0.C2547b().m18014e0(str).m18028V(m18631A).m18044F(i).m18030T(list2).m18045E());
                }
            }
            c2461b0.m18616P(m18610e);
        }
        return list;
    }

    /* renamed from: f */
    private boolean m20042f(int i) {
        return (i & this.f8780a) != 0;
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.p141n0.AbstractC2029i0.AbstractC2032c
    /* renamed from: a */
    public AbstractC2029i0 mo20047a(int i, AbstractC2029i0.C2031b c2031b) {
        if (i != 2) {
            if (i == 3 || i == 4) {
                return new C2058y(new C2055v(c2031b.f8735b));
            }
            if (i == 21) {
                return new C2058y(new C2053t());
            }
            if (i == 27) {
                if (!m20042f(4)) {
                    return new C2058y(new C2047r(m20045c(c2031b), m20042f(1), m20042f(8)));
                }
                return null;
            } else if (i == 36) {
                return new C2058y(new C2051s(m20045c(c2031b)));
            } else {
                if (i == 89) {
                    return new C2058y(new C2040n(c2031b.f8736c));
                }
                if (i != 138) {
                    if (i == 172) {
                        return new C2058y(new C2028i(c2031b.f8735b));
                    }
                    if (i == 257) {
                        return new C2016d0(new C2057x("application/vnd.dvb.ait"));
                    }
                    if (i != 129) {
                        if (i != 130) {
                            if (i == 134) {
                                if (!m20042f(16)) {
                                    return new C2016d0(new C2057x("application/x-scte35"));
                                }
                                return null;
                            } else if (i != 135) {
                                switch (i) {
                                    case 15:
                                        if (!m20042f(2)) {
                                            return new C2058y(new C2036k(false, c2031b.f8735b));
                                        }
                                        return null;
                                    case 16:
                                        return new C2058y(new C2044q(m20044d(c2031b)));
                                    case 17:
                                        if (!m20042f(2)) {
                                            return new C2058y(new C2054u(c2031b.f8735b));
                                        }
                                        return null;
                                    default:
                                        return null;
                                }
                            }
                        } else if (!m20042f(64)) {
                            return null;
                        }
                    }
                    return new C2058y(new C2022g(c2031b.f8735b));
                }
                return new C2058y(new C2039m(c2031b.f8735b));
            }
        }
        return new C2058y(new C2042p(m20044d(c2031b)));
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.p141n0.AbstractC2029i0.AbstractC2032c
    /* renamed from: b */
    public SparseArray<AbstractC2029i0> mo20046b() {
        return new SparseArray<>();
    }
}
