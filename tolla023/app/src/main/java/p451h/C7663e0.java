package p451h;

import com.arialyy.aria.core.inf.IOptionConstant;
import java.io.Closeable;
import java.util.List;
import p426f.p430s.C7512l;
import p426f.p440x.p442c.C7603l;
import p451h.C7914v;
import p451h.p452k0.p456f.C7720c;
import p451h.p452k0.p457g.C7749e;

/* renamed from: h.e0 */
/* loaded from: classes2.dex */
public final class C7663e0 implements Closeable {

    /* renamed from: a */
    private C7653d f30139a;

    /* renamed from: b */
    private final C7651c0 f30140b;

    /* renamed from: c */
    private final EnumC7641b0 f30141c;

    /* renamed from: d */
    private final String f30142d;

    /* renamed from: e */
    private final int f30143e;

    /* renamed from: f */
    private final C7909u f30144f;

    /* renamed from: g */
    private final C7914v f30145g;

    /* renamed from: h */
    private final AbstractC7666f0 f30146h;

    /* renamed from: i */
    private final C7663e0 f30147i;

    /* renamed from: j */
    private final C7663e0 f30148j;

    /* renamed from: k */
    private final C7663e0 f30149k;

    /* renamed from: l */
    private final long f30150l;

    /* renamed from: m */
    private final long f30151m;

    /* renamed from: n */
    private final C7720c f30152n;

    /* renamed from: h.e0$a */
    /* loaded from: classes2.dex */
    public static class C7664a {

        /* renamed from: a */
        private C7651c0 f30153a;

        /* renamed from: b */
        private EnumC7641b0 f30154b;

        /* renamed from: c */
        private int f30155c;

        /* renamed from: d */
        private String f30156d;

        /* renamed from: e */
        private C7909u f30157e;

        /* renamed from: f */
        private C7914v.C7915a f30158f;

        /* renamed from: g */
        private AbstractC7666f0 f30159g;

        /* renamed from: h */
        private C7663e0 f30160h;

        /* renamed from: i */
        private C7663e0 f30161i;

        /* renamed from: j */
        private C7663e0 f30162j;

        /* renamed from: k */
        private long f30163k;

        /* renamed from: l */
        private long f30164l;

        /* renamed from: m */
        private C7720c f30165m;

        public C7664a() {
            this.f30155c = -1;
            this.f30158f = new C7914v.C7915a();
        }

        public C7664a(C7663e0 c7663e0) {
            C7603l.m1980e(c7663e0, "response");
            this.f30155c = -1;
            this.f30153a = c7663e0.m1717S();
            this.f30154b = c7663e0.m1719Q();
            this.f30155c = c7663e0.m1731E();
            this.f30156d = c7663e0.m1723M();
            this.f30157e = c7663e0.m1729G();
            this.f30158f = c7663e0.m1725K().m847d();
            this.f30159g = c7663e0.m1715b();
            this.f30160h = c7663e0.m1722N();
            this.f30161i = c7663e0.m1713n();
            this.f30162j = c7663e0.m1720P();
            this.f30163k = c7663e0.m1716T();
            this.f30164l = c7663e0.m1718R();
            this.f30165m = c7663e0.m1730F();
        }

        /* renamed from: e */
        private final void m1708e(C7663e0 c7663e0) {
            if (c7663e0 != null) {
                if (!(c7663e0.m1715b() == null)) {
                    throw new IllegalArgumentException("priorResponse.body != null".toString());
                }
            }
        }

        /* renamed from: f */
        private final void m1707f(String str, C7663e0 c7663e0) {
            if (c7663e0 != null) {
                boolean z = true;
                if (!(c7663e0.m1715b() == null)) {
                    throw new IllegalArgumentException((str + ".body != null").toString());
                }
                if (!(c7663e0.m1722N() == null)) {
                    throw new IllegalArgumentException((str + ".networkResponse != null").toString());
                }
                if (!(c7663e0.m1713n() == null)) {
                    throw new IllegalArgumentException((str + ".cacheResponse != null").toString());
                }
                if (c7663e0.m1720P() != null) {
                    z = false;
                }
                if (z) {
                    return;
                }
                throw new IllegalArgumentException((str + ".priorResponse != null").toString());
            }
        }

