package org.apache.http.client.config;

import java.net.InetAddress;
import java.util.Collection;
import org.apache.http.HttpHost;

/* loaded from: classes3.dex */
public class RequestConfig implements Cloneable {

    /* renamed from: a */
    public static final RequestConfig f42630a = new Builder().m2039a();

    /* renamed from: b */
    public final boolean f42631b;

    /* renamed from: c */
    public final HttpHost f42632c;

    /* renamed from: d */
    public final InetAddress f42633d;

    /* renamed from: e */
    public final boolean f42634e;

    /* renamed from: f */
    public final String f42635f;

    /* renamed from: g */
    public final boolean f42636g;

    /* renamed from: h */
    public final boolean f42637h;

    /* renamed from: i */
    public final boolean f42638i;

    /* renamed from: j */
    public final int f42639j;

    /* renamed from: k */
    public final boolean f42640k;

    /* renamed from: l */
    public final Collection<String> f42641l;

    /* renamed from: m */
    public final Collection<String> f42642m;

    /* renamed from: n */
    public final int f42643n;

    /* renamed from: o */
    public final int f42644o;

    /* renamed from: p */
    public final int f42645p;

    /* renamed from: q */
    public final boolean f42646q;

    /* renamed from: r */
    public final boolean f42647r;

    /* loaded from: classes3.dex */
    public static class Builder {

        /* renamed from: a */
        public boolean f42648a;

        /* renamed from: b */
        public HttpHost f42649b;

        /* renamed from: c */
        public InetAddress f42650c;

        /* renamed from: e */
        public String f42652e;

        /* renamed from: h */
        public boolean f42655h;

        /* renamed from: k */
        public Collection<String> f42658k;

        /* renamed from: l */
        public Collection<String> f42659l;

        /* renamed from: d */
        public boolean f42651d = false;

        /* renamed from: f */
        public boolean f42653f = true;

        /* renamed from: i */
        public int f42656i = 50;

        /* renamed from: g */
        public boolean f42654g = true;

        /* renamed from: j */
        public boolean f42657j = true;

        /* renamed from: m */
        public int f42660m = -1;

        /* renamed from: n */
        public int f42661n = -1;

        /* renamed from: o */
        public int f42662o = -1;

        /* renamed from: p */
        public boolean f42663p = true;

        /* renamed from: q */
        public boolean f42664q = true;

        /* renamed from: a */
        public Builder m2034a(HttpHost httpHost) {
            this.f42649b = httpHost;
            return this;
        }

        /* renamed from: b */
        public Builder m2030b(boolean z) {
            this.f42655h = z;
            return this;
        }

        /* renamed from: c */
        public Builder m2029c(int i) {
            this.f42656i = i;
            return this;
        }

        /* renamed from: d */
        public Builder m2027d(int i) {
            this.f42662o = i;
            return this;
        }

        /* renamed from: e */
        public Builder m2025e(boolean z) {
            this.f42648a = z;
            return this;
        }

        /* renamed from: f */
        public Builder m2024f(boolean z) {
            this.f42664q = z;
            return this;
        }

        /* renamed from: g */
        public Builder m2023g(boolean z) {
            this.f42653f = z;
            return this;
        }

        /* renamed from: h */
        public Builder m2022h(boolean z) {
            this.f42654g = z;
            return this;
        }

        @Deprecated
        /* renamed from: i */
        public Builder m2021i(boolean z) {
            this.f42651d = z;
            return this;
        }

        /* renamed from: a */
        public Builder m2036a(InetAddress inetAddress) {
            this.f42650c = inetAddress;
            return this;
        }

        /* renamed from: b */
        public Builder m2031b(Collection<String> collection) {
            this.f42658k = collection;
            return this;
        }

        /* renamed from: c */
        public Builder m2028c(boolean z) {
            this.f42663p = z;
            return this;
        }

        @Deprecated
        /* renamed from: d */
        public Builder m2026d(boolean z) {
            this.f42663p = z;
            return this;
        }

        /* renamed from: a */
        public Builder m2037a(String str) {
            this.f42652e = str;
            return this;
        }

        /* renamed from: b */
        public Builder m2032b(int i) {
            this.f42660m = i;
            return this;
        }

        /* renamed from: a */
        public Builder m2033a(boolean z) {
            this.f42657j = z;
            return this;
        }

        /* renamed from: a */
        public Builder m2035a(Collection<String> collection) {
            this.f42659l = collection;
            return this;
        }

        /* renamed from: a */
        public Builder m2038a(int i) {
            this.f42661n = i;
            return this;
        }

        /* renamed from: a */
        public RequestConfig m2039a() {
            return new RequestConfig(this.f42648a, this.f42649b, this.f42650c, this.f42651d, this.f42652e, this.f42653f, this.f42654g, this.f42655h, this.f42656i, this.f42657j, this.f42658k, this.f42659l, this.f42660m, this.f42661n, this.f42662o, this.f42663p, this.f42664q);
        }
    }

