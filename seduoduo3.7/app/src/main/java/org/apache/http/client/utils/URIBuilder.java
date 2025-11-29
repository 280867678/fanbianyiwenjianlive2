package org.apache.http.client.utils;

import java.net.URI;
import java.net.URISyntaxException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.apache.http.Consts;
import org.apache.http.NameValuePair;
import org.apache.http.conn.util.InetAddressUtils;
import org.apache.http.util.TextUtils;

/* loaded from: classes3.dex */
public class URIBuilder {

    /* renamed from: a */
    public String f42751a;

    /* renamed from: b */
    public String f42752b;

    /* renamed from: c */
    public String f42753c;

    /* renamed from: d */
    public String f42754d;

    /* renamed from: e */
    public String f42755e;

    /* renamed from: f */
    public String f42756f;

    /* renamed from: g */
    public int f42757g;

    /* renamed from: h */
    public String f42758h;

    /* renamed from: i */
    public List<String> f42759i;

    /* renamed from: j */
    public String f42760j;

    /* renamed from: k */
    public List<NameValuePair> f42761k;

    /* renamed from: l */
    public String f42762l;

    /* renamed from: m */
    public Charset f42763m;

    /* renamed from: n */
    public String f42764n;

    /* renamed from: o */
    public String f42765o;

    public URIBuilder() {
        this.f42757g = -1;
    }

    /* renamed from: a */
    public URIBuilder m1943a(Charset charset) {
        this.f42763m = charset;
        return this;
    }

