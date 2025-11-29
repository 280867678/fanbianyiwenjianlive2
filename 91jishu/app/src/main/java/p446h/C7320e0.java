package p446h;

import com.arialyy.aria.core.inf.IOptionConstant;
import java.io.Closeable;
import java.util.List;
import p421f.p425s.C7170l;
import p421f.p435x.p437c.C7261l;
import p446h.C7550v;
import p446h.p447i0.p451f.C7373c;
import p446h.p447i0.p452g.C7401e;

/* renamed from: h.e0 */
/* loaded from: classes2.dex */
public final class C7320e0 implements Closeable {

    /* renamed from: a */
    private C7310d f29380a;

    /* renamed from: b */
    private final C7308c0 f29381b;

    /* renamed from: c */
    private final EnumC7298b0 f29382c;

    /* renamed from: d */
    private final String f29383d;

    /* renamed from: e */
    private final int f29384e;

    /* renamed from: f */
    private final C7545u f29385f;

    /* renamed from: g */
    private final C7550v f29386g;

    /* renamed from: h */
    private final AbstractC7323f0 f29387h;

    /* renamed from: i */
    private final C7320e0 f29388i;

    /* renamed from: j */
    private final C7320e0 f29389j;

    /* renamed from: k */
    private final C7320e0 f29390k;

    /* renamed from: l */
    private final long f29391l;

    /* renamed from: m */
    private final long f29392m;

    /* renamed from: n */
    private final C7373c f29393n;

    /* renamed from: h.e0$a */
    /* loaded from: classes2.dex */
    public static class C7321a {

        /* renamed from: a */
        private C7308c0 f29394a;

        /* renamed from: b */
        private EnumC7298b0 f29395b;

        /* renamed from: c */
        private int f29396c;

        /* renamed from: d */
        private String f29397d;

        /* renamed from: e */
        private C7545u f29398e;

        /* renamed from: f */
        private C7550v.C7551a f29399f;

        /* renamed from: g */
        private AbstractC7323f0 f29400g;

        /* renamed from: h */
        private C7320e0 f29401h;

        /* renamed from: i */
        private C7320e0 f29402i;

        /* renamed from: j */
        private C7320e0 f29403j;

        /* renamed from: k */
        private long f29404k;

        /* renamed from: l */
        private long f29405l;

        /* renamed from: m */
        private C7373c f29406m;

        public C7321a() {
            this.f29396c = -1;
            this.f29399f = new C7550v.C7551a();
        }

        public C7321a(C7320e0 c7320e0) {
            C7261l.m1863e(c7320e0, "response");
            this.f29396c = -1;
            this.f29394a = c7320e0.m1606Q();
            this.f29395b = c7320e0.m1608O();
            this.f29396c = c7320e0.m1620C();
            this.f29397d = c7320e0.m1612K();
            this.f29398e = c7320e0.m1618E();
            this.f29399f = c7320e0.m1614I().m799d();
            this.f29400g = c7320e0.m1604b();
            this.f29401h = c7320e0.m1611L();
            this.f29402i = c7320e0.m1602l();
            this.f29403j = c7320e0.m1609N();
            this.f29404k = c7320e0.m1605R();
            this.f29405l = c7320e0.m1607P();
            this.f29406m = c7320e0.m1619D();
        }

        /* renamed from: e */
        private final void m1597e(C7320e0 c7320e0) {
            if (c7320e0 != null) {
                if (!(c7320e0.m1604b() == null)) {
                    throw new IllegalArgumentException("priorResponse.body != null".toString());
                }
            }
        }

        /* renamed from: f */
        private final void m1596f(String str, C7320e0 c7320e0) {
            if (c7320e0 != null) {
                boolean z = true;
                if (!(c7320e0.m1604b() == null)) {
                    throw new IllegalArgumentException((str + ".body != null").toString());
                }
                if (!(c7320e0.m1611L() == null)) {
                    throw new IllegalArgumentException((str + ".networkResponse != null").toString());
                }
                if (!(c7320e0.m1602l() == null)) {
                    throw new IllegalArgumentException((str + ".cacheResponse != null").toString());
                }
                if (c7320e0.m1609N() != null) {
                    z = false;
                }
                if (z) {
                    return;
                }
                throw new IllegalArgumentException((str + ".priorResponse != null").toString());
            }
        }

