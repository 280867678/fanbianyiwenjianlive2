package p063c.p120j.p197d.p209x.p210r.p211g.p212e;

import p063c.p120j.p197d.p201u.C2981a;

/* renamed from: c.j.d.x.r.g.e.j */
/* loaded from: classes.dex */
public abstract class AbstractC3055j {

    /* renamed from: a */
    private final C2981a f12726a;

    /* renamed from: b */
    private final C3065s f12727b;

    public AbstractC3055j(C2981a c2981a) {
        this.f12726a = c2981a;
        this.f12727b = new C3065s(c2981a);
    }

    /* renamed from: a */
    public static AbstractC3055j m16413a(C2981a c2981a) {
        if (c2981a.m16698g(1)) {
            return new C3052g(c2981a);
        }
        if (!c2981a.m16698g(2)) {
            return new C3056k(c2981a);
        }
        int m16380g = C3065s.m16380g(c2981a, 1, 4);
        if (m16380g == 4) {
            return new C3046a(c2981a);
        }
        if (m16380g == 5) {
            return new C3047b(c2981a);
        }
        int m16380g2 = C3065s.m16380g(c2981a, 1, 5);
        if (m16380g2 == 12) {
            return new C3048c(c2981a);
        }
        if (m16380g2 == 13) {
            return new C3049d(c2981a);
        }
        switch (C3065s.m16380g(c2981a, 1, 7)) {
            case 56:
                return new C3050e(c2981a, "310", "11");
            case 57:
                return new C3050e(c2981a, "320", "11");
            case 58:
                return new C3050e(c2981a, "310", "13");
            case 59:
                return new C3050e(c2981a, "320", "13");
            case 60:
                return new C3050e(c2981a, "310", "15");
            case 61:
                return new C3050e(c2981a, "320", "15");
            case 62:
                return new C3050e(c2981a, "310", "17");
            case 63:
                return new C3050e(c2981a, "320", "17");
            default:
                throw new IllegalStateException("unknown decoder: ".concat(String.valueOf(c2981a)));
        }
    }

    /* renamed from: b */
    public final C3065s m16412b() {
        return this.f12727b;
    }

    /* renamed from: c */
    public final C2981a m16411c() {
        return this.f12726a;
    }

    /* renamed from: d */
    public abstract String mo16410d();
}
