package p448h;

import com.arialyy.aria.core.inf.IOptionConstant;
import java.io.Closeable;
import java.util.List;
import p423f.p427s.C7143l;
import p423f.p437x.p439c.C7234l;
import p448h.C7523v;
import p448h.p449i0.p453f.C7346c;
import p448h.p449i0.p454g.C7374e;

/* renamed from: h.e0 */
/* loaded from: classes2.dex */
public final class C7293e0 implements Closeable {

    /* renamed from: a */
    private C7283d f26531a;

    /* renamed from: b */
    private final C7281c0 f26532b;

    /* renamed from: c */
    private final EnumC7271b0 f26533c;

    /* renamed from: d */
    private final String f26534d;

    /* renamed from: e */
    private final int f26535e;

    /* renamed from: f */
    private final C7518u f26536f;

    /* renamed from: g */
    private final C7523v f26537g;

    /* renamed from: h */
    private final AbstractC7296f0 f26538h;

    /* renamed from: i */
    private final C7293e0 f26539i;

    /* renamed from: j */
    private final C7293e0 f26540j;

    /* renamed from: k */
    private final C7293e0 f26541k;

    /* renamed from: l */
    private final long f26542l;

    /* renamed from: m */
    private final long f26543m;

    /* renamed from: n */
    private final C7346c f26544n;

    /* renamed from: h.e0$a */
    /* loaded from: classes2.dex */
    public static class C7294a {

        /* renamed from: a */
        private C7281c0 f26545a;

        /* renamed from: b */
        private EnumC7271b0 f26546b;

        /* renamed from: c */
        private int f26547c;

        /* renamed from: d */
        private String f26548d;

        /* renamed from: e */
        private C7518u f26549e;

        /* renamed from: f */
        private C7523v.C7524a f26550f;

        /* renamed from: g */
        private AbstractC7296f0 f26551g;

        /* renamed from: h */
        private C7293e0 f26552h;

        /* renamed from: i */
        private C7293e0 f26553i;

        /* renamed from: j */
        private C7293e0 f26554j;

        /* renamed from: k */
        private long f26555k;

        /* renamed from: l */
        private long f26556l;

        /* renamed from: m */
        private C7346c f26557m;

        public C7294a() {
            this.f26547c = -1;
            this.f26550f = new C7523v.C7524a();
        }

        public C7294a(C7293e0 c7293e0) {
            C7234l.m30617e(c7293e0, "response");
            this.f26547c = -1;
            this.f26545a = c7293e0.mo25251Q();
            this.f26546b = c7293e0.mo25249O();
            this.f26547c = c7293e0.mo25238C();
            this.f26548d = c7293e0.mo25245K();
            this.f26549e = c7293e0.mo25240E();
            this.f26550f = c7293e0.mo25243I().mo25866d();
            this.f26551g = c7293e0.mo25253b();
            this.f26552h = c7293e0.mo25246L();
            this.f26553i = c7293e0.mo25256l();
            this.f26554j = c7293e0.mo25248N();
            this.f26555k = c7293e0.mo25252R();
            this.f26556l = c7293e0.mo25250P();
            this.f26557m = c7293e0.mo25239D();
        }

        /* renamed from: e */
        private final void m30910e(C7293e0 c7293e0) {
            if (c7293e0 != null) {
                if (!(c7293e0.mo25253b() == null)) {
                    throw new IllegalArgumentException("priorResponse.body != null".toString());
                }
            }
        }

        /* renamed from: f */
        private final void m30911f(String str, C7293e0 c7293e0) {
            if (c7293e0 != null) {
                boolean z = true;
                if (!(c7293e0.mo25253b() == null)) {
                    throw new IllegalArgumentException((str + ".body != null").toString());
                }
                if (!(c7293e0.mo25246L() == null)) {
                    throw new IllegalArgumentException((str + ".networkResponse != null").toString());
                }
                if (!(c7293e0.mo25256l() == null)) {
                    throw new IllegalArgumentException((str + ".cacheResponse != null").toString());
                }
                if (c7293e0.mo25248N() != null) {
                    z = false;
                }
                if (z) {
                    return;
                }
                throw new IllegalArgumentException((str + ".priorResponse != null").toString());
            }
        }

