package p063c.p120j.p197d.p209x.p210r.p211g.p212e;

import p063c.p120j.p197d.C2961g;
import p063c.p120j.p197d.p201u.C2981a;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: c.j.d.x.r.g.e.s */
/* loaded from: classes.dex */
public final class C3065s {

    /* renamed from: a */
    private final C2981a f12744a;

    /* renamed from: b */
    private final C3058m f12745b = new C3058m();

    /* renamed from: c */
    private final StringBuilder f12746c = new StringBuilder();

    public C3065s(C2981a c2981a) {
        this.f12744a = c2981a;
    }

    /* renamed from: b */
    private C3060n m16385b(int i) {
        char c;
        int m16381f = m16381f(i, 5);
        if (m16381f == 15) {
            return new C3060n(i + 5, '$');
        }
        if (m16381f >= 5 && m16381f < 15) {
            return new C3060n(i + 5, (char) ((m16381f + 48) - 5));
        }
        int m16381f2 = m16381f(i, 6);
        if (m16381f2 >= 32 && m16381f2 < 58) {
            return new C3060n(i + 6, (char) (m16381f2 + 33));
        }
        switch (m16381f2) {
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
                throw new IllegalStateException("Decoding invalid alphanumeric value: ".concat(String.valueOf(m16381f2)));
        }
        return new C3060n(i + 6, c);
    }

    /* renamed from: d */
    private C3060n m16383d(int i) {
        char c;
        int m16381f = m16381f(i, 5);
        if (m16381f == 15) {
            return new C3060n(i + 5, '$');
        }
        if (m16381f >= 5 && m16381f < 15) {
            return new C3060n(i + 5, (char) ((m16381f + 48) - 5));
        }
        int m16381f2 = m16381f(i, 7);
        if (m16381f2 >= 64 && m16381f2 < 90) {
            return new C3060n(i + 7, (char) (m16381f2 + 1));
        }
        if (m16381f2 >= 90 && m16381f2 < 116) {
            return new C3060n(i + 7, (char) (m16381f2 + 7));
        }
        switch (m16381f(i, 8)) {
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
            case IjkMediaMeta.f32097x603ddd05 /* 244 */:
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
                throw C2961g.m16765a();
        }
        return new C3060n(i + 8, c);
    }

    /* renamed from: e */
    private C3062p m16382e(int i) {
        int i2 = i + 7;
        if (i2 > this.f12744a.m16694k()) {
            int m16381f = m16381f(i, 4);
            return m16381f == 0 ? new C3062p(this.f12744a.m16694k(), 10, 10) : new C3062p(this.f12744a.m16694k(), m16381f - 1, 10);
        }
        int m16381f2 = m16381f(i, 7) - 8;
        return new C3062p(i2, m16381f2 / 11, m16381f2 % 11);
    }

