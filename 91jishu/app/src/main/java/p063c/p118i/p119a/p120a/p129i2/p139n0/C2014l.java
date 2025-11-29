package p063c.p118i.p119a.p120a.p129i2.p139n0;

import android.util.SparseArray;
import java.util.ArrayList;
import java.util.List;
import p063c.p118i.p119a.p120a.C2521v0;
import p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC2005i0;
import p063c.p118i.p119a.p120a.p165p2.C2437b0;
import p063c.p118i.p119a.p120a.p165p2.C2458i;
import p063c.p118i.p182b.p184b.AbstractC2734q;

/* renamed from: c.i.a.a.i2.n0.l */
/* loaded from: classes.dex */
public final class C2014l implements AbstractC2005i0.AbstractC2008c {

    /* renamed from: a */
    private final int f8752a;

    /* renamed from: b */
    private final List<C2521v0> f8753b;

    public C2014l(int i) {
        this(i, AbstractC2734q.m16199p());
    }

    public C2014l(int i, List<C2521v0> list) {
        this.f8752a = i;
        this.f8753b = list;
    }

    /* renamed from: c */
    private C1994e0 m19038c(AbstractC2005i0.C2007b c2007b) {
        return new C1994e0(m19036e(c2007b));
    }

    /* renamed from: d */
    private C2013k0 m19037d(AbstractC2005i0.C2007b c2007b) {
        return new C2013k0(m19036e(c2007b));
    }

    /* renamed from: e */
    private List<C2521v0> m19036e(AbstractC2005i0.C2007b c2007b) {
        String str;
        int i;
        if (m19035f(32)) {
            return this.f8753b;
        }
        C2437b0 c2437b0 = new C2437b0(c2007b.f8709d);
        List<C2521v0> list = this.f8753b;
        while (c2437b0.m17607a() > 0) {
            int m17621D = c2437b0.m17621D();
            int m17603e = c2437b0.m17603e() + c2437b0.m17621D();
            if (m17621D == 134) {
                list = new ArrayList<>();
                int m17621D2 = c2437b0.m17621D() & 31;
                for (int i2 = 0; i2 < m17621D2; i2++) {
                    String m17624A = c2437b0.m17624A(3);
                    int m17621D3 = c2437b0.m17621D();
                    boolean z = true;
                    boolean z2 = (m17621D3 & 128) != 0;
                    if (z2) {
                        i = m17621D3 & 63;
                        str = "application/cea-708";
                    } else {
                        str = "application/cea-608";
                        i = 1;
                    }
                    byte m17621D4 = (byte) c2437b0.m17621D();
                    c2437b0.m17608Q(1);
                    List<byte[]> list2 = null;
                    if (z2) {
                        if ((m17621D4 & 64) == 0) {
                            z = false;
                        }
                        list2 = C2458i.m17525b(z);
                    }
                    list.add(new C2521v0.C2523b().m17007e0(str).m17021V(m17624A).m17037F(i).m17023T(list2).m17038E());
                }
            }
            c2437b0.m17609P(m17603e);
        }
        return list;
    }

    /* renamed from: f */
    private boolean m19035f(int i) {
        return (i & this.f8752a) != 0;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC2005i0.AbstractC2008c
    /* renamed from: a */
    public AbstractC2005i0 mo19040a(int i, AbstractC2005i0.C2007b c2007b) {
        if (i != 2) {
            if (i == 3 || i == 4) {
                return new C2034y(new C2031v(c2007b.f8707b));
            }
            if (i == 21) {
                return new C2034y(new C2029t());
            }
            if (i == 27) {
                if (!m19035f(4)) {
                    return new C2034y(new C2023r(m19038c(c2007b), m19035f(1), m19035f(8)));
                }
                return null;
            } else if (i == 36) {
                return new C2034y(new C2027s(m19038c(c2007b)));
            } else {
                if (i == 89) {
                    return new C2034y(new C2016n(c2007b.f8708c));
                }
                if (i != 138) {
                    if (i == 172) {
                        return new C2034y(new C2004i(c2007b.f8707b));
                    }
                    if (i == 257) {
                        return new C1992d0(new C2033x("application/vnd.dvb.ait"));
                    }
                    if (i != 129) {
                        if (i != 130) {
                            if (i == 134) {
                                if (!m19035f(16)) {
                                    return new C1992d0(new C2033x("application/x-scte35"));
                                }
                                return null;
                            } else if (i != 135) {
                                switch (i) {
                                    case 15:
                                        if (!m19035f(2)) {
                                            return new C2034y(new C2012k(false, c2007b.f8707b));
                                        }
                                        return null;
                                    case 16:
                                        return new C2034y(new C2020q(m19037d(c2007b)));
                                    case 17:
                                        if (!m19035f(2)) {
                                            return new C2034y(new C2030u(c2007b.f8707b));
                                        }
                                        return null;
                                    default:
                                        return null;
                                }
                            }
                        } else if (!m19035f(64)) {
                            return null;
                        }
                    }
                    return new C2034y(new C1998g(c2007b.f8707b));
                }
                return new C2034y(new C2015m(c2007b.f8707b));
            }
        }
        return new C2034y(new C2018p(m19037d(c2007b)));
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC2005i0.AbstractC2008c
    /* renamed from: b */
    public SparseArray<AbstractC2005i0> mo19039b() {
        return new SparseArray<>();
    }
}