        /* renamed from: a */
        public C7321a m1601a(String str, String str2) {
            C7261l.m1863e(str, "name");
            C7261l.m1863e(str2, "value");
            this.f29399f.m795a(str, str2);
            return this;
        }

        /* renamed from: b */
        public C7321a m1600b(AbstractC7323f0 abstractC7323f0) {
            this.f29400g = abstractC7323f0;
            return this;
        }

        /* renamed from: c */
        public C7320e0 m1599c() {
            int i = this.f29396c;
            if (!(i >= 0)) {
                throw new IllegalStateException(("code < 0: " + this.f29396c).toString());
            }
            C7308c0 c7308c0 = this.f29394a;
            if (c7308c0 == null) {
                throw new IllegalStateException("request == null".toString());
            }
            EnumC7298b0 enumC7298b0 = this.f29395b;
            if (enumC7298b0 == null) {
                throw new IllegalStateException("protocol == null".toString());
            }
            String str = this.f29397d;
            if (str == null) {
                throw new IllegalStateException("message == null".toString());
            }
            return new C7320e0(c7308c0, enumC7298b0, str, i, this.f29398e, this.f29399f.m790f(), this.f29400g, this.f29401h, this.f29402i, this.f29403j, this.f29404k, this.f29405l, this.f29406m);
        }

        /* renamed from: d */
        public C7321a m1598d(C7320e0 c7320e0) {
            m1596f("cacheResponse", c7320e0);
            this.f29402i = c7320e0;
            return this;
        }

        /* renamed from: g */
        public C7321a m1595g(int i) {
            this.f29396c = i;
            return this;
        }

        /* renamed from: h */
        public final int m1594h() {
            return this.f29396c;
        }

        /* renamed from: i */
        public C7321a m1593i(C7545u c7545u) {
            this.f29398e = c7545u;
            return this;
        }

        /* renamed from: j */
        public C7321a m1592j(String str, String str2) {
            C7261l.m1863e(str, "name");
            C7261l.m1863e(str2, "value");
            this.f29399f.m786j(str, str2);
            return this;
        }

        /* renamed from: k */
        public C7321a m1591k(C7550v c7550v) {
            C7261l.m1863e(c7550v, IOptionConstant.headers);
            this.f29399f = c7550v.m799d();
            return this;
        }

        /* renamed from: l */
        public final void m1590l(C7373c c7373c) {
            C7261l.m1863e(c7373c, "deferredTrailers");
            this.f29406m = c7373c;
        }

        /* renamed from: m */
        public C7321a m1589m(String str) {
            C7261l.m1863e(str, "message");
            this.f29397d = str;
            return this;
        }

        /* renamed from: n */
        public C7321a m1588n(C7320e0 c7320e0) {
            m1596f("networkResponse", c7320e0);
            this.f29401h = c7320e0;
            return this;
        }

        /* renamed from: o */
        public C7321a m1587o(C7320e0 c7320e0) {
            m1597e(c7320e0);
            this.f29403j = c7320e0;
            return this;
        }

        /* renamed from: p */
        public C7321a m1586p(EnumC7298b0 enumC7298b0) {
            C7261l.m1863e(enumC7298b0, "protocol");
            this.f29395b = enumC7298b0;
            return this;
        }

        /* renamed from: q */
        public C7321a m1585q(long j) {
            this.f29405l = j;
            return this;
        }

        /* renamed from: r */
        public C7321a m1584r(String str) {
            C7261l.m1863e(str, "name");
            this.f29399f.m787i(str);
            return this;
        }

        /* renamed from: s */
        public C7321a m1583s(C7308c0 c7308c0) {
            C7261l.m1863e(c7308c0, "request");
            this.f29394a = c7308c0;
            return this;
        }

        /* renamed from: t */
        public C7321a m1582t(long j) {
            this.f29404k = j;
            return this;
        }
    }