    /* renamed from: g */
    public static int m16380g(C2981a c2981a, int i, int i2) {
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            if (c2981a.m16698g(i + i4)) {
                i3 |= 1 << ((i2 - i4) - 1);
            }
        }
        return i3;
    }

    /* renamed from: h */
    private boolean m16379h(int i) {
        int i2 = i + 3;
        if (i2 > this.f12744a.m16694k()) {
            return false;
        }
        while (i < i2) {
            if (this.f12744a.m16698g(i)) {
                return false;
            }
            i++;
        }
        return true;
    }

    /* renamed from: i */
    private boolean m16378i(int i) {
        int i2;
        if (i + 1 > this.f12744a.m16694k()) {
            return false;
        }
        for (int i3 = 0; i3 < 5 && (i2 = i3 + i) < this.f12744a.m16694k(); i3++) {
            if (i3 == 2) {
                if (!this.f12744a.m16698g(i + 2)) {
                    return false;
                }
            } else if (this.f12744a.m16698g(i2)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: j */
    private boolean m16377j(int i) {
        int i2;
        if (i + 1 > this.f12744a.m16694k()) {
            return false;
        }
        for (int i3 = 0; i3 < 4 && (i2 = i3 + i) < this.f12744a.m16694k(); i3++) {
            if (this.f12744a.m16698g(i2)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: k */
    private boolean m16376k(int i) {
        int m16381f;
        if (i + 5 > this.f12744a.m16694k()) {
            return false;
        }
        int m16381f2 = m16381f(i, 5);
        if (m16381f2 >= 5 && m16381f2 < 16) {
            return true;
        }
        return i + 6 <= this.f12744a.m16694k() && (m16381f = m16381f(i, 6)) >= 16 && m16381f < 63;
    }

    /* renamed from: l */
    private boolean m16375l(int i) {
        int m16381f;
        if (i + 5 > this.f12744a.m16694k()) {
            return false;
        }
        int m16381f2 = m16381f(i, 5);
        if (m16381f2 >= 5 && m16381f2 < 16) {
            return true;
        }
        if (i + 7 > this.f12744a.m16694k()) {
            return false;
        }
        int m16381f3 = m16381f(i, 7);
        if (m16381f3 >= 64 && m16381f3 < 116) {
            return true;
        }
        return i + 8 <= this.f12744a.m16694k() && (m16381f = m16381f(i, 8)) >= 232 && m16381f < 253;
    }

    /* renamed from: m */
    private boolean m16374m(int i) {
        if (i + 7 > this.f12744a.m16694k()) {
            return i + 4 <= this.f12744a.m16694k();
        }
        int i2 = i;
        while (true) {
            int i3 = i + 3;
            if (i2 >= i3) {
                return this.f12744a.m16698g(i3);
            }
            if (this.f12744a.m16698g(i2)) {
                return true;
            }
            i2++;
        }
    }

    /* renamed from: n */
    private C3057l m16373n() {
        while (m16376k(this.f12745b.m16407a())) {
            C3060n m16385b = m16385b(this.f12745b.m16407a());
            this.f12745b.m16400h(m16385b.m16390a());
            if (m16385b.m16398c()) {
                return new C3057l(new C3061o(this.f12745b.m16407a(), this.f12746c.toString()), true);
            }
            this.f12746c.append(m16385b.m16399b());
        }
        if (m16379h(this.f12745b.m16407a())) {
            this.f12745b.m16406b(3);
            this.f12745b.m16401g();
        } else if (m16378i(this.f12745b.m16407a())) {
            if (this.f12745b.m16407a() + 5 < this.f12744a.m16694k()) {
                this.f12745b.m16406b(5);
            } else {
                this.f12745b.m16400h(this.f12744a.m16694k());
            }
            this.f12745b.m16402f();
        }
        return new C3057l(false);
    }

    /* renamed from: o */
    private C3061o m16372o() {
        C3057l m16373n;
        boolean m16408b;
        do {
            int m16407a = this.f12745b.m16407a();
            m16373n = this.f12745b.m16405c() ? m16373n() : this.f12745b.m16404d() ? m16371p() : m16370q();
            m16408b = m16373n.m16408b();
            if (!(m16407a != this.f12745b.m16407a()) && !m16408b) {
                break;
            }
        } while (!m16408b);
        return m16373n.m16409a();
    }

    /* renamed from: p */
    private C3057l m16371p() {
        while (m16375l(this.f12745b.m16407a())) {
            C3060n m16383d = m16383d(this.f12745b.m16407a());
            this.f12745b.m16400h(m16383d.m16390a());
            if (m16383d.m16398c()) {
                return new C3057l(new C3061o(this.f12745b.m16407a(), this.f12746c.toString()), true);
            }
            this.f12746c.append(m16383d.m16399b());
        }
        if (m16379h(this.f12745b.m16407a())) {
            this.f12745b.m16406b(3);
            this.f12745b.m16401g();
        } else if (m16378i(this.f12745b.m16407a())) {
            if (this.f12745b.m16407a() + 5 < this.f12744a.m16694k()) {
                this.f12745b.m16406b(5);
            } else {
                this.f12745b.m16400h(this.f12744a.m16694k());
            }
            this.f12745b.m16403e();
        }
        return new C3057l(false);
    }

    /* renamed from: q */
    private C3057l m16370q() {
        while (m16374m(this.f12745b.m16407a())) {
            C3062p m16382e = m16382e(this.f12745b.m16407a());
            this.f12745b.m16400h(m16382e.m16390a());
            if (m16382e.m16392d()) {
                return new C3057l(m16382e.m16391e() ? new C3061o(this.f12745b.m16407a(), this.f12746c.toString()) : new C3061o(this.f12745b.m16407a(), this.f12746c.toString(), m16382e.m16393c()), true);
            }
            this.f12746c.append(m16382e.m16394b());
            if (m16382e.m16391e()) {
                return new C3057l(new C3061o(this.f12745b.m16407a(), this.f12746c.toString()), true);
            }
            this.f12746c.append(m16382e.m16393c());
        }
        if (m16377j(this.f12745b.m16407a())) {
            this.f12745b.m16403e();
            this.f12745b.m16406b(4);
        }
        return new C3057l(false);
    }

    /* renamed from: a */
    public String m16386a(StringBuilder sb, int i) {
        String str = null;
        while (true) {
            C3061o m16384c = m16384c(i, str);
            String m16389a = C3064r.m16389a(m16384c.m16397b());
            if (m16389a != null) {
                sb.append(m16389a);
            }
            String valueOf = m16384c.m16395d() ? String.valueOf(m16384c.m16396c()) : null;
            if (i != m16384c.m16390a()) {
                i = m16384c.m16390a();
                str = valueOf;
            } else {
                return sb.toString();
            }
        }
    }

    /* renamed from: c */
    public C3061o m16384c(int i, String str) {
        this.f12746c.setLength(0);
        if (str != null) {
            this.f12746c.append(str);
        }
        this.f12745b.m16400h(i);
        C3061o m16372o = m16372o();
        return (m16372o == null || !m16372o.m16395d()) ? new C3061o(this.f12745b.m16407a(), this.f12746c.toString()) : new C3061o(this.f12745b.m16407a(), this.f12746c.toString(), m16372o.m16396c());
    }

    /* renamed from: f */
    public int m16381f(int i, int i2) {
        return m16380g(this.f12744a, i, i2);
    }
}
