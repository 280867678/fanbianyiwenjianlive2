package p451h;

import com.arialyy.aria.core.inf.IOptionConstant;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p426f.C7477j;
import p426f.p429c0.C7464p;
import p426f.p430s.C7498c0;
import p426f.p430s.C7512l;
import p426f.p440x.p442c.C7603l;
import p451h.C7914v;
import p451h.p452k0.C7687b;
import p451h.p452k0.p457g.C7750f;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* renamed from: h.c0 */
/* loaded from: classes2.dex */
public final class C7651c0 {

    /* renamed from: a */
    private C7653d f30095a;

    /* renamed from: b */
    private final C7917w f30096b;

    /* renamed from: c */
    private final String f30097c;

    /* renamed from: d */
    private final C7914v f30098d;

    /* renamed from: e */
    private final AbstractC7656d0 f30099e;

    /* renamed from: f */
    private final Map<Class<?>, Object> f30100f;

    /* renamed from: h.c0$a */
    /* loaded from: classes2.dex */
    public static class C7652a {

        /* renamed from: a */
        private C7917w f30101a;

        /* renamed from: b */
        private String f30102b;

        /* renamed from: c */
        private C7914v.C7915a f30103c;

        /* renamed from: d */
        private AbstractC7656d0 f30104d;

        /* renamed from: e */
        private Map<Class<?>, Object> f30105e;

        public C7652a() {
            this.f30105e = new LinkedHashMap();
            this.f30102b = "GET";
            this.f30103c = new C7914v.C7915a();
        }

        public C7652a(C7651c0 c7651c0) {
            C7603l.m1980e(c7651c0, "request");
            this.f30105e = new LinkedHashMap();
            this.f30101a = c7651c0.m1777k();
            this.f30102b = c7651c0.m1780h();
            this.f30104d = c7651c0.m1787a();
            this.f30105e = c7651c0.m1785c().isEmpty() ? new LinkedHashMap<>() : C7498c0.m2174j(c7651c0.m1785c());
            this.f30103c = c7651c0.m1782f().m847d();
        }

        /* renamed from: a */
        public C7651c0 m1776a() {
            C7917w c7917w = this.f30101a;
            if (c7917w != null) {
                return new C7651c0(c7917w, this.f30102b, this.f30103c.m838f(), this.f30104d, C7687b.m1624R(this.f30105e));
            }
            throw new IllegalStateException("url == null".toString());
        }

        /* renamed from: b */
        public C7652a m1775b(C7653d c7653d) {
            C7603l.m1980e(c7653d, "cacheControl");
            String c7653d2 = c7653d.toString();
            return c7653d2.length() == 0 ? m1770g("Cache-Control") : m1774c("Cache-Control", c7653d2);
        }

        /* renamed from: c */
        public C7652a m1774c(String str, String str2) {
            C7603l.m1980e(str, "name");
            C7603l.m1980e(str2, "value");
            this.f30103c.m834j(str, str2);
            return this;
        }

        /* renamed from: d */
        public C7652a m1773d(C7914v c7914v) {
            C7603l.m1980e(c7914v, IOptionConstant.headers);
            this.f30103c = c7914v.m847d();
            return this;
        }

        /* renamed from: e */
        public C7652a m1772e(String str, AbstractC7656d0 abstractC7656d0) {
            C7603l.m1980e(str, "method");
            if (str.length() > 0) {
                if (abstractC7656d0 == null) {
                    if (!(true ^ C7750f.m1331e(str))) {
                        throw new IllegalArgumentException(("method " + str + " must have a request body.").toString());
                    }
                } else if (!C7750f.m1334b(str)) {
                    throw new IllegalArgumentException(("method " + str + " must not have a request body.").toString());
                }
                this.f30102b = str;
                this.f30104d = abstractC7656d0;
                return this;
            }
            throw new IllegalArgumentException("method.isEmpty() == true".toString());
        }

        /* renamed from: f */
        public C7652a m1771f(AbstractC7656d0 abstractC7656d0) {
            C7603l.m1980e(abstractC7656d0, "body");
            return m1772e("POST", abstractC7656d0);
        }

        /* renamed from: g */
        public C7652a m1770g(String str) {
            C7603l.m1980e(str, "name");
            this.f30103c.m835i(str);
            return this;
        }

