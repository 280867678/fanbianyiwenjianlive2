package p063c.p118i.p195d.p207x.p208r.p209g.p210e;

import p063c.p118i.p195d.C2919g;
import p063c.p118i.p195d.p199u.C2939a;
import p485tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: c.i.d.x.r.g.e.s */
/* loaded from: classes.dex */
public final class C3023s {

    /* renamed from: a */
    private final C2939a f12710a;

    /* renamed from: b */
    private final C3016m f12711b = new C3016m();

    /* renamed from: c */
    private final StringBuilder f12712c = new StringBuilder();

    public C3023s(C2939a c2939a) {
        this.f12710a = c2939a;
    }

    /* renamed from: b */
    private C3018n m14379b(int i) {
        char c;
        int mo10354f = mo10354f(i, 5);
        if (mo10354f == 15) {
            return new C3018n(i + 5, '$');
        }
        if (mo10354f >= 5 && mo10354f < 15) {
            return new C3018n(i + 5, (char) ((mo10354f + 48) - 5));
        }
        int mo10354f2 = mo10354f(i, 6);
        if (mo10354f2 >= 32 && mo10354f2 < 58) {
            return new C3018n(i + 6, (char) (mo10354f2 + 33));
        }
        switch (mo10354f2) {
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
                throw new IllegalStateException("Decoding invalid alphanumeric value: ".concat(String.valueOf(mo10354f2)));
        }
        return new C3018n(i + 6, c);
    }

    /* renamed from: d */
    private C3018n m14380d(int i) {
        char c;
        int mo10354f = mo10354f(i, 5);
        if (mo10354f == 15) {
            return new C3018n(i + 5, '$');
        }
        if (mo10354f >= 5 && mo10354f < 15) {
            return new C3018n(i + 5, (char) ((mo10354f + 48) - 5));
        }
        int mo10354f2 = mo10354f(i, 7);
        if (mo10354f2 >= 64 && mo10354f2 < 90) {
            return new C3018n(i + 7, (char) (mo10354f2 + 1));
        }
        if (mo10354f2 >= 90 && mo10354f2 < 116) {
            return new C3018n(i + 7, (char) (mo10354f2 + 7));
        }
        switch (mo10354f(i, 8)) {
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
            case IjkMediaMeta.f31227x603ddd05 /* 244 */:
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
                throw C2919g.m13951a();
        }
        return new C3018n(i + 8, c);
    }

    /* renamed from: e */
    private C3020p m14381e(int i) {
        int i2 = i + 7;
        if (i2 > this.f12710a.mo10177k()) {
            int mo10354f = mo10354f(i, 4);
            return mo10354f == 0 ? new C3020p(this.f12710a.mo10177k(), 10, 10) : new C3020p(this.f12710a.mo10177k(), mo10354f - 1, 10);
        }
        int mo10354f2 = mo10354f(i, 7) - 8;
        return new C3020p(i2, mo10354f2 / 11, mo10354f2 % 11);
    }

