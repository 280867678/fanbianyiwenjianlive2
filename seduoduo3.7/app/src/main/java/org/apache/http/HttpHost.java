package org.apache.http;

import java.io.Serializable;
import java.net.InetAddress;
import java.util.Locale;
import org.apache.http.util.Args;
import org.apache.http.util.LangUtils;

/* loaded from: classes3.dex */
public final class HttpHost implements Cloneable, Serializable {

    /* renamed from: a */
    public final String f42559a;

    /* renamed from: b */
    public final String f42560b;

    /* renamed from: c */
    public final int f42561c;

    /* renamed from: d */
    public final String f42562d;

    /* renamed from: e */
    public final InetAddress f42563e;

    public HttpHost(String str, int i, String str2) {
        Args.m476a(str, "Host name");
        this.f42559a = str;
        this.f42560b = str.toLowerCase(Locale.ROOT);
        if (str2 != null) {
            this.f42562d = str2.toLowerCase(Locale.ROOT);
        } else {
            this.f42562d = "http";
        }
        this.f42561c = i;
        this.f42563e = null;
    }

    /* renamed from: c */
    public InetAddress m2114c() {
        return this.f42563e;
    }

    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    /* renamed from: d */
    public String m2113d() {
        return this.f42559a;
    }

    /* renamed from: e */
    public int m2112e() {
        return this.f42561c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HttpHost)) {
            return false;
        }
        HttpHost httpHost = (HttpHost) obj;
        if (this.f42560b.equals(httpHost.f42560b) && this.f42561c == httpHost.f42561c && this.f42562d.equals(httpHost.f42562d)) {
            InetAddress inetAddress = this.f42563e;
            if (inetAddress == null) {
                if (httpHost.f42563e == null) {
                    return true;
                }
            } else if (inetAddress.equals(httpHost.f42563e)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: f */
    public String m2111f() {
        return this.f42562d;
    }

    /* renamed from: g */
    public String m2110g() {
        if (this.f42561c == -1) {
            return this.f42559a;
        }
        StringBuilder sb = new StringBuilder(this.f42559a.length() + 6);
        sb.append(this.f42559a);
        sb.append(":");
        sb.append(Integer.toString(this.f42561c));
        return sb.toString();
    }

    /* renamed from: h */
    public String m2109h() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f42562d);
        sb.append("://");
        sb.append(this.f42559a);
        if (this.f42561c != -1) {
            sb.append(':');
            sb.append(Integer.toString(this.f42561c));
        }
        return sb.toString();
    }

    public int hashCode() {
        int a = LangUtils.m432a(LangUtils.m433a(LangUtils.m432a(17, this.f42560b), this.f42561c), this.f42562d);
        InetAddress inetAddress = this.f42563e;
        return inetAddress != null ? LangUtils.m432a(a, inetAddress) : a;
    }

    public String toString() {
        return m2109h();
    }

    public HttpHost(String str, int i) {
        this(str, i, (String) null);
    }

    public HttpHost(String str) {
        this(str, -1, (String) null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HttpHost(InetAddress inetAddress, int i, String str) {
        this(inetAddress, inetAddress.getHostName(), i, str);
        Args.m475a(inetAddress, "Inet address");
    }

    public HttpHost(InetAddress inetAddress, String str, int i, String str2) {
        Args.m475a(inetAddress, "Inet address");
        this.f42563e = inetAddress;
        Args.m475a(str, "Hostname");
        this.f42559a = str;
        this.f42560b = this.f42559a.toLowerCase(Locale.ROOT);
        if (str2 != null) {
            this.f42562d = str2.toLowerCase(Locale.ROOT);
        } else {
            this.f42562d = "http";
        }
        this.f42561c = i;
    }
}
