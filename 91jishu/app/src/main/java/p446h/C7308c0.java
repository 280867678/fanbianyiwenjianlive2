package p446h;

import com.arialyy.aria.core.inf.IOptionConstant;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p421f.C7135j;
import p421f.p424c0.C7122p;
import p421f.p425s.C7156c0;
import p421f.p425s.C7170l;
import p421f.p435x.p437c.C7261l;
import p446h.C7550v;
import p446h.p447i0.C7340b;
import p446h.p447i0.p452g.C7402f;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* renamed from: h.c0 */
/* loaded from: classes2.dex */
public final class C7308c0 {

    /* renamed from: a */
    private C7310d f29336a;

    /* renamed from: b */
    private final C7553w f29337b;

    /* renamed from: c */
    private final String f29338c;

    /* renamed from: d */
    private final C7550v f29339d;

    /* renamed from: e */
    private final AbstractC7313d0 f29340e;

    /* renamed from: f */
    private final Map<Class<?>, Object> f29341f;

    /* renamed from: h.c0$a */
    /* loaded from: classes2.dex */
    public static class C7309a {

        /* renamed from: a */
        private C7553w f29342a;

        /* renamed from: b */
        private String f29343b;

        /* renamed from: c */
        private C7550v.C7551a f29344c;

        /* renamed from: d */
        private AbstractC7313d0 f29345d;

        /* renamed from: e */
        private Map<Class<?>, Object> f29346e;

        public C7309a() {
            this.f29346e = new LinkedHashMap();
            this.f29343b = "GET";
            this.f29344c = new C7550v.C7551a();
        }

        public C7309a(C7308c0 c7308c0) {
            C7261l.m1863e(c7308c0, "request");
            this.f29346e = new LinkedHashMap();
            this.f29342a = c7308c0.m1663k();
            this.f29343b = c7308c0.m1666h();
            this.f29345d = c7308c0.m1673a();
            this.f29346e = c7308c0.m1671c().isEmpty() ? new LinkedHashMap<>() : C7156c0.m2050j(c7308c0.m1671c());
            this.f29344c = c7308c0.m1668f().m799d();
        }

        /* renamed from: a */
        public C7308c0 m1662a() {
            C7553w c7553w = this.f29342a;
            if (c7553w != null) {
                return new C7308c0(c7553w, this.f29343b, this.f29344c.m790f(), this.f29345d, C7340b.m1522P(this.f29346e));
            }
            throw new IllegalStateException("url == null".toString());
        }

        /* renamed from: b */
        public C7309a m1661b(C7310d c7310d) {
            C7261l.m1863e(c7310d, "cacheControl");
            String c7310d2 = c7310d.toString();
            return c7310d2.length() == 0 ? m1656g("Cache-Control") : m1660c("Cache-Control", c7310d2);
        }

        /* renamed from: c */
        public C7309a m1660c(String str, String str2) {
            C7261l.m1863e(str, "name");
            C7261l.m1863e(str2, "value");
            this.f29344c.m786j(str, str2);
            return this;
        }

        /* renamed from: d */
        public C7309a m1659d(C7550v c7550v) {
            C7261l.m1863e(c7550v, IOptionConstant.headers);
            this.f29344c = c7550v.m799d();
            return this;
        }

        /* renamed from: e */
        public C7309a m1658e(String str, AbstractC7313d0 abstractC7313d0) {
            C7261l.m1863e(str, "method");
            if (str.length() > 0) {
                if (abstractC7313d0 == null) {
                    if (!(true ^ C7402f.m1232e(str))) {
                        throw new IllegalArgumentException(("method " + str + " must have a request body.").toString());
                    }
                } else if (!C7402f.m1235b(str)) {
                    throw new IllegalArgumentException(("method " + str + " must not have a request body.").toString());
                }
                this.f29343b = str;
                this.f29345d = abstractC7313d0;
                return this;
            }
            throw new IllegalArgumentException("method.isEmpty() == true".toString());
        }

        /* renamed from: f */
        public C7309a m1657f(AbstractC7313d0 abstractC7313d0) {
            C7261l.m1863e(abstractC7313d0, "body");
            return m1658e("POST", abstractC7313d0);
        }

        /* renamed from: g */
        public C7309a m1656g(String str) {
            C7261l.m1863e(str, "name");
            this.f29344c.m787i(str);
            return this;
        }

