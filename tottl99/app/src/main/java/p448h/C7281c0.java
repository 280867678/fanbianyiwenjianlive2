package p448h;

import com.arialyy.aria.core.inf.IOptionConstant;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p423f.C7108j;
import p423f.p426c0.C7095p;
import p423f.p427s.C7129c0;
import p423f.p427s.C7143l;
import p423f.p437x.p439c.C7234l;
import p448h.C7523v;
import p448h.p449i0.C7313b;
import p448h.p449i0.p454g.C7375f;
import p485tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* renamed from: h.c0 */
/* loaded from: classes2.dex */
public final class C7281c0 {

    /* renamed from: a */
    private C7283d f26487a;

    /* renamed from: b */
    private final C7526w f26488b;

    /* renamed from: c */
    private final String f26489c;

    /* renamed from: d */
    private final C7523v f26490d;

    /* renamed from: e */
    private final AbstractC7286d0 f26491e;

    /* renamed from: f */
    private final Map<Class<?>, Object> f26492f;

    /* renamed from: h.c0$a */
    /* loaded from: classes2.dex */
    public static class C7282a {

        /* renamed from: a */
        private C7526w f26493a;

        /* renamed from: b */
        private String f26494b;

        /* renamed from: c */
        private C7523v.C7524a f26495c;

        /* renamed from: d */
        private AbstractC7286d0 f26496d;

        /* renamed from: e */
        private Map<Class<?>, Object> f26497e;

        public C7282a() {
            this.f26497e = new LinkedHashMap();
            this.f26494b = "GET";
            this.f26495c = new C7523v.C7524a();
        }

        public C7282a(C7281c0 c7281c0) {
            C7234l.m30617e(c7281c0, "request");
            this.f26497e = new LinkedHashMap();
            this.f26493a = c7281c0.mo25193k();
            this.f26494b = c7281c0.mo25190h();
            this.f26496d = c7281c0.mo25183a();
            this.f26497e = c7281c0.mo25185c().isEmpty() ? new LinkedHashMap<>() : C7129c0.m30416j(c7281c0.mo25185c());
            this.f26495c = c7281c0.mo25188f().mo25866d();
        }

        /* renamed from: a */
        public C7281c0 mo25195a() {
            C7526w c7526w = this.f26493a;
            if (c7526w != null) {
                return new C7281c0(c7526w, this.f26494b, this.f26495c.mo25879f(), this.f26496d, C7313b.m30992P(this.f26497e));
            }
            throw new IllegalStateException("url == null".toString());
        }

        /* renamed from: b */
        public C7282a mo25196b(C7283d c7283d) {
            C7234l.m30617e(c7283d, "cacheControl");
            String c7283d2 = c7283d.toString();
            return c7283d2.length() == 0 ? mo25201g("Cache-Control") : mo25197c("Cache-Control", c7283d2);
        }

        /* renamed from: c */
        public C7282a mo25197c(String str, String str2) {
            C7234l.m30617e(str, "name");
            C7234l.m30617e(str2, "value");
            this.f26495c.mo25883j(str, str2);
            return this;
        }

        /* renamed from: d */
        public C7282a mo25198d(C7523v c7523v) {
            C7234l.m30617e(c7523v, IOptionConstant.headers);
            this.f26495c = c7523v.mo25866d();
            return this;
        }

        /* renamed from: e */
        public C7282a mo25199e(String str, AbstractC7286d0 abstractC7286d0) {
            C7234l.m30617e(str, "method");
            if (str.length() > 0) {
                if (abstractC7286d0 == null) {
                    if (!(true ^ C7375f.m31307e(str))) {
                        throw new IllegalArgumentException(("method " + str + " must have a request body.").toString());
                    }
                } else if (!C7375f.m31306b(str)) {
                    throw new IllegalArgumentException(("method " + str + " must not have a request body.").toString());
                }
                this.f26494b = str;
                this.f26496d = abstractC7286d0;
                return this;
            }
            throw new IllegalArgumentException("method.isEmpty() == true".toString());
        }

        /* renamed from: f */
        public C7282a mo25200f(AbstractC7286d0 abstractC7286d0) {
            C7234l.m30617e(abstractC7286d0, "body");
            return mo25199e("POST", abstractC7286d0);
        }

        /* renamed from: g */
        public C7282a mo25201g(String str) {
            C7234l.m30617e(str, "name");
            this.f26495c.mo25882i(str);
            return this;
        }

