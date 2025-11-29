package com.squareup.okhttp;

import com.squareup.okhttp.internal.C11892i;
import java.net.Proxy;
import java.net.UnknownHostException;
import java.util.List;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;

/* renamed from: com.squareup.okhttp.a */
/* loaded from: classes5.dex */
public final class C11810a {

    /* renamed from: a */
    final Proxy f40087a;

    /* renamed from: b */
    final String f40088b;

    /* renamed from: c */
    final int f40089c;

    /* renamed from: d */
    final SocketFactory f40090d;

    /* renamed from: e */
    final SSLSocketFactory f40091e;

    /* renamed from: f */
    final HostnameVerifier f40092f;

    /* renamed from: g */
    final AbstractC11811b f40093g;

    /* renamed from: h */
    final List<Protocol> f40094h;

    public C11810a(String str, int i, SocketFactory socketFactory, SSLSocketFactory sSLSocketFactory, HostnameVerifier hostnameVerifier, AbstractC11811b bVar, Proxy proxy, List<Protocol> list) throws UnknownHostException {
        if (str == null) {
            throw new NullPointerException("uriHost == null");
        } else if (i <= 0) {
            throw new IllegalArgumentException("uriPort <= 0: " + i);
        } else if (bVar == null) {
            throw new IllegalArgumentException("authenticator == null");
        } else if (list != null) {
            this.f40087a = proxy;
            this.f40088b = str;
            this.f40089c = i;
            this.f40090d = socketFactory;
            this.f40091e = sSLSocketFactory;
            this.f40092f = hostnameVerifier;
            this.f40093g = bVar;
            this.f40094h = C11892i.m32355a(list);
        } else {
            throw new IllegalArgumentException("protocols == null");
        }
    }

    /* renamed from: a */
    public String m32759a() {
        return this.f40088b;
    }

    /* renamed from: b */
    public int m32758b() {
        return this.f40089c;
    }

    /* renamed from: c */
    public SocketFactory m32757c() {
        return this.f40090d;
    }

    /* renamed from: d */
    public SSLSocketFactory m32756d() {
        return this.f40091e;
    }

    /* renamed from: e */
    public HostnameVerifier m32755e() {
        return this.f40092f;
    }

    /* renamed from: f */
    public AbstractC11811b m32754f() {
        return this.f40093g;
    }

    /* renamed from: g */
    public List<Protocol> m32753g() {
        return this.f40094h;
    }

    /* renamed from: h */
    public Proxy m32752h() {
        return this.f40087a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C11810a)) {
            return false;
        }
        C11810a aVar = (C11810a) obj;
        return C11892i.m32363a(this.f40087a, aVar.f40087a) && this.f40088b.equals(aVar.f40088b) && this.f40089c == aVar.f40089c && C11892i.m32363a(this.f40091e, aVar.f40091e) && C11892i.m32363a(this.f40092f, aVar.f40092f) && C11892i.m32363a(this.f40093g, aVar.f40093g) && C11892i.m32363a(this.f40094h, aVar.f40094h);
    }

    public int hashCode() {
        int hashCode = (((527 + this.f40088b.hashCode()) * 31) + this.f40089c) * 31;
        SSLSocketFactory sSLSocketFactory = this.f40091e;
        int i = 0;
        int hashCode2 = (hashCode + (sSLSocketFactory != null ? sSLSocketFactory.hashCode() : 0)) * 31;
        HostnameVerifier hostnameVerifier = this.f40092f;
        int hashCode3 = (((hashCode2 + (hostnameVerifier != null ? hostnameVerifier.hashCode() : 0)) * 31) + this.f40093g.hashCode()) * 31;
        Proxy proxy = this.f40087a;
        if (proxy != null) {
            i = proxy.hashCode();
        }
        return ((hashCode3 + i) * 31) + this.f40094h.hashCode();
    }
}