    public RequestConfig() {
        this(false, null, null, false, null, false, false, false, 0, false, null, null, 0, 0, 0, true, true);
    }

    /* renamed from: a */
    public static Builder m2059a() {
        return new Builder();
    }

    /* renamed from: c */
    public int m2057c() {
        return this.f42644o;
    }

    /* renamed from: d */
    public int m2056d() {
        return this.f42643n;
    }

    /* renamed from: e */
    public String m2055e() {
        return this.f42635f;
    }

    /* renamed from: f */
    public InetAddress m2054f() {
        return this.f42633d;
    }

    /* renamed from: g */
    public int m2053g() {
        return this.f42639j;
    }

    /* renamed from: h */
    public HttpHost m2052h() {
        return this.f42632c;
    }

    /* renamed from: i */
    public Collection<String> m2051i() {
        return this.f42642m;
    }

    /* renamed from: j */
    public int m2050j() {
        return this.f42645p;
    }

    /* renamed from: k */
    public Collection<String> m2049k() {
        return this.f42641l;
    }

    /* renamed from: l */
    public boolean m2048l() {
        return this.f42640k;
    }

    /* renamed from: m */
    public boolean m2047m() {
        return this.f42638i;
    }

    /* renamed from: n */
    public boolean m2046n() {
        return this.f42646q;
    }

    @Deprecated
    /* renamed from: o */
    public boolean m2045o() {
        return this.f42646q;
    }

    /* renamed from: p */
    public boolean m2044p() {
        return this.f42631b;
    }

    /* renamed from: q */
    public boolean m2043q() {
        return this.f42647r;
    }

    /* renamed from: r */
    public boolean m2042r() {
        return this.f42636g;
    }

    /* renamed from: s */
    public boolean m2041s() {
        return this.f42637h;
    }

    @Deprecated
    /* renamed from: t */
    public boolean m2040t() {
        return this.f42634e;
    }

    public String toString() {
        return "[expectContinueEnabled=" + this.f42631b + ", proxy=" + this.f42632c + ", localAddress=" + this.f42633d + ", cookieSpec=" + this.f42635f + ", redirectsEnabled=" + this.f42636g + ", relativeRedirectsAllowed=" + this.f42637h + ", maxRedirects=" + this.f42639j + ", circularRedirectsAllowed=" + this.f42638i + ", authenticationEnabled=" + this.f42640k + ", targetPreferredAuthSchemes=" + this.f42641l + ", proxyPreferredAuthSchemes=" + this.f42642m + ", connectionRequestTimeout=" + this.f42643n + ", connectTimeout=" + this.f42644o + ", socketTimeout=" + this.f42645p + ", contentCompressionEnabled=" + this.f42646q + ", normalizeUri=" + this.f42647r + "]";
    }

    public RequestConfig(boolean z, HttpHost httpHost, InetAddress inetAddress, boolean z2, String str, boolean z3, boolean z4, boolean z5, int i, boolean z6, Collection<String> collection, Collection<String> collection2, int i2, int i3, int i4, boolean z7, boolean z8) {
        this.f42631b = z;
        this.f42632c = httpHost;
        this.f42633d = inetAddress;
        this.f42634e = z2;
        this.f42635f = str;
        this.f42636g = z3;
        this.f42637h = z4;
        this.f42638i = z5;
        this.f42639j = i;
        this.f42640k = z6;
        this.f42641l = collection;
        this.f42642m = collection2;
        this.f42643n = i2;
        this.f42644o = i3;
        this.f42645p = i4;
        this.f42646q = z7;
        this.f42647r = z8;
    }

    /* renamed from: a */
    public static Builder m2058a(RequestConfig requestConfig) {
        return new Builder().m2025e(requestConfig.m2044p()).m2034a(requestConfig.m2052h()).m2036a(requestConfig.m2054f()).m2021i(requestConfig.m2040t()).m2037a(requestConfig.m2055e()).m2023g(requestConfig.m2042r()).m2022h(requestConfig.m2041s()).m2030b(requestConfig.m2047m()).m2029c(requestConfig.m2053g()).m2033a(requestConfig.m2048l()).m2031b(requestConfig.m2049k()).m2035a(requestConfig.m2051i()).m2032b(requestConfig.m2056d()).m2038a(requestConfig.m2057c()).m2027d(requestConfig.m2050j()).m2026d(requestConfig.m2045o()).m2028c(requestConfig.m2046n()).m2024f(requestConfig.m2043q());
    }

    public RequestConfig clone() throws CloneNotSupportedException {
        return (RequestConfig) super.clone();
    }
}