    public C7320e0(C7308c0 c7308c0, EnumC7298b0 enumC7298b0, String str, int i, C7545u c7545u, C7550v c7550v, AbstractC7323f0 abstractC7323f0, C7320e0 c7320e0, C7320e0 c7320e02, C7320e0 c7320e03, long j, long j2, C7373c c7373c) {
        C7261l.m1863e(c7308c0, "request");
        C7261l.m1863e(enumC7298b0, "protocol");
        C7261l.m1863e(str, "message");
        C7261l.m1863e(c7550v, IOptionConstant.headers);
        this.f29381b = c7308c0;
        this.f29382c = enumC7298b0;
        this.f29383d = str;
        this.f29384e = i;
        this.f29385f = c7545u;
        this.f29386g = c7550v;
        this.f29387h = abstractC7323f0;
        this.f29388i = c7320e0;
        this.f29389j = c7320e02;
        this.f29390k = c7320e03;
        this.f29391l = j;
        this.f29392m = j2;
        this.f29393n = c7373c;
    }

    /* renamed from: H */
    public static /* synthetic */ String m1615H(C7320e0 c7320e0, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        return c7320e0.m1616G(str, str2);
    }

    /* renamed from: B */
    public final List<C7333h> m1621B() {
        String str;
        List<C7333h> m1981f;
        C7550v c7550v = this.f29386g;
        int i = this.f29384e;
        if (i == 401) {
            str = "WWW-Authenticate";
        } else if (i != 407) {
            m1981f = C7170l.m1981f();
            return m1981f;
        } else {
            str = "Proxy-Authenticate";
        }
        return C7401e.m1244a(c7550v, str);
    }

    /* renamed from: C */
    public final int m1620C() {
        return this.f29384e;
    }

    /* renamed from: D */
    public final C7373c m1619D() {
        return this.f29393n;
    }

    /* renamed from: E */
    public final C7545u m1618E() {
        return this.f29385f;
    }

    /* renamed from: F */
    public final String m1617F(String str) {
        return m1615H(this, str, null, 2, null);
    }

    /* renamed from: G */
    public final String m1616G(String str, String str2) {
        C7261l.m1863e(str, "name");
        String m801b = this.f29386g.m801b(str);
        return m801b != null ? m801b : str2;
    }

    /* renamed from: I */
    public final C7550v m1614I() {
        return this.f29386g;
    }

    /* renamed from: J */
    public final boolean m1613J() {
        int i = this.f29384e;
        return 200 <= i && 299 >= i;
    }

    /* renamed from: K */
    public final String m1612K() {
        return this.f29383d;
    }

    /* renamed from: L */
    public final C7320e0 m1611L() {
        return this.f29388i;
    }

    /* renamed from: M */
    public final C7321a m1610M() {
        return new C7321a(this);
    }

    /* renamed from: N */
    public final C7320e0 m1609N() {
        return this.f29390k;
    }

    /* renamed from: O */
    public final EnumC7298b0 m1608O() {
        return this.f29382c;
    }

    /* renamed from: P */
    public final long m1607P() {
        return this.f29392m;
    }

    /* renamed from: Q */
    public final C7308c0 m1606Q() {
        return this.f29381b;
    }

    /* renamed from: R */
    public final long m1605R() {
        return this.f29391l;
    }

    /* renamed from: b */
    public final AbstractC7323f0 m1604b() {
        return this.f29387h;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        AbstractC7323f0 abstractC7323f0 = this.f29387h;
        if (abstractC7323f0 != null) {
            abstractC7323f0.close();
            return;
        }
        throw new IllegalStateException("response is not eligible for a body and must not be closed".toString());
    }

    /* renamed from: d */
    public final C7310d m1603d() {
        C7310d c7310d = this.f29380a;
        if (c7310d == null) {
            C7310d m1637b = C7310d.f29349c.m1637b(this.f29386g);
            this.f29380a = m1637b;
            return m1637b;
        }
        return c7310d;
    }

    /* renamed from: l */
    public final C7320e0 m1602l() {
        return this.f29389j;
    }

    public String toString() {
        return "Response{protocol=" + this.f29382c + ", code=" + this.f29384e + ", message=" + this.f29383d + ", url=" + this.f29381b.m1663k() + '}';
    }
}