        /* renamed from: h */
        public <T> C7652a m1769h(Class<? super T> cls, T t) {
            C7603l.m1980e(cls, "type");
            if (t == null) {
                this.f30105e.remove(cls);
            } else {
                if (this.f30105e.isEmpty()) {
                    this.f30105e = new LinkedHashMap();
                }
                Map<Class<?>, Object> map = this.f30105e;
                T cast = cls.cast(t);
                C7603l.m1982c(cast);
                map.put(cls, cast);
            }
            return this;
        }

        /* renamed from: i */
        public C7652a m1768i(String str) {
            boolean m2259y;
            boolean m2259y2;
            StringBuilder sb;
            int i;
            C7603l.m1980e(str, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
            m2259y = C7464p.m2259y(str, "ws:", true);
            if (!m2259y) {
                m2259y2 = C7464p.m2259y(str, "wss:", true);
                if (m2259y2) {
                    sb = new StringBuilder();
                    sb.append("https:");
                    i = 4;
                }
                return m1767j(C7917w.f31040b.m771d(str));
            }
            sb = new StringBuilder();
            sb.append("http:");
            i = 3;
            String substring = str.substring(i);
            C7603l.m1981d(substring, "(this as java.lang.String).substring(startIndex)");
            sb.append(substring);
            str = sb.toString();
            return m1767j(C7917w.f31040b.m771d(str));
        }

        /* renamed from: j */
        public C7652a m1767j(C7917w c7917w) {
            C7603l.m1980e(c7917w, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
            this.f30101a = c7917w;
            return this;
        }
    }

    public C7651c0(C7917w c7917w, String str, C7914v c7914v, AbstractC7656d0 abstractC7656d0, Map<Class<?>, ? extends Object> map) {
        C7603l.m1980e(c7917w, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
        C7603l.m1980e(str, "method");
        C7603l.m1980e(c7914v, IOptionConstant.headers);
        C7603l.m1980e(map, "tags");
        this.f30096b = c7917w;
        this.f30097c = str;
        this.f30098d = c7914v;
        this.f30099e = abstractC7656d0;
        this.f30100f = map;
    }

    /* renamed from: a */
    public final AbstractC7656d0 m1787a() {
        return this.f30099e;
    }

    /* renamed from: b */
    public final C7653d m1786b() {
        C7653d c7653d = this.f30095a;
        if (c7653d == null) {
            C7653d m1751b = C7653d.f30108c.m1751b(this.f30098d);
            this.f30095a = m1751b;
            return m1751b;
        }
        return c7653d;
    }

    /* renamed from: c */
    public final Map<Class<?>, Object> m1785c() {
        return this.f30100f;
    }

    /* renamed from: d */
    public final String m1784d(String str) {
        C7603l.m1980e(str, "name");
        return this.f30098d.m849b(str);
    }

    /* renamed from: e */
    public final List<String> m1783e(String str) {
        C7603l.m1980e(str, "name");
        return this.f30098d.m844g(str);
    }

    /* renamed from: f */
    public final C7914v m1782f() {
        return this.f30098d;
    }

    /* renamed from: g */
    public final boolean m1781g() {
        return this.f30096b.m817j();
    }

    /* renamed from: h */
    public final String m1780h() {
        return this.f30097c;
    }

    /* renamed from: i */
    public final C7652a m1779i() {
        return new C7652a(this);
    }

    /* renamed from: j */
    public final <T> T m1778j(Class<? extends T> cls) {
        C7603l.m1980e(cls, "type");
        return cls.cast(this.f30100f.get(cls));
    }

    /* renamed from: k */
    public final C7917w m1777k() {
        return this.f30096b;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Request{method=");
        sb.append(this.f30097c);
        sb.append(", url=");
        sb.append(this.f30096b);
        if (this.f30098d.size() != 0) {
            sb.append(", headers=[");
            int i = 0;
            for (C7477j<? extends String, ? extends String> c7477j : this.f30098d) {
                int i2 = i + 1;
                if (i < 0) {
                    C7512l.m2091p();
                }
                C7477j<? extends String, ? extends String> c7477j2 = c7477j;
                String m2204a = c7477j2.m2204a();
                String m2203b = c7477j2.m2203b();
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append(m2204a);
                sb.append(':');
                sb.append(m2203b);
                i = i2;
            }
            sb.append(']');
        }
        if (!this.f30100f.isEmpty()) {
            sb.append(", tags=");
            sb.append(this.f30100f);
        }
        sb.append('}');
        String sb2 = sb.toString();
        C7603l.m1981d(sb2, "StringBuilder().apply(builderAction).toString()");
        return sb2;
    }
}
