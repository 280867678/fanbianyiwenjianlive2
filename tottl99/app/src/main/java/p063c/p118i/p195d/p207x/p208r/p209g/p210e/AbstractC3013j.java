package p063c.p118i.p195d.p207x.p208r.p209g.p210e;

import p063c.p118i.p195d.p199u.C2939a;

/* renamed from: c.i.d.x.r.g.e.j */
/* loaded from: classes.dex */
public abstract class AbstractC3013j {

    /* renamed from: a */
    private final C2939a f12692a;

    /* renamed from: b */
    private final C3023s f12693b;

    public AbstractC3013j(C2939a c2939a) {
        this.f12692a = c2939a;
        this.f12693b = new C3023s(c2939a);
    }

    /* renamed from: a */
    public static AbstractC3013j m14351a(C2939a c2939a) {
        if (c2939a.mo10172g(1)) {
            return new C3010g(c2939a);
        }
        if (!c2939a.mo10172g(2)) {
            return new C3014k(c2939a);
        }
        int m14382g = C3023s.m14382g(c2939a, 1, 4);
        if (m14382g == 4) {
            return new C3004a(c2939a);
        }
        if (m14382g == 5) {
            return new C3005b(c2939a);
        }
        int m14382g2 = C3023s.m14382g(c2939a, 1, 5);
        if (m14382g2 == 12) {
            return new C3006c(c2939a);
        }
        if (m14382g2 == 13) {
            return new C3007d(c2939a);
        }
        switch (C3023s.m14382g(c2939a, 1, 7)) {
            case 56:
                return new C3008e(c2939a, "310", "11");
            case 57:
                return new C3008e(c2939a, "320", "11");
            case 58:
                return new C3008e(c2939a, "310", "13");
            case 59:
                return new C3008e(c2939a, "320", "13");
            case 60:
                return new C3008e(c2939a, "310", "15");
            case 61:
                return new C3008e(c2939a, "320", "15");
            case 62:
                return new C3008e(c2939a, "310", "17");
            case 63:
                return new C3008e(c2939a, "320", "17");
            default:
                throw new IllegalStateException("unknown decoder: ".concat(String.valueOf(c2939a)));
        }
    }

    /* renamed from: b */
    public final C3023s mo10330b() {
        return this.f12693b;
    }

    /* renamed from: c */
    public final C2939a mo10331c() {
        return this.f12692a;
    }

    /* renamed from: d */
    public abstract String mo10326d();
}