        /* renamed from: h */
        public <T> C7309a m1655h(Class<? super T> cls, T t) {
            C7261l.m1863e(cls, "type");
            if (t == null) {
                this.f29346e.remove(cls);
            } else {
                if (this.f29346e.isEmpty()) {
                    this.f29346e = new LinkedHashMap();
                }
                Map<Class<?>, Object> map = this.f29346e;
                T cast = cls.cast(t);
                C7261l.m1865c(cast);
                map.put(cls, cast);
            }
            return this;
        }

        /* renamed from: i */
        public C7309a m1654i(String str) {
            boolean m2134x;
            boolean m2134x2;
            StringBuilder sb;
            int i;
            C7261l.m1863e(str, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
            m2134x = C7122p.m2134x(str, "ws:", true);
            if (!m2134x) {
                m2134x2 = C7122p.m2134x(str, "wss:", true);
                if (m2134x2) {
                    sb = new StringBuilder();
                    sb.append("https:");
                    i = 4;
                }
                return m1653j(C7553w.f30178b.m723d(str));
            }
            sb = new StringBuilder();
            sb.append("http:");
            i = 3;
            String substring = str.substring(i);
            C7261l.m1864d(substring, "(this as java.lang.String).substring(startIndex)");
            sb.append(substring);
            str = sb.toString();
            return m1653j(C7553w.f30178b.m723d(str));
        }

        /* renamed from: j */
        public C7309a m1653j(C7553w c7553w) {
            C7261l.m1863e(c7553w, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
            this.f29342a = c7553w;
            return this;
        }
    }

    public C7308c0(C7553w c7553w, String str, C7550v c7550v, AbstractC7313d0 abstractC7313d0, Map<Class<?>, ? extends Object> map) {
        C7261l.m1863e(c7553w, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
        C7261l.m1863e(str, "method");
        C7261l.m1863e(c7550v, IOptionConstant.headers);
        C7261l.m1863e(map, "tags");
        this.f29337b = c7553w;
        this.f29338c = str;
        this.f29339d = c7550v;
        this.f29340e = abstractC7313d0;
        this.f29341f = map;
    }

    /* renamed from: a */
    public final AbstractC7313d0 m1673a() {
        return this.f29340e;
    }

    /* renamed from: b */
    public final C7310d m1672b() {
        C7310d c7310d = this.f29336a;
        if (c7310d == null) {
            C7310d m1637b = C7310d.f29349c.m1637b(this.f29339d);
            this.f29336a = m1637b;
            return m1637b;
        }
        return c7310d;
    }

    /* renamed from: c */
    public final Map<Class<?>, Object> m1671c() {
        return this.f29341f;
    }

    /* renamed from: d */
    public final String m1670d(String str) {
        C7261l.m1863e(str, "name");
        return this.f29339d.m801b(str);
    }

    /* renamed from: e */
    public final List<String> m1669e(String str) {
        C7261l.m1863e(str, "name");
        return this.f29339d.m796g(str);
    }

    /* renamed from: f */
    public final C7550v m1668f() {
        return this.f29339d;
    }

    /* renamed from: g */
    public final boolean m1667g() {
        return this.f29337b.m769j();
    }

    /* renamed from: h */
    public final String m1666h() {
        return this.f29338c;
    }

    /* renamed from: i */
    public final C7309a m1665i() {
        return new C7309a(this);
    }

    /* renamed from: j */
    public final <T> T m1664j(Class<? extends T> cls) {
        C7261l.m1863e(cls, "type");
        return cls.cast(this.f29341f.get(cls));
    }

    /* renamed from: k */
    public final C7553w m1663k() {
        return this.f29337b;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Request{method=");
        sb.append(this.f29338c);
        sb.append(", url=");
        sb.append(this.f29337b);
        if (this.f29339d.size() != 0) {
            sb.append(", headers=[");
            int i = 0;
            for (C7135j<? extends String, ? extends String> c7135j : this.f29339d) {
                int i2 = i + 1;
                if (i < 0) {
                    C7170l.m1972o();
                }
                C7135j<? extends String, ? extends String> c7135j2 = c7135j;
                String m2080a = c7135j2.m2080a();
                String m2079b = c7135j2.m2079b();
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append(m2080a);
                sb.append(':');
                sb.append(m2079b);
                i = i2;
            }
            sb.append(']');
        }
        if (!this.f29341f.isEmpty()) {
            sb.append(", tags=");
            sb.append(this.f29341f);
        }
        sb.append('}');
        String sb2 = sb.toString();
        C7261l.m1864d(sb2, "StringBuilder().apply(builderAction).toString()");
        return sb2;
    }
}