        /* renamed from: a */
        public C7664a m1712a(String str, String str2) {
            C7603l.m1980e(str, "name");
            C7603l.m1980e(str2, "value");
            this.f30158f.m843a(str, str2);
            return this;
        }

        /* renamed from: b */
        public C7664a m1711b(AbstractC7666f0 abstractC7666f0) {
            this.f30159g = abstractC7666f0;
            return this;
        }

        /* renamed from: c */
        public C7663e0 m1710c() {
            int i = this.f30155c;
            if (!(i >= 0)) {
                throw new IllegalStateException(("code < 0: " + this.f30155c).toString());
            }
            C7651c0 c7651c0 = this.f30153a;
            if (c7651c0 == null) {
                throw new IllegalStateException("request == null".toString());
            }
            EnumC7641b0 enumC7641b0 = this.f30154b;
            if (enumC7641b0 == null) {
                throw new IllegalStateException("protocol == null".toString());
            }
            String str = this.f30156d;
            if (str == null) {
                throw new IllegalStateException("message == null".toString());
            }
            return new C7663e0(c7651c0, enumC7641b0, str, i, this.f30157e, this.f30158f.m838f(), this.f30159g, this.f30160h, this.f30161i, this.f30162j, this.f30163k, this.f30164l, this.f30165m);
        }

        /* renamed from: d */
        public C7664a m1709d(C7663e0 c7663e0) {
            m1707f("cacheResponse", c7663e0);
            this.f30161i = c7663e0;
            return this;
        }

        /* renamed from: g */
        public C7664a m1706g(int i) {
            this.f30155c = i;
            return this;
        }

        /* renamed from: h */
        public final int m1705h() {
            return this.f30155c;
        }

        /* renamed from: i */
        public C7664a m1704i(C7909u c7909u) {
            this.f30157e = c7909u;
            return this;
        }

        /* renamed from: j */
        public C7664a m1703j(String str, String str2) {
            C7603l.m1980e(str, "name");
            C7603l.m1980e(str2, "value");
            this.f30158f.m834j(str, str2);
            return this;
        }

        /* renamed from: k */
        public C7664a m1702k(C7914v c7914v) {
            C7603l.m1980e(c7914v, IOptionConstant.headers);
            this.f30158f = c7914v.m847d();
            return this;
        }

        /* renamed from: l */
        public final void m1701l(C7720c c7720c) {
            C7603l.m1980e(c7720c, "deferredTrailers");
            this.f30165m = c7720c;
        }

        /* renamed from: m */
        public C7664a m1700m(String str) {
            C7603l.m1980e(str, "message");
            this.f30156d = str;
            return this;
        }

        /* renamed from: n */
        public C7664a m1699n(C7663e0 c7663e0) {
            m1707f("networkResponse", c7663e0);
            this.f30160h = c7663e0;
            return this;
        }

        /* renamed from: o */
        public C7664a m1698o(C7663e0 c7663e0) {
            m1708e(c7663e0);
            this.f30162j = c7663e0;
            return this;
        }

        /* renamed from: p */
        public C7664a m1697p(EnumC7641b0 enumC7641b0) {
            C7603l.m1980e(enumC7641b0, "protocol");
            this.f30154b = enumC7641b0;
            return this;
        }

        /* renamed from: q */
        public C7664a m1696q(long j) {
            this.f30164l = j;
            return this;
        }

        /* renamed from: r */
        public C7664a m1695r(String str) {
            C7603l.m1980e(str, "name");
            this.f30158f.m835i(str);
            return this;
        }

        /* renamed from: s */
        public C7664a m1694s(C7651c0 c7651c0) {
            C7603l.m1980e(c7651c0, "request");
            this.f30153a = c7651c0;
            return this;
        }

        /* renamed from: t */
        public C7664a m1693t(long j) {
            this.f30163k = j;
            return this;
        }
    }

