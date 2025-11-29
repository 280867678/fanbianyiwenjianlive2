package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.text.webvtt.CssParser;
import com.google.android.exoplayer2.util.s50;
import java.net.Proxy;
import java.net.ProxySelector;
import java.util.List;
import java.util.Objects;
import javax.annotation.Nullable;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;

/* loaded from: classes5.dex */
public final class x40 {
    @Nullable
    public final SSLSocketFactory OooO;
    public final s50 OooO00o;
    public final n50 OooO0O0;
    public final SocketFactory OooO0OO;
    public final z40 OooO0Oo;
    public final List<i50> OooO0o;
    public final List<x50> OooO0o0;
    public final ProxySelector OooO0oO;
    @Nullable
    public final Proxy OooO0oo;
    @Nullable
    public final HostnameVerifier OooOO0;
    @Nullable
    public final e50 OooOO0O;

    public x40(String str, int i, n50 n50Var, SocketFactory socketFactory, @Nullable SSLSocketFactory sSLSocketFactory, @Nullable HostnameVerifier hostnameVerifier, @Nullable e50 e50Var, z40 z40Var, @Nullable Proxy proxy, List<x50> list, List<i50> list2, ProxySelector proxySelector) {
        s50.OooO00o oooO00o = new s50.OooO00o();
        oooO00o.OooOOoo(sSLSocketFactory != null ? "https" : "http");
        oooO00o.OooO0oO(str);
        oooO00o.OooOOO(i);
        this.OooO00o = oooO00o.OooO0OO();
        if (n50Var != null) {
            this.OooO0O0 = n50Var;
            if (socketFactory != null) {
                this.OooO0OO = socketFactory;
                if (z40Var != null) {
                    this.OooO0Oo = z40Var;
                    if (list != null) {
                        this.OooO0o0 = j60.OooOOoo(list);
                        if (list2 != null) {
                            this.OooO0o = j60.OooOOoo(list2);
                            if (proxySelector != null) {
                                this.OooO0oO = proxySelector;
                                this.OooO0oo = proxy;
                                this.OooO = sSLSocketFactory;
                                this.OooOO0 = hostnameVerifier;
                                this.OooOO0O = e50Var;
                                return;
                            }
                            throw new NullPointerException("proxySelector == null");
                        }
                        throw new NullPointerException("connectionSpecs == null");
                    }
                    throw new NullPointerException("protocols == null");
                }
                throw new NullPointerException("proxyAuthenticator == null");
            }
            throw new NullPointerException("socketFactory == null");
        }
        throw new NullPointerException("dns == null");
    }

    public ProxySelector OooO() {
        return this.OooO0oO;
    }

    @Nullable
    public e50 OooO00o() {
        return this.OooOO0O;
    }

    public List<i50> OooO0O0() {
        return this.OooO0o;
    }

    public n50 OooO0OO() {
        return this.OooO0O0;
    }

    public boolean OooO0Oo(x40 x40Var) {
        return this.OooO0O0.equals(x40Var.OooO0O0) && this.OooO0Oo.equals(x40Var.OooO0Oo) && this.OooO0o0.equals(x40Var.OooO0o0) && this.OooO0o.equals(x40Var.OooO0o) && this.OooO0oO.equals(x40Var.OooO0oO) && Objects.equals(this.OooO0oo, x40Var.OooO0oo) && Objects.equals(this.OooO, x40Var.OooO) && Objects.equals(this.OooOO0, x40Var.OooOO0) && Objects.equals(this.OooOO0O, x40Var.OooOO0O) && OooOO0o().OooOoO0() == x40Var.OooOO0o().OooOoO0();
    }

    public List<x50> OooO0o() {
        return this.OooO0o0;
    }

    @Nullable
    public HostnameVerifier OooO0o0() {
        return this.OooOO0;
    }

    @Nullable
    public Proxy OooO0oO() {
        return this.OooO0oo;
    }

    public z40 OooO0oo() {
        return this.OooO0Oo;
    }

    public SocketFactory OooOO0() {
        return this.OooO0OO;
    }

    @Nullable
    public SSLSocketFactory OooOO0O() {
        return this.OooO;
    }

    public s50 OooOO0o() {
        return this.OooO00o;
    }

    public boolean equals(@Nullable Object obj) {
        if (obj instanceof x40) {
            x40 x40Var = (x40) obj;
            if (this.OooO00o.equals(x40Var.OooO00o) && OooO0Oo(x40Var)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((((((((((((((527 + this.OooO00o.hashCode()) * 31) + this.OooO0O0.hashCode()) * 31) + this.OooO0Oo.hashCode()) * 31) + this.OooO0o0.hashCode()) * 31) + this.OooO0o.hashCode()) * 31) + this.OooO0oO.hashCode()) * 31) + Objects.hashCode(this.OooO0oo)) * 31) + Objects.hashCode(this.OooO)) * 31) + Objects.hashCode(this.OooOO0)) * 31) + Objects.hashCode(this.OooOO0O);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Address{");
        sb.append(this.OooO00o.OooOOO0());
        sb.append(":");
        sb.append(this.OooO00o.OooOoO0());
        if (this.OooO0oo != null) {
            sb.append(", proxy=");
            sb.append(this.OooO0oo);
        } else {
            sb.append(", proxySelector=");
            sb.append(this.OooO0oO);
        }
        sb.append(CssParser.RULE_END);
        return sb.toString();
    }
}
