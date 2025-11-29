package okhttp3;

import com.android.volley.toolbox.C3132g;
import java.net.URL;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;
import okhttp3.C20154u;
import okhttp3.internal.C20026c;
import okhttp3.internal.p529d.C20049f;
import org.eclipse.jetty.util.C20977w;

/* renamed from: okhttp3.ab */
/* loaded from: classes3.dex */
public final class C19971ab {

    /* renamed from: a */
    final C20156v f61340a;

    /* renamed from: b */
    final String f61341b;

    /* renamed from: c */
    final C20154u f61342c;
    @Nullable

    /* renamed from: d */
    final AbstractC19973ac f61343d;

    /* renamed from: e */
    final Map<Class<?>, Object> f61344e;
    @Nullable

    /* renamed from: f */
    private volatile C19997d f61345f;

    C19971ab(C19972a aVar) {
        this.f61340a = aVar.f61346a;
        this.f61341b = aVar.f61347b;
        this.f61342c = aVar.f61348c.m7735a();
        this.f61343d = aVar.f61349d;
        this.f61344e = C20026c.m8318a(aVar.f61350e);
    }

    /* renamed from: a */
    public C20156v m8572a() {
        return this.f61340a;
    }

    /* renamed from: b */
    public String m8569b() {
        return this.f61341b;
    }

    /* renamed from: c */
    public C20154u m8567c() {
        return this.f61342c;
    }

    @Nullable
    /* renamed from: a */
    public String m8570a(String str) {
        return this.f61342c.m7748a(str);
    }

    /* renamed from: b */
    public List<String> m8568b(String str) {
        return this.f61342c.m7739c(str);
    }

    @Nullable
    /* renamed from: d */
    public AbstractC19973ac m8566d() {
        return this.f61343d;
    }

    @Nullable
    /* renamed from: e */
    public Object m8565e() {
        return m8571a(Object.class);
    }

    @Nullable
    /* renamed from: a */
    public <T> T m8571a(Class<? extends T> cls) {
        return cls.cast(this.f61344e.get(cls));
    }

    /* renamed from: f */
    public C19972a m8564f() {
        return new C19972a(this);
    }

    /* renamed from: g */
    public C19997d m8563g() {
        C19997d dVar = this.f61345f;
        if (dVar != null) {
            return dVar;
        }
        C19997d a = C19997d.m8453a(this.f61342c);
        this.f61345f = a;
        return a;
    }

    /* renamed from: h */
    public boolean m8562h() {
        return this.f61340a.m7702d();
    }

    public String toString() {
        return "Request{method=" + this.f61341b + ", url=" + this.f61340a + ", tags=" + this.f61344e + '}';
    }

    /* renamed from: okhttp3.ab$a */
    /* loaded from: classes3.dex */
    public static class C19972a {
        @Nullable

        /* renamed from: a */
        C20156v f61346a;

        /* renamed from: b */
        String f61347b;

        /* renamed from: c */
        C20154u.C20155a f61348c;
        @Nullable

        /* renamed from: d */
        AbstractC19973ac f61349d;

        /* renamed from: e */
        Map<Class<?>, Object> f61350e;

        public C19972a() {
            this.f61350e = Collections.emptyMap();
            this.f61347b = "GET";
            this.f61348c = new C20154u.C20155a();
        }

        C19972a(C19971ab abVar) {
            Map<Class<?>, Object> map;
            this.f61350e = Collections.emptyMap();
            this.f61346a = abVar.f61340a;
            this.f61347b = abVar.f61341b;
            this.f61349d = abVar.f61343d;
            if (abVar.f61344e.isEmpty()) {
                map = Collections.emptyMap();
            } else {
                map = new LinkedHashMap<>(abVar.f61344e);
            }
            this.f61350e = map;
            this.f61348c = abVar.f61342c.m7738d();
        }

        /* renamed from: a */
        public C19972a m8551a(C20156v vVar) {
            if (vVar != null) {
                this.f61346a = vVar;
                return this;
            }
            throw new NullPointerException("url == null");
        }

