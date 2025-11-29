package p063c.p118i.p195d.p207x.p208r.p209g.p210e;

import p063c.p118i.p195d.p199u.C2957a;

/* renamed from: c.i.d.x.r.g.e.j */
/* loaded from: classes.dex */
public abstract class AbstractC3031j {

    /* renamed from: a */
    private final C2957a f12698a;

    /* renamed from: b */
    private final C3041s f12699b;

    public AbstractC3031j(C2957a c2957a) {
        this.f12698a = c2957a;
        this.f12699b = new C3041s(c2957a);
    }

    /* renamed from: a */
    public static AbstractC3031j m15406a(C2957a c2957a) {
        if (c2957a.m15691g(1)) {
            return new C3028g(c2957a);
        }
        if (!c2957a.m15691g(2)) {
            return new C3032k(c2957a);
        }
        int m15373g = C3041s.m15373g(c2957a, 1, 4);
        if (m15373g == 4) {
            return new C3022a(c2957a);
        }
        if (m15373g == 5) {
            return new C3023b(c2957a);
        }
        int m15373g2 = C3041s.m15373g(c2957a, 1, 5);
        if (m15373g2 == 12) {
            return new C3024c(c2957a);
        }
        if (m15373g2 == 13) {
            return new C3025d(c2957a);
        }
        switch (C3041s.m15373g(c2957a, 1, 7)) {
            case 56:
                return new C3026e(c2957a, "310", "11");
            case 57:
                return new C3026e(c2957a, "320", "11");
            case 58:
                return new C3026e(c2957a, "310", "13");
            case 59:
                return new C3026e(c2957a, "320", "13");
            case 60:
                return new C3026e(c2957a, "310", "15");
            case 61:
                return new C3026e(c2957a, "320", "15");
            case 62:
                return new C3026e(c2957a, "310", "17");
            case 63:
                return new C3026e(c2957a, "320", "17");
            default:
                throw new IllegalStateException("unknown decoder: ".concat(String.valueOf(c2957a)));
        }
    }

    /* renamed from: b */
    public final C3041s m15405b() {
        return this.f12699b;
    }

    /* renamed from: c */
    public final C2957a m15404c() {
        return this.f12698a;
    }

    /* renamed from: d */
    public abstract String mo15403d();
}