    /* renamed from: g */
    public static int m14382g(C2939a c2939a, int i, int i2) {
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            if (c2939a.mo10172g(i + i4)) {
                i3 |= 1 << ((i2 - i4) - 1);
            }
        }
        return i3;
    }

    /* renamed from: h */
    private boolean m14383h(int i) {
        int i2 = i + 3;
        if (i2 > this.f12710a.mo10177k()) {
            return false;
        }
        while (i < i2) {
            if (this.f12710a.mo10172g(i)) {
                return false;
            }
            i++;
        }
        return true;
    }

    /* renamed from: i */
    private boolean m14384i(int i) {
        int i2;
        if (i + 1 > this.f12710a.mo10177k()) {
            return false;
        }
        for (int i3 = 0; i3 < 5 && (i2 = i3 + i) < this.f12710a.mo10177k(); i3++) {
            if (i3 == 2) {
                if (!this.f12710a.mo10172g(i + 2)) {
                    return false;
                }
            } else if (this.f12710a.mo10172g(i2)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: j */
    private boolean m14385j(int i) {
        int i2;
        if (i + 1 > this.f12710a.mo10177k()) {
            return false;
        }
        for (int i3 = 0; i3 < 4 && (i2 = i3 + i) < this.f12710a.mo10177k(); i3++) {
            if (this.f12710a.mo10172g(i2)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: k */
    private boolean m14386k(int i) {
        int mo10354f;
        if (i + 5 > this.f12710a.mo10177k()) {
            return false;
        }
        int mo10354f2 = mo10354f(i, 5);
        if (mo10354f2 >= 5 && mo10354f2 < 16) {
            return true;
        }
        return i + 6 <= this.f12710a.mo10177k() && (mo10354f = mo10354f(i, 6)) >= 16 && mo10354f < 63;
    }

    /* renamed from: l */
    private boolean m14387l(int i) {
        int mo10354f;
        if (i + 5 > this.f12710a.mo10177k()) {
            return false;
        }
        int mo10354f2 = mo10354f(i, 5);
        if (mo10354f2 >= 5 && mo10354f2 < 16) {
            return true;
        }
        if (i + 7 > this.f12710a.mo10177k()) {
            return false;
        }
        int mo10354f3 = mo10354f(i, 7);
        if (mo10354f3 >= 64 && mo10354f3 < 116) {
            return true;
        }
        return i + 8 <= this.f12710a.mo10177k() && (mo10354f = mo10354f(i, 8)) >= 232 && mo10354f < 253;
    }

    /* renamed from: m */
    private boolean m14388m(int i) {
        if (i + 7 > this.f12710a.mo10177k()) {
            return i + 4 <= this.f12710a.mo10177k();
        }
        int i2 = i;
        while (true) {
            int i3 = i + 3;
            if (i2 >= i3) {
                return this.f12710a.mo10172g(i3);
            }
            if (this.f12710a.mo10172g(i2)) {
                return true;
            }
            i2++;
        }
    }

    /* renamed from: n */
    private C3015l m14389n() {
        while (m14386k(this.f12711b.mo10334a())) {
            C3018n m14379b = m14379b(this.f12711b.mo10334a());
            this.f12711b.mo10341h(m14379b.mo10351a());
            if (m14379b.mo10343c()) {
                return new C3015l(new C3019o(this.f12711b.mo10334a(), this.f12712c.toString()), true);
            }
            this.f12712c.append(m14379b.mo10342b());
        }
        if (m14383h(this.f12711b.mo10334a())) {
            this.f12711b.mo10335b(3);
            this.f12711b.mo10340g();
        } else if (m14384i(this.f12711b.mo10334a())) {
            if (this.f12711b.mo10334a() + 5 < this.f12710a.mo10177k()) {
                this.f12711b.mo10335b(5);
            } else {
                this.f12711b.mo10341h(this.f12710a.mo10177k());
            }
            this.f12711b.mo10339f();
        }
        return new C3015l(false);
    }

    /* renamed from: o */
    private C3019o m14390o() {
        C3015l m14389n;
        boolean mo10333b;
        do {
            int mo10334a = this.f12711b.mo10334a();
            m14389n = this.f12711b.mo10336c() ? m14389n() : this.f12711b.mo10337d() ? m14391p() : m14392q();
            mo10333b = m14389n.mo10333b();
            if (!(mo10334a != this.f12711b.mo10334a()) && !mo10333b) {
                break;
            }
        } while (!mo10333b);
        return m14389n.mo10332a();
    }

    /* renamed from: p */
    private C3015l m14391p() {
        while (m14387l(this.f12711b.mo10334a())) {
            C3018n m14380d = m14380d(this.f12711b.mo10334a());
            this.f12711b.mo10341h(m14380d.mo10351a());
            if (m14380d.mo10343c()) {
                return new C3015l(new C3019o(this.f12711b.mo10334a(), this.f12712c.toString()), true);
            }
            this.f12712c.append(m14380d.mo10342b());
        }
        if (m14383h(this.f12711b.mo10334a())) {
            this.f12711b.mo10335b(3);
            this.f12711b.mo10340g();
        } else if (m14384i(this.f12711b.mo10334a())) {
            if (this.f12711b.mo10334a() + 5 < this.f12710a.mo10177k()) {
                this.f12711b.mo10335b(5);
            } else {
                this.f12711b.mo10341h(this.f12710a.mo10177k());
            }
            this.f12711b.mo10338e();
        }
        return new C3015l(false);
    }

    /* renamed from: q */
    private C3015l m14392q() {
        while (m14388m(this.f12711b.mo10334a())) {
            C3020p m14381e = m14381e(this.f12711b.mo10334a());
            this.f12711b.mo10341h(m14381e.mo10351a());
            if (m14381e.mo10349d()) {
                return new C3015l(m14381e.mo10350e() ? new C3019o(this.f12711b.mo10334a(), this.f12712c.toString()) : new C3019o(this.f12711b.mo10334a(), this.f12712c.toString(), m14381e.mo10348c()), true);
            }
            this.f12712c.append(m14381e.mo10347b());
            if (m14381e.mo10350e()) {
                return new C3015l(new C3019o(this.f12711b.mo10334a(), this.f12712c.toString()), true);
            }
            this.f12712c.append(m14381e.mo10348c());
        }
        if (m14385j(this.f12711b.mo10334a())) {
            this.f12711b.mo10338e();
            this.f12711b.mo10335b(4);
        }
        return new C3015l(false);
    }

    /* renamed from: a */
    public String mo10352a(StringBuilder sb, int i) {
        String str = null;
        while (true) {
            C3019o mo10353c = mo10353c(i, str);
            String m14376a = C3022r.m14376a(mo10353c.mo10344b());
            if (m14376a != null) {
                sb.append(m14376a);
            }
            String valueOf = mo10353c.mo10346d() ? String.valueOf(mo10353c.mo10345c()) : null;
            if (i != mo10353c.mo10351a()) {
                i = mo10353c.mo10351a();
                str = valueOf;
            } else {
                return sb.toString();
            }
        }
    }

    /* renamed from: c */
    public C3019o mo10353c(int i, String str) {
        this.f12712c.setLength(0);
        if (str != null) {
            this.f12712c.append(str);
        }
        this.f12711b.mo10341h(i);
        C3019o m14390o = m14390o();
        return (m14390o == null || !m14390o.mo10346d()) ? new C3019o(this.f12711b.mo10334a(), this.f12712c.toString()) : new C3019o(this.f12711b.mo10334a(), this.f12712c.toString(), m14390o.mo10345c());
    }

    /* renamed from: f */
    public int mo10354f(int i, int i2) {
        return m14382g(this.f12710a, i, i2);
    }
}
