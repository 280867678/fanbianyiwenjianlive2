package org.apache.http.auth;

import java.util.Locale;
import org.apache.http.HttpHost;
import org.apache.http.util.Args;
import org.apache.http.util.LangUtils;

/* loaded from: classes3.dex */
public class AuthScope {

    /* renamed from: a */
    public static final String f42587a = null;

    /* renamed from: b */
    public static final String f42588b = null;

    /* renamed from: c */
    public static final String f42589c = null;

    /* renamed from: d */
    public static final AuthScope f42590d = new AuthScope(f42587a, -1, f42588b, f42589c);

    /* renamed from: e */
    public final String f42591e;

    /* renamed from: f */
    public final String f42592f;

    /* renamed from: g */
    public final String f42593g;

    /* renamed from: h */
    public final int f42594h;

    /* renamed from: i */
    public final HttpHost f42595i;

    public AuthScope(String str, int i, String str2, String str3) {
        this.f42593g = str == null ? f42587a : str.toLowerCase(Locale.ROOT);
        this.f42594h = i < 0 ? -1 : i;
        this.f42592f = str2 == null ? f42588b : str2;
        this.f42591e = str3 == null ? f42589c : str3.toUpperCase(Locale.ROOT);
        this.f42595i = null;
    }

    /* renamed from: a */
    public String m2097a() {
        return this.f42593g;
    }

    /* renamed from: b */
    public HttpHost m2095b() {
        return this.f42595i;
    }

    /* renamed from: c */
    public int m2094c() {
        return this.f42594h;
    }

    /* renamed from: d */
    public String m2093d() {
        return this.f42591e;
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AuthScope)) {
            return super.equals(obj);
        }
        AuthScope authScope = (AuthScope) obj;
        return LangUtils.m430a(this.f42593g, authScope.f42593g) && this.f42594h == authScope.f42594h && LangUtils.m430a(this.f42592f, authScope.f42592f) && LangUtils.m430a(this.f42591e, authScope.f42591e);
    }

    public int hashCode() {
        return LangUtils.m432a(LangUtils.m432a(LangUtils.m433a(LangUtils.m432a(17, this.f42593g), this.f42594h), this.f42592f), this.f42591e);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        String str = this.f42591e;
        if (str != null) {
            sb.append(str.toUpperCase(Locale.ROOT));
            sb.append(' ');
        }
        if (this.f42592f != null) {
            sb.append('\'');
            sb.append(this.f42592f);
            sb.append('\'');
        } else {
            sb.append("<any realm>");
        }
        if (this.f42593g != null) {
            sb.append('@');
            sb.append(this.f42593g);
            if (this.f42594h >= 0) {
                sb.append(':');
                sb.append(this.f42594h);
            }
        }
        return sb.toString();
    }

    /* renamed from: a */
    public int m2096a(AuthScope authScope) {
        int i;
        if (LangUtils.m430a(this.f42591e, authScope.f42591e)) {
            i = 1;
        } else {
            String str = this.f42591e;
            String str2 = f42589c;
            if (str != str2 && authScope.f42591e != str2) {
                return -1;
            }
            i = 0;
        }
        if (LangUtils.m430a(this.f42592f, authScope.f42592f)) {
            i += 2;
        } else {
            String str3 = this.f42592f;
            String str4 = f42588b;
            if (!(str3 == str4 || authScope.f42592f == str4)) {
                return -1;
            }
        }
        int i2 = this.f42594h;
        int i3 = authScope.f42594h;
        if (i2 == i3) {
            i += 4;
        } else if (!(i2 == -1 || i3 == -1)) {
            return -1;
        }
        if (LangUtils.m430a(this.f42593g, authScope.f42593g)) {
            return i + 8;
        }
        String str5 = this.f42593g;
        String str6 = f42587a;
        if (str5 == str6 || authScope.f42593g == str6) {
            return i;
        }
        return -1;
    }

    public AuthScope(HttpHost httpHost, String str, String str2) {
        Args.m475a(httpHost, "Host");
        this.f42593g = httpHost.m2113d().toLowerCase(Locale.ROOT);
        this.f42594h = httpHost.m2112e() < 0 ? -1 : httpHost.m2112e();
        this.f42592f = str == null ? f42588b : str;
        this.f42591e = str2 == null ? f42589c : str2.toUpperCase(Locale.ROOT);
        this.f42595i = httpHost;
    }

    public AuthScope(HttpHost httpHost) {
        this(httpHost, f42588b, f42589c);
    }

    public AuthScope(String str, int i) {
        this(str, i, f42588b, f42589c);
    }
}