        /* renamed from: a */
        public C7294a mo25258a(String str, String str2) {
            C7234l.m30617e(str, "name");
            C7234l.m30617e(str2, "value");
            this.f26550f.mo25874a(str, str2);
            return this;
        }

        /* renamed from: b */
        public C7294a mo25259b(AbstractC7296f0 abstractC7296f0) {
            this.f26551g = abstractC7296f0;
            return this;
        }

        /* renamed from: c */
        public C7293e0 mo25260c() {
            int i = this.f26547c;
            if (!(i >= 0)) {
                throw new IllegalStateException(("code < 0: " + this.f26547c).toString());
            }
            C7281c0 c7281c0 = this.f26545a;
            if (c7281c0 == null) {
                throw new IllegalStateException("request == null".toString());
            }
            EnumC7271b0 enumC7271b0 = this.f26546b;
            if (enumC7271b0 == null) {
                throw new IllegalStateException("protocol == null".toString());
            }
            String str = this.f26548d;
            if (str == null) {
                throw new IllegalStateException("message == null".toString());
            }
            return new C7293e0(c7281c0, enumC7271b0, str, i, this.f26549e, this.f26550f.mo25879f(), this.f26551g, this.f26552h, this.f26553i, this.f26554j, this.f26555k, this.f26556l, this.f26557m);
        }

        /* renamed from: d */
        public C7294a mo25261d(C7293e0 c7293e0) {
            m30911f("cacheResponse", c7293e0);
            this.f26553i = c7293e0;
            return this;
        }

        /* renamed from: g */
        public C7294a mo25262g(int i) {
            this.f26547c = i;
            return this;
        }

        /* renamed from: h */
        public final int mo25263h() {
            return this.f26547c;
        }

        /* renamed from: i */
        public C7294a mo25264i(C7518u c7518u) {
            this.f26549e = c7518u;
            return this;
        }

        /* renamed from: j */
        public C7294a mo25265j(String str, String str2) {
            C7234l.m30617e(str, "name");
            C7234l.m30617e(str2, "value");
            this.f26550f.mo25883j(str, str2);
            return this;
        }

        /* renamed from: k */
        public C7294a mo25266k(C7523v c7523v) {
            C7234l.m30617e(c7523v, IOptionConstant.headers);
            this.f26550f = c7523v.mo25866d();
            return this;
        }

        /* renamed from: l */
        public final void mo25267l(C7346c c7346c) {
            C7234l.m30617e(c7346c, "deferredTrailers");
            this.f26557m = c7346c;
        }

        /* renamed from: m */
        public C7294a mo25268m(String str) {
            C7234l.m30617e(str, "message");
            this.f26548d = str;
            return this;
        }

        /* renamed from: n */
        public C7294a mo25269n(C7293e0 c7293e0) {
            m30911f("networkResponse", c7293e0);
            this.f26552h = c7293e0;
            return this;
        }

        /* renamed from: o */
        public C7294a mo25270o(C7293e0 c7293e0) {
            m30910e(c7293e0);
            this.f26554j = c7293e0;
            return this;
        }

        /* renamed from: p */
        public C7294a mo25271p(EnumC7271b0 enumC7271b0) {
            C7234l.m30617e(enumC7271b0, "protocol");
            this.f26546b = enumC7271b0;
            return this;
        }

        /* renamed from: q */
        public C7294a mo25272q(long j) {
            this.f26556l = j;
            return this;
        }

        /* renamed from: r */
        public C7294a mo25273r(String str) {
            C7234l.m30617e(str, "name");
            this.f26550f.mo25882i(str);
            return this;
        }

        /* renamed from: s */
        public C7294a mo25274s(C7281c0 c7281c0) {
            C7234l.m30617e(c7281c0, "request");
            this.f26545a = c7281c0;
            return this;
        }

        /* renamed from: t */
        public C7294a mo25275t(long j) {
            this.f26555k = j;
            return this;
        }
    }

