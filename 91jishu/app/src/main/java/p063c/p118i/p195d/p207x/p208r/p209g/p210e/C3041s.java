package p063c.p118i.p195d.p207x.p208r.p209g.p210e;

import p063c.p118i.p195d.C2937g;
import p063c.p118i.p195d.p199u.C2957a;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: c.i.d.x.r.g.e.s */
/* loaded from: classes.dex */
public final class C3041s {

    /* renamed from: a */
    private final C2957a f12716a;

    /* renamed from: b */
    private final C3034m f12717b = new C3034m();

    /* renamed from: c */
    private final StringBuilder f12718c = new StringBuilder();

    public C3041s(C2957a c2957a) {
        this.f12716a = c2957a;
    }

    /* renamed from: b */
    private C3036n m15378b(int i) {
        char c;
        int m15374f = m15374f(i, 5);
        if (m15374f == 15) {
            return new C3036n(i + 5, '$');
        }
        if (m15374f >= 5 && m15374f < 15) {
            return new C3036n(i + 5, (char) ((m15374f + 48) - 5));
        }
        int m15374f2 = m15374f(i, 6);
        if (m15374f2 >= 32 && m15374f2 < 58) {
            return new C3036n(i + 6, (char) (m15374f2 + 33));
        }
        switch (m15374f2) {
            case 58:
                c = '*';
                break;
            case 59:
                c = ',';
                break;
            case 60:
                c = '-';
                break;
            case 61:
                c = '.';
                break;
            case 62:
                c = '/';
                break;
            default:
                throw new IllegalStateException("Decoding invalid alphanumeric value: ".concat(String.valueOf(m15374f2)));
        }
        return new C3036n(i + 6, c);
    }

    /* renamed from: d */
    private C3036n m15376d(int i) {
        char c;
        int m15374f = m15374f(i, 5);
        if (m15374f == 15) {
            return new C3036n(i + 5, '$');
        }
        if (m15374f >= 5 && m15374f < 15) {
            return new C3036n(i + 5, (char) ((m15374f + 48) - 5));
        }
        int m15374f2 = m15374f(i, 7);
        if (m15374f2 >= 64 && m15374f2 < 90) {
            return new C3036n(i + 7, (char) (m15374f2 + 1));
        }
        if (m15374f2 >= 90 && m15374f2 < 116) {
            return new C3036n(i + 7, (char) (m15374f2 + 7));
        }
        switch (m15374f(i, 8)) {
            case 232:
                c = '!';
                break;
            case 233:
                c = '\"';
                break;
            case 234:
                c = '%';
                break;
            case 235:
                c = '&';
                break;
            case 236:
                c = '\'';
                break;
            case 237:
                c = '(';
                break;
            case 238:
                c = ')';
                break;
            case 239:
                c = '*';
                break;
            case 240:
                c = '+';
                break;
            case 241:
                c = ',';
                break;
            case 242:
                c = '-';
                break;
            case 243:
                c = '.';
                break;
            case IjkMediaMeta.f31199x603ddd05 /* 244 */:
                c = '/';
                break;
            case 245:
                c = ':';
                break;
            case 246:
                c = ';';
                break;
            case 247:
                c = '<';
                break;
            case 248:
                c = '=';
                break;
            case 249:
                c = '>';
                break;
            case 250:
                c = '?';
                break;
            case 251:
                c = '_';
                break;
            case 252:
                c = ' ';
                break;
            default:
                throw C2937g.m15758a();
        }
        return new C3036n(i + 8, c);
    }

    /* renamed from: e */
    private C3038p m15375e(int i) {
        int i2 = i + 7;
        if (i2 > this.f12716a.m15687k()) {
            int m15374f = m15374f(i, 4);
            return m15374f == 0 ? new C3038p(this.f12716a.m15687k(), 10, 10) : new C3038p(this.f12716a.m15687k(), m15374f - 1, 10);
        }
        int m15374f2 = m15374f(i, 7) - 8;
        return new C3038p(i2, m15374f2 / 11, m15374f2 % 11);
    }