        /* renamed from: a */
        public C19972a m8558a(String str) {
            if (str != null) {
                if (str.regionMatches(true, 0, "ws:", 0, 3)) {
                    str = C20977w.f65411c + str.substring(3);
                } else if (str.regionMatches(true, 0, "wss:", 0, 4)) {
                    str = C20977w.f65413e + str.substring(4);
                }
                return m8551a(C20156v.m7693h(str));
            }
            throw new NullPointerException("url == null");
        }

        /* renamed from: a */
        public C19972a m8555a(URL url) {
            if (url != null) {
                return m8551a(C20156v.m7693h(url.toString()));
            }
            throw new NullPointerException("url == null");
        }

        /* renamed from: a */
        public C19972a m8557a(String str, String str2) {
            this.f61348c.m7724d(str, str2);
            return this;
        }

        /* renamed from: b */
        public C19972a m8548b(String str, String str2) {
            this.f61348c.m7733a(str, str2);
            return this;
        }

        /* renamed from: b */
        public C19972a m8549b(String str) {
            this.f61348c.m7727c(str);
            return this;
        }

        /* renamed from: a */
        public C19972a m8552a(C20154u uVar) {
            this.f61348c = uVar.m7738d();
            return this;
        }

        /* renamed from: a */
        public C19972a m8553a(C19997d dVar) {
            String dVar2 = dVar.toString();
            return dVar2.isEmpty() ? m8549b("Cache-Control") : m8557a("Cache-Control", dVar2);
        }

        /* renamed from: a */
        public C19972a m8561a() {
            return m8556a("GET", (AbstractC19973ac) null);
        }

        /* renamed from: b */
        public C19972a m8550b() {
            return m8556a("HEAD", (AbstractC19973ac) null);
        }

        /* renamed from: a */
        public C19972a m8554a(AbstractC19973ac acVar) {
            return m8556a("POST", acVar);
        }

        /* renamed from: b */
        public C19972a m8547b(@Nullable AbstractC19973ac acVar) {
            return m8556a("DELETE", acVar);
        }

        /* renamed from: c */
        public C19972a m8546c() {
            return m8547b(C20026c.f61677d);
        }

        /* renamed from: c */
        public C19972a m8545c(AbstractC19973ac acVar) {
            return m8556a("PUT", acVar);
        }

        /* renamed from: d */
        public C19972a m8543d(AbstractC19973ac acVar) {
            return m8556a(C3132g.C3133a.f9394a, acVar);
        }

        /* renamed from: a */
        public C19972a m8556a(String str, @Nullable AbstractC19973ac acVar) {
            if (str == null) {
                throw new NullPointerException("method == null");
            } else if (str.length() == 0) {
                throw new IllegalArgumentException("method.length() == 0");
            } else if (acVar != null && !C20049f.m8211c(str)) {
                throw new IllegalArgumentException("method " + str + " must not have a request body.");
            } else if (acVar != null || !C20049f.m8212b(str)) {
                this.f61347b = str;
                this.f61349d = acVar;
                return this;
            } else {
                throw new IllegalArgumentException("method " + str + " must have a request body.");
            }
        }

        /* renamed from: a */
        public C19972a m8559a(@Nullable Object obj) {
            return m8560a((Class<? super Class>) Object.class, (Class) obj);
        }

        /* renamed from: a */
        public <T> C19972a m8560a(Class<? super T> cls, @Nullable T t) {
            if (cls != null) {
                if (t == null) {
                    this.f61350e.remove(cls);
                } else {
                    if (this.f61350e.isEmpty()) {
                        this.f61350e = new LinkedHashMap();
                    }
                    this.f61350e.put(cls, cls.cast(t));
                }
                return this;
            }
            throw new NullPointerException("type == null");
        }

        /* renamed from: d */
        public C19971ab m8544d() {
            if (this.f61346a != null) {
                return new C19971ab(this);
            }
            throw new IllegalStateException("url == null");
        }
    }
}
