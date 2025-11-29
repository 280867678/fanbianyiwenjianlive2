package p063c.p118i.p119a.p120a.p129i2.p139n0;

import android.util.SparseArray;
import java.util.ArrayList;
import java.util.List;
import p063c.p118i.p119a.p120a.C2503v0;
import p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC1987i0;
import p063c.p118i.p119a.p120a.p165p2.C2419b0;
import p063c.p118i.p119a.p120a.p165p2.C2440i;
import p063c.p118i.p182b.p184b.AbstractC2716q;

/* renamed from: c.i.a.a.i2.n0.l */
/* loaded from: classes.dex */
public final class C1996l implements AbstractC1987i0.AbstractC1990c {

    /* renamed from: a */
    private final int f8746a;

    /* renamed from: b */
    private final List<C2503v0> f8747b;

    public C1996l(int i) {
        this(i, AbstractC2716q.m13328p());
    }

    public C1996l(int i, List<C2503v0> list) {
        this.f8746a = i;
        this.f8747b = list;
    }

    /* renamed from: c */
    private C1976e0 m9636c(AbstractC1987i0.C1989b c1989b) {
        return new C1976e0(m9638e(c1989b));
    }

    /* renamed from: d */
    private C1995k0 m9637d(AbstractC1987i0.C1989b c1989b) {
        return new C1995k0(m9638e(c1989b));
    }

    /* renamed from: e */
    private List<C2503v0> m9638e(AbstractC1987i0.C1989b c1989b) {
        String str;
        int i;
        if (m9639f(32)) {
            return this.f8747b;
        }
        C2419b0 c2419b0 = new C2419b0(c1989b.f8703d);
        List<C2503v0> list = this.f8747b;
        while (c2419b0.mo8867a() > 0) {
            int mo8853D = c2419b0.mo8853D();
            int mo8871e = c2419b0.mo8871e() + c2419b0.mo8853D();
            if (mo8853D == 134) {
                list = new ArrayList<>();
                int mo8853D2 = c2419b0.mo8853D() & 31;
                for (int i2 = 0; i2 < mo8853D2; i2++) {
                    String mo8850A = c2419b0.mo8850A(3);
                    int mo8853D3 = c2419b0.mo8853D();
                    boolean z = true;
                    boolean z2 = (mo8853D3 & 128) != 0;
                    if (z2) {
                        i = mo8853D3 & 63;
                        str = "application/cea-708";
                    } else {
                        str = "application/cea-608";
                        i = 1;
                    }
                    byte mo8853D4 = (byte) c2419b0.mo8853D();
                    c2419b0.mo8866Q(1);
                    List<byte[]> list2 = null;
                    if (z2) {
                        if ((mo8853D4 & 64) == 0) {
                            z = false;
                        }
                        list2 = C2440i.m11811b(z);
                    }
                    list.add(new C2503v0.C2505b().mo9076e0(str).mo9067V(mo8850A).mo9051F(i).mo9065T(list2).mo9050E());
                }
            }
            c2419b0.mo8865P(mo8871e);
        }
        return list;
    }

    /* renamed from: f */
    private boolean m9639f(int i) {
        return (i & this.f8746a) != 0;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC1987i0.AbstractC1990c
    /* renamed from: a */
    public AbstractC1987i0 mo7787a(int i, AbstractC1987i0.C1989b c1989b) {
        if (i != 2) {
            if (i == 3 || i == 4) {
                return new C2016y(new C2013v(c1989b.f8701b));
            }
            if (i == 21) {
                return new C2016y(new C2011t());
            }
            if (i == 27) {
                if (!m9639f(4)) {
                    return new C2016y(new C2005r(m9636c(c1989b), m9639f(1), m9639f(8)));
                }
                return null;
            } else if (i == 36) {
                return new C2016y(new C2009s(m9636c(c1989b)));
            } else {
                if (i == 89) {
                    return new C2016y(new C1998n(c1989b.f8702c));
                }
                if (i != 138) {
                    if (i == 172) {
                        return new C2016y(new C1986i(c1989b.f8701b));
                    }
                    if (i == 257) {
                        return new C1974d0(new C2015x("application/vnd.dvb.ait"));
                    }
                    if (i != 129) {
                        if (i != 130) {
                            if (i == 134) {
                                if (!m9639f(16)) {
                                    return new C1974d0(new C2015x("application/x-scte35"));
                                }
                                return null;
                            } else if (i != 135) {
                                switch (i) {
                                    case 15:
                                        if (!m9639f(2)) {
                                            return new C2016y(new C1994k(false, c1989b.f8701b));
                                        }
                                        return null;
                                    case 16:
                                        return new C2016y(new C2002q(m9637d(c1989b)));
                                    case 17:
                                        if (!m9639f(2)) {
                                            return new C2016y(new C2012u(c1989b.f8701b));
                                        }
                                        return null;
                                    default:
                                        return null;
                                }
                            }
                        } else if (!m9639f(64)) {
                            return null;
                        }
                    }
                    return new C2016y(new C1980g(c1989b.f8701b));
                }
                return new C2016y(new C1997m(c1989b.f8701b));
            }
        }
        return new C2016y(new C2000p(m9637d(c1989b)));
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC1987i0.AbstractC1990c
    /* renamed from: b */
    public SparseArray<AbstractC1987i0> mo7788b() {
        return new SparseArray<>();
    }
}