    /* renamed from: g */
    public static int m15373g(C2957a c2957a, int i, int i2) {
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            if (c2957a.m15691g(i + i4)) {
                i3 |= 1 << ((i2 - i4) - 1);
            }
        }
        return i3;
    }

    /* renamed from: h */
    private boolean m15372h(int i) {
        int i2 = i + 3;
        if (i2 > this.f12716a.m15687k()) {
            return false;
        }
        while (i < i2) {
            if (this.f12716a.m15691g(i)) {
                return false;
            }
            i++;
        }
        return true;
    }

    /* renamed from: i */
    private boolean m15371i(int i) {
        int i2;
        if (i + 1 > this.f12716a.m15687k()) {
            return false;
        }
        for (int i3 = 0; i3 < 5 && (i2 = i3 + i) < this.f12716a.m15687k(); i3++) {
            if (i3 == 2) {
                if (!this.f12716a.m15691g(i + 2)) {
                    return false;
                }
            } else if (this.f12716a.m15691g(i2)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: j */
    private boolean m15370j(int i) {
        int i2;
        if (i + 1 > this.f12716a.m15687k()) {
            return false;
        }
        for (int i3 = 0; i3 < 4 && (i2 = i3 + i) < this.f12716a.m15687k(); i3++) {
            if (this.f12716a.m15691g(i2)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: k */
    private boolean m15369k(int i) {
        int m15374f;
        if (i + 5 > this.f12716a.m15687k()) {
            return false;
        }
        int m15374f2 = m15374f(i, 5);
        if (m15374f2 >= 5 && m15374f2 < 16) {
            return true;
        }
        return i + 6 <= this.f12716a.m15687k() && (m15374f = m15374f(i, 6)) >= 16 && m15374f < 63;
    }

    /* renamed from: l */
    private boolean m15368l(int i) {
        int m15374f;
        if (i + 5 > this.f12716a.m15687k()) {
            return false;
        }
        int m15374f2 = m15374f(i, 5);
        if (m15374f2 >= 5 && m15374f2 < 16) {
            return true;
        }
        if (i + 7 > this.f12716a.m15687k()) {
            return false;
        }
        int m15374f3 = m15374f(i, 7);
        if (m15374f3 >= 64 && m15374f3 < 116) {
            return true;
        }
        return i + 8 <= this.f12716a.m15687k() && (m15374f = m15374f(i, 8)) >= 232 && m15374f < 253;
    }

    /* renamed from: m */
    private boolean m15367m(int i) {
        if (i + 7 > this.f12716a.m15687k()) {
            return i + 4 <= this.f12716a.m15687k();
        }
        int i2 = i;
        while (true) {
            int i3 = i + 3;
            if (i2 >= i3) {
                return this.f12716a.m15691g(i3);
            }
            if (this.f12716a.m15691g(i2)) {
                return true;
            }
            i2++;
        }
    }

    /* renamed from: n */
    private C3033l m15366n() {
        while (m15369k(this.f12717b.m15400a())) {
            C3036n m15378b = m15378b(this.f12717b.m15400a());
            this.f12717b.m15393h(m15378b.m15383a());
            if (m15378b.m15391c()) {
                return new C3033l(new C3037o(this.f12717b.m15400a(), this.f12718c.toString()), true);
            }
            this.f12718c.append(m15378b.m15392b());
        }
        if (m15372h(this.f12717b.m15400a())) {
            this.f12717b.m15399b(3);
            this.f12717b.m15394g();
        } else if (m15371i(this.f12717b.m15400a())) {
            if (this.f12717b.m15400a() + 5 < this.f12716a.m15687k()) {
                this.f12717b.m15399b(5);
            } else {
                this.f12717b.m15393h(this.f12716a.m15687k());
            }
            this.f12717b.m15395f();
        }
        return new C3033l(false);
    }

    /* renamed from: o */
    private C3037o m15365o() {
        C3033l m15366n;
        boolean m15401b;
        do {
            int m15400a = this.f12717b.m15400a();
            m15366n = this.f12717b.m15398c() ? m15366n() : this.f12717b.m15397d() ? m15364p() : m15363q();
            m15401b = m15366n.m15401b();
            if (!(m15400a != this.f12717b.m15400a()) && !m15401b) {
                break;
            }
        } while (!m15401b);
        return m15366n.m15402a();
    }

    /* renamed from: p */
    private C3033l m15364p() {
        while (m15368l(this.f12717b.m15400a())) {
            C3036n m15376d = m15376d(this.f12717b.m15400a());
            this.f12717b.m15393h(m15376d.m15383a());
            if (m15376d.m15391c()) {
                return new C3033l(new C3037o(this.f12717b.m15400a(), this.f12718c.toString()), true);
            }
            this.f12718c.append(m15376d.m15392b());
        }
        if (m15372h(this.f12717b.m15400a())) {
            this.f12717b.m15399b(3);
            this.f12717b.m15394g();
        } else if (m15371i(this.f12717b.m15400a())) {
            if (this.f12717b.m15400a() + 5 < this.f12716a.m15687k()) {
                this.f12717b.m15399b(5);
            } else {
                this.f12717b.m15393h(this.f12716a.m15687k());
            }
            this.f12717b.m15396e();
        }
        return new C3033l(false);
    }

    /* renamed from: q */
    private C3033l m15363q() {
        while (m15367m(this.f12717b.m15400a())) {
            C3038p m15375e = m15375e(this.f12717b.m15400a());
            this.f12717b.m15393h(m15375e.m15383a());
            if (m15375e.m15385d()) {
                return new C3033l(m15375e.m15384e() ? new C3037o(this.f12717b.m15400a(), this.f12718c.toString()) : new C3037o(this.f12717b.m15400a(), this.f12718c.toString(), m15375e.m15386c()), true);
            }
            this.f12718c.append(m15375e.m15387b());
            if (m15375e.m15384e()) {
                return new C3033l(new C3037o(this.f12717b.m15400a(), this.f12718c.toString()), true);
            }
            this.f12718c.append(m15375e.m15386c());
        }
        if (m15370j(this.f12717b.m15400a())) {
            this.f12717b.m15396e();
            this.f12717b.m15399b(4);
        }
        return new C3033l(false);
    }

    /* renamed from: a */
    public String m15379a(StringBuilder sb, int i) {
        String str = null;
        while (true) {
            C3037o m15377c = m15377c(i, str);
            String m15382a = C3040r.m15382a(m15377c.m15390b());
            if (m15382a != null) {
                sb.append(m15382a);
            }
            String valueOf = m15377c.m15388d() ? String.valueOf(m15377c.m15389c()) : null;
            if (i != m15377c.m15383a()) {
                i = m15377c.m15383a();
                str = valueOf;
            } else {
                return sb.toString();
            }
        }
    }

    /* renamed from: c */
    public C3037o m15377c(int i, String str) {
        this.f12718c.setLength(0);
        if (str != null) {
            this.f12718c.append(str);
        }
        this.f12717b.m15393h(i);
        C3037o m15365o = m15365o();
        return (m15365o == null || !m15365o.m15388d()) ? new C3037o(this.f12717b.m15400a(), this.f12718c.toString()) : new C3037o(this.f12717b.m15400a(), this.f12718c.toString(), m15365o.m15389c());
    }

    /* renamed from: f */
    public int m15374f(int i, int i2) {
        return m15373g(this.f12716a, i, i2);
    }
}