        /* renamed from: h */
        public <T> C7282a mo25202h(Class<? super T> cls, T t) {
            C7234l.m30617e(cls, "type");
            if (t == null) {
                this.f26497e.remove(cls);
            } else {
                if (this.f26497e.isEmpty()) {
                    this.f26497e = new LinkedHashMap();
                }
                Map<Class<?>, Object> map = this.f26497e;
                T cast = cls.cast(t);
                C7234l.m30615c(cast);
                map.put(cls, cast);
            }
            return this;
        }

        /* renamed from: i */
        public C7282a mo25203i(String str) {
            boolean m30326x;
            boolean m30326x2;
            StringBuilder sb;
            int i;
            C7234l.m30617e(str, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
            m30326x = C7095p.m30326x(str, "ws:", true);
            if (!m30326x) {
                m30326x2 = C7095p.m30326x(str, "wss:", true);
                if (m30326x2) {
                    sb = new StringBuilder();
                    sb.append("https:");
                    i = 4;
                }
                return mo25204j(C7526w.f27329b.mo25927d(str));
            }
            sb = new StringBuilder();
            sb.append("http:");
            i = 3;
            String substring = str.substring(i);
            C7234l.m30616d(substring, "(this as java.lang.String).substring(startIndex)");
            sb.append(substring);
            str = sb.toString();
            return mo25204j(C7526w.f27329b.mo25927d(str));
        }

        /* renamed from: j */
        public C7282a mo25204j(C7526w c7526w) {
            C7234l.m30617e(c7526w, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
            this.f26493a = c7526w;
            return this;
        }
    }

    public C7281c0(C7526w c7526w, String str, C7523v c7523v, AbstractC7286d0 abstractC7286d0, Map<Class<?>, ? extends Object> map) {
        C7234l.m30617e(c7526w, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
        C7234l.m30617e(str, "method");
        C7234l.m30617e(c7523v, IOptionConstant.headers);
        C7234l.m30617e(map, "tags");
        this.f26488b = c7526w;
        this.f26489c = str;
        this.f26490d = c7523v;
        this.f26491e = abstractC7286d0;
        this.f26492f = map;
    }

    /* renamed from: a */
    public final AbstractC7286d0 mo25183a() {
        return this.f26491e;
    }

    /* renamed from: b */
    public final C7283d mo25184b() {
        C7283d c7283d = this.f26487a;
        if (c7283d == null) {
            C7283d mo25219b = C7283d.f26500c.mo25219b(this.f26490d);
            this.f26487a = mo25219b;
            return mo25219b;
        }
        return c7283d;
    }

    /* renamed from: c */
    public final Map<Class<?>, Object> mo25185c() {
        return this.f26492f;
    }

    /* renamed from: d */
    public final String mo25186d(String str) {
        C7234l.m30617e(str, "name");
        return this.f26490d.mo25864b(str);
    }

    /* renamed from: e */
    public final List<String> mo25187e(String str) {
        C7234l.m30617e(str, "name");
        return this.f26490d.mo25869g(str);
    }

    /* renamed from: f */
    public final C7523v mo25188f() {
        return this.f26490d;
    }

    /* renamed from: g */
    public final boolean mo25189g() {
        return this.f26488b.mo25894j();
    }

    /* renamed from: h */
    public final String mo25190h() {
        return this.f26489c;
    }

    /* renamed from: i */
    public final C7282a mo25191i() {
        return new C7282a(this);
    }

    /* renamed from: j */
    public final <T> T mo25192j(Class<? extends T> cls) {
        C7234l.m30617e(cls, "type");
        return cls.cast(this.f26492f.get(cls));
    }

    /* renamed from: k */
    public final C7526w mo25193k() {
        return this.f26488b;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Request{method=");
        sb.append(this.f26489c);
        sb.append(", url=");
        sb.append(this.f26488b);
        if (this.f26490d.size() != 0) {
            sb.append(", headers=[");
            int i = 0;
            for (C7108j<? extends String, ? extends String> c7108j : this.f26490d) {
                int i2 = i + 1;
                if (i < 0) {
                    C7143l.m30494o();
                }
                C7108j<? extends String, ? extends String> c7108j2 = c7108j;
                String mo24821a = c7108j2.mo24821a();
                String mo24822b = c7108j2.mo24822b();
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append(mo24821a);
                sb.append(':');
                sb.append(mo24822b);
                i = i2;
            }
            sb.append(']');
        }
        if (!this.f26492f.isEmpty()) {
            sb.append(", tags=");
            sb.append(this.f26492f);
        }
        sb.append('}');
        String sb2 = sb.toString();
        C7234l.m30616d(sb2, "StringBuilder().apply(builderAction).toString()");
        return sb2;
    }
}