    public C7293e0(C7281c0 c7281c0, EnumC7271b0 enumC7271b0, String str, int i, C7518u c7518u, C7523v c7523v, AbstractC7296f0 abstractC7296f0, C7293e0 c7293e0, C7293e0 c7293e02, C7293e0 c7293e03, long j, long j2, C7346c c7346c) {
        C7234l.m30617e(c7281c0, "request");
        C7234l.m30617e(enumC7271b0, "protocol");
        C7234l.m30617e(str, "message");
        C7234l.m30617e(c7523v, IOptionConstant.headers);
        this.f26532b = c7281c0;
        this.f26533c = enumC7271b0;
        this.f26534d = str;
        this.f26535e = i;
        this.f26536f = c7518u;
        this.f26537g = c7523v;
        this.f26538h = abstractC7296f0;
        this.f26539i = c7293e0;
        this.f26540j = c7293e02;
        this.f26541k = c7293e03;
        this.f26542l = j;
        this.f26543m = j2;
        this.f26544n = c7346c;
    }

    /* renamed from: H */
    public static /* synthetic */ String m30890H(C7293e0 c7293e0, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        return c7293e0.mo25242G(str, str2);
    }

    /* renamed from: B */
    public final List<C7306h> mo25237B() {
        String str;
        List<C7306h> m30485f;
        C7523v c7523v = this.f26537g;
        int i = this.f26535e;
        if (i == 401) {
            str = "WWW-Authenticate";
        } else if (i != 407) {
            m30485f = C7143l.m30485f();
            return m30485f;
        } else {
            str = "Proxy-Authenticate";
        }
        return C7374e.m31298a(c7523v, str);
    }

    /* renamed from: C */
    public final int mo25238C() {
        return this.f26535e;
    }

    /* renamed from: D */
    public final C7346c mo25239D() {
        return this.f26544n;
    }

    /* renamed from: E */
    public final C7518u mo25240E() {
        return this.f26536f;
    }

    /* renamed from: F */
    public final String mo25241F(String str) {
        return m30890H(this, str, null, 2, null);
    }

    /* renamed from: G */
    public final String mo25242G(String str, String str2) {
        C7234l.m30617e(str, "name");
        String mo25864b = this.f26537g.mo25864b(str);
        return mo25864b != null ? mo25864b : str2;
    }

    /* renamed from: I */
    public final C7523v mo25243I() {
        return this.f26537g;
    }

    /* renamed from: J */
    public final boolean mo25244J() {
        int i = this.f26535e;
        return 200 <= i && 299 >= i;
    }

    /* renamed from: K */
    public final String mo25245K() {
        return this.f26534d;
    }

    /* renamed from: L */
    public final C7293e0 mo25246L() {
        return this.f26539i;
    }

    /* renamed from: M */
    public final C7294a mo25247M() {
        return new C7294a(this);
    }

    /* renamed from: N */
    public final C7293e0 mo25248N() {
        return this.f26541k;
    }

    /* renamed from: O */
    public final EnumC7271b0 mo25249O() {
        return this.f26533c;
    }

    /* renamed from: P */
    public final long mo25250P() {
        return this.f26543m;
    }

    /* renamed from: Q */
    public final C7281c0 mo25251Q() {
        return this.f26532b;
    }

    /* renamed from: R */
    public final long mo25252R() {
        return this.f26542l;
    }

    /* renamed from: b */
    public final AbstractC7296f0 mo25253b() {
        return this.f26538h;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        AbstractC7296f0 abstractC7296f0 = this.f26538h;
        if (abstractC7296f0 != null) {
            abstractC7296f0.close();
            return;
        }
        throw new IllegalStateException("response is not eligible for a body and must not be closed".toString());
    }

    /* renamed from: d */
    public final C7283d mo25255d() {
        C7283d c7283d = this.f26531a;
        if (c7283d == null) {
            C7283d mo25219b = C7283d.f26500c.mo25219b(this.f26537g);
            this.f26531a = mo25219b;
            return mo25219b;
        }
        return c7283d;
    }

    /* renamed from: l */
    public final C7293e0 mo25256l() {
        return this.f26540j;
    }

    public String toString() {
        return "Response{protocol=" + this.f26533c + ", code=" + this.f26535e + ", message=" + this.f26534d + ", url=" + this.f26532b.mo25193k() + '}';
    }
}