    /* renamed from: b */
    public final List<NameValuePair> m1938b(String str, Charset charset) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        return URLEncodedUtils.m1895e(str, charset);
    }

    /* renamed from: c */
    public final String m1934c(List<NameValuePair> list) {
        Charset charset = this.f42763m;
        if (charset == null) {
            charset = Consts.f42554a;
        }
        return URLEncodedUtils.m1909a(list, charset);
    }

    /* renamed from: d */
    public URIBuilder m1932d(String str) {
        this.f42756f = str;
        this.f42752b = null;
        this.f42753c = null;
        return this;
    }

    /* renamed from: e */
    public URIBuilder m1929e(String str) {
        return m1931d(str != null ? URLEncodedUtils.m1900b(str) : null);
    }

    /* renamed from: f */
    public URIBuilder m1927f(String str) {
        this.f42751a = str;
        return this;
    }

    /* renamed from: g */
    public URIBuilder m1925g(String str) {
        this.f42754d = str;
        this.f42752b = null;
        this.f42753c = null;
        this.f42755e = null;
        return this;
    }

    /* renamed from: h */
    public String m1924h() {
        return this.f42754d;
    }

    /* renamed from: i */
    public boolean m1923i() {
        return this.f42751a != null;
    }

    /* renamed from: j */
    public boolean m1922j() {
        String str;
        List<String> list = this.f42759i;
        return (list == null || list.isEmpty()) && ((str = this.f42758h) == null || str.isEmpty());
    }

    public String toString() {
        return m1940b();
    }

    /* renamed from: a */
    public final List<String> m1946a(String str, Charset charset) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        return URLEncodedUtils.m1912a((CharSequence) str, charset);
    }

    /* renamed from: c */
    public URIBuilder m1935c(String str) {
        this.f42764n = str;
        this.f42765o = null;
        return this;
    }

    /* renamed from: e */
    public List<String> m1930e() {
        List<String> list = this.f42759i;
        return list != null ? new ArrayList(list) : Collections.emptyList();
    }

    /* renamed from: f */
    public int m1928f() {
        return this.f42757g;
    }

    public URIBuilder(String str) throws URISyntaxException {
        m1944a(new URI(str));
    }

    /* renamed from: b */
    public final String m1940b() {
        StringBuilder sb = new StringBuilder();
        String str = this.f42751a;
        if (str != null) {
            sb.append(str);
            sb.append(':');
        }
        String str2 = this.f42752b;
        if (str2 != null) {
            sb.append(str2);
        } else {
            if (this.f42753c != null) {
                sb.append("//");
                sb.append(this.f42753c);
            } else if (this.f42756f != null) {
                sb.append("//");
                String str3 = this.f42755e;
                if (str3 != null) {
                    sb.append(str3);
                    sb.append("@");
                } else {
                    String str4 = this.f42754d;
                    if (str4 != null) {
                        sb.append(m1939b(str4));
                        sb.append("@");
                    }
                }
                if (InetAddressUtils.m1775b(this.f42756f)) {
                    sb.append("[");
                    sb.append(this.f42756f);
                    sb.append("]");
                } else {
                    sb.append(this.f42756f);
                }
                if (this.f42757g >= 0) {
                    sb.append(":");
                    sb.append(this.f42757g);
                }
            }
            String str5 = this.f42758h;
            if (str5 != null) {
                sb.append(m1945a(str5, sb.length() == 0));
            } else {
                List<String> list = this.f42759i;
                if (list != null) {
                    sb.append(m1937b(list));
                }
            }
            if (this.f42760j != null) {
                sb.append("?");
                sb.append(this.f42760j);
            } else {
                List<NameValuePair> list2 = this.f42761k;
                if (list2 != null && !list2.isEmpty()) {
                    sb.append("?");
                    sb.append(m1934c(this.f42761k));
                } else if (this.f42762l != null) {
                    sb.append("?");
                    sb.append(m1947a(this.f42762l));
                }
            }
        }
        if (this.f42765o != null) {
            sb.append("#");
            sb.append(this.f42765o);
        } else if (this.f42764n != null) {
            sb.append("#");
            sb.append(m1947a(this.f42764n));
        }
        return sb.toString();
    }

    /* renamed from: a */
    public URI m1949a() throws URISyntaxException {
        return new URI(m1940b());
    }

    /* renamed from: c */
    public String m1936c() {
        return this.f42756f;
    }

    /* renamed from: d */
    public URIBuilder m1931d(List<String> list) {
        this.f42759i = (list == null || list.size() <= 0) ? null : new ArrayList(list);
        this.f42752b = null;
        this.f42758h = null;
        return this;
    }

    public URIBuilder(URI uri) {
        m1944a(uri);
    }

    /* renamed from: a */
    public static String m1945a(String str, boolean z) {
        if (TextUtils.m426b(str)) {
            return "";
        }
        if (z || str.startsWith("/")) {
            return str;
        }
        return "/" + str;
    }

    /* renamed from: g */
    public String m1926g() {
        return this.f42751a;
    }

    /* renamed from: d */
    public String m1933d() {
        if (this.f42759i == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (String str : this.f42759i) {
            sb.append('/');
            sb.append(str);
        }
        return sb.toString();
    }

    /* renamed from: a */
    public final void m1944a(URI uri) {
        this.f42751a = uri.getScheme();
        this.f42752b = uri.getRawSchemeSpecificPart();
        this.f42753c = uri.getRawAuthority();
        this.f42756f = uri.getHost();
        this.f42757g = uri.getPort();
        this.f42755e = uri.getRawUserInfo();
        this.f42754d = uri.getUserInfo();
        this.f42758h = uri.getRawPath();
        String rawPath = uri.getRawPath();
        Charset charset = this.f42763m;
        if (charset == null) {
            charset = Consts.f42554a;
        }
        this.f42759i = m1946a(rawPath, charset);
        this.f42760j = uri.getRawQuery();
        String rawQuery = uri.getRawQuery();
        Charset charset2 = this.f42763m;
        if (charset2 == null) {
            charset2 = Consts.f42554a;
        }
        this.f42761k = m1938b(rawQuery, charset2);
        this.f42765o = uri.getRawFragment();
        this.f42764n = uri.getFragment();
    }

    /* renamed from: a */
    public final String m1947a(String str) {
        Charset charset = this.f42763m;
        if (charset == null) {
            charset = Consts.f42554a;
        }
        return URLEncodedUtils.m1898b(str, charset);
    }

    /* renamed from: a */
    public URIBuilder m1948a(int i) {
        if (i < 0) {
            i = -1;
        }
        this.f42757g = i;
        this.f42752b = null;
        this.f42753c = null;
        return this;
    }

    /* renamed from: a */
    public URIBuilder m1941a(String... strArr) {
        this.f42759i = strArr.length > 0 ? Arrays.asList(strArr) : null;
        this.f42752b = null;
        this.f42758h = null;
        return this;
    }

    /* renamed from: a */
    public URIBuilder m1942a(List<NameValuePair> list) {
        if (this.f42761k == null) {
            this.f42761k = new ArrayList();
        }
        this.f42761k.addAll(list);
        this.f42760j = null;
        this.f42752b = null;
        this.f42762l = null;
        return this;
    }

    /* renamed from: b */
    public final String m1939b(String str) {
        Charset charset = this.f42763m;
        if (charset == null) {
            charset = Consts.f42554a;
        }
        return URLEncodedUtils.m1897c(str, charset);
    }

    /* renamed from: b */
    public final String m1937b(List<String> list) {
        Charset charset = this.f42763m;
        if (charset == null) {
            charset = Consts.f42554a;
        }
        return URLEncodedUtils.m1899b(list, charset);
    }
}