    public C7663e0(C7651c0 c7651c0, EnumC7641b0 enumC7641b0, String str, int i, C7909u c7909u, C7914v c7914v, AbstractC7666f0 abstractC7666f0, C7663e0 c7663e0, C7663e0 c7663e02, C7663e0 c7663e03, long j, long j2, C7720c c7720c) {
        C7603l.m1980e(c7651c0, "request");
        C7603l.m1980e(enumC7641b0, "protocol");
        C7603l.m1980e(str, "message");
        C7603l.m1980e(c7914v, IOptionConstant.headers);
        this.f30140b = c7651c0;
        this.f30141c = enumC7641b0;
        this.f30142d = str;
        this.f30143e = i;
        this.f30144f = c7909u;
        this.f30145g = c7914v;
        this.f30146h = abstractC7666f0;
        this.f30147i = c7663e0;
        this.f30148j = c7663e02;
        this.f30149k = c7663e03;
        this.f30150l = j;
        this.f30151m = j2;
        this.f30152n = c7720c;
    }

    /* renamed from: J */
    public static /* synthetic */ String m1726J(C7663e0 c7663e0, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        return c7663e0.m1727I(str, str2);
    }

    /* renamed from: D */
    public final List<C7676h> m1732D() {
        String str;
        List<C7676h> m2100g;
        C7914v c7914v = this.f30145g;
        int i = this.f30143e;
        if (i == 401) {
            str = "WWW-Authenticate";
        } else if (i != 407) {
            m2100g = C7512l.m2100g();
            return m2100g;
        } else {
            str = "Proxy-Authenticate";
        }
        return C7749e.m1343a(c7914v, str);
    }

    /* renamed from: E */
    public final int m1731E() {
        return this.f30143e;
    }

    /* renamed from: F */
    public final C7720c m1730F() {
        return this.f30152n;
    }

    /* renamed from: G */
    public final C7909u m1729G() {
        return this.f30144f;
    }

    /* renamed from: H */
    public final String m1728H(String str) {
        return m1726J(this, str, null, 2, null);
    }

    /* renamed from: I */
    public final String m1727I(String str, String str2) {
        C7603l.m1980e(str, "name");
        String m849b = this.f30145g.m849b(str);
        return m849b != null ? m849b : str2;
    }

    /* renamed from: K */
    public final C7914v m1725K() {
        return this.f30145g;
    }

    /* renamed from: L */
    public final boolean m1724L() {
        int i = this.f30143e;
        return 200 <= i && 299 >= i;
    }

    /* renamed from: M */
    public final String m1723M() {
        return this.f30142d;
    }

    /* renamed from: N */
    public final C7663e0 m1722N() {
        return this.f30147i;
    }

    /* renamed from: O */
    public final C7664a m1721O() {
        return new C7664a(this);
    }

    /* renamed from: P */
    public final C7663e0 m1720P() {
        return this.f30149k;
    }

    /* renamed from: Q */
    public final EnumC7641b0 m1719Q() {
        return this.f30141c;
    }

    /* renamed from: R */
    public final long m1718R() {
        return this.f30151m;
    }

    /* renamed from: S */
    public final C7651c0 m1717S() {
        return this.f30140b;
    }

    /* renamed from: T */
    public final long m1716T() {
        return this.f30150l;
    }

    /* renamed from: b */
    public final AbstractC7666f0 m1715b() {
        return this.f30146h;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        AbstractC7666f0 abstractC7666f0 = this.f30146h;
        if (abstractC7666f0 != null) {
            abstractC7666f0.close();
            return;
        }
        throw new IllegalStateException("response is not eligible for a body and must not be closed".toString());
    }

    /* renamed from: d */
    public final C7653d m1714d() {
        C7653d c7653d = this.f30139a;
        if (c7653d == null) {
            C7653d m1751b = C7653d.f30108c.m1751b(this.f30145g);
            this.f30139a = m1751b;
            return m1751b;
        }
        return c7653d;
    }

    /* renamed from: n */
    public final C7663e0 m1713n() {
        return this.f30148j;
    }

    public String toString() {
        return "Response{protocol=" + this.f30141c + ", code=" + this.f30143e + ", message=" + this.f30142d + ", url=" + this.f30140b.m1777k() + '}';
    }
}
