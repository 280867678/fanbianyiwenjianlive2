package com;

import arm.gk;
import arm.mj;
import arm.rj;
import arm.uj;
import arm.yj;
import com.alipay.sdk.util.C2794j;
import com.xiaomi.mipush.sdk.C16737c;
import java.net.Proxy;
import java.net.ProxySelector;
import java.util.List;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;

/* compiled from: ۖۖۖۢۢۖۢۢۖۖۢۖۢۖۖۢۢۢۖۢۢۖۢۢۖۖۖۢۢۖ */
/* renamed from: com.iZ */
/* loaded from: classes6.dex */
public final class C7660iZ {

    /* renamed from: a */
    public final C4490dd f25481a;

    /* renamed from: b */
    public final AbstractC12075ta f25482b;

    /* renamed from: c */
    public final SocketFactory f25483c;

    /* renamed from: d */
    public final AbstractC7716jI f25484d;

    /* renamed from: e */
    public final List<gk> f25485e;

    /* renamed from: f */
    public final List<uj> f25486f;

    /* renamed from: g */
    public final ProxySelector f25487g;

    /* renamed from: h */
    public final Proxy f25488h;

    /* renamed from: i */
    public final SSLSocketFactory f25489i;

    /* renamed from: j */
    public final HostnameVerifier f25490j;

    /* renamed from: k */
    public final C8563nx f25491k;

    public C7660iZ(String str, int i, yj yjVar, SocketFactory socketFactory, SSLSocketFactory sSLSocketFactory, HostnameVerifier hostnameVerifier, rj rjVar, mj mjVar, Proxy proxy, List<gk> list, List<uj> list2, ProxySelector proxySelector) {
        C4489dc dcVar = new C4489dc();
        String str2 = "https";
        String str3 = sSLSocketFactory != null ? str2 : "http";
        if (str3.equalsIgnoreCase("http")) {
            str2 = "http";
        } else if (!str3.equalsIgnoreCase(str2)) {
            throw new IllegalArgumentException(C7565hQ.m44560a("unexpected scheme: ", str3));
        }
        dcVar.f13094a = str2;
        if (str != null) {
            String a = C4489dc.m55577a(str, 0, str.length());
            if (a != null) {
                dcVar.f13097d = a;
                if (i <= 0 || i > 65535) {
                    throw new IllegalArgumentException("unexpected port: " + i);
                }
                dcVar.f13098e = i;
                this.f25481a = dcVar.m55580a();
                if (yjVar != null) {
                    this.f25482b = yjVar;
                    if (socketFactory != null) {
                        this.f25483c = socketFactory;
                        if (mjVar != null) {
                            this.f25484d = mjVar;
                            if (list != null) {
                                this.f25485e = C8600oh.m42068a(list);
                                if (list2 != null) {
                                    this.f25486f = C8600oh.m42068a(list2);
                                    if (proxySelector != null) {
                                        this.f25487g = proxySelector;
                                        this.f25488h = proxy;
                                        this.f25489i = sSLSocketFactory;
                                        this.f25490j = hostnameVerifier;
                                        this.f25491k = rjVar;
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
            throw new IllegalArgumentException(C7565hQ.m44560a("unexpected host: ", str));
        }
        throw new NullPointerException("host == null");
    }

    /* renamed from: a */
    public boolean m44227a(C7660iZ iZVar) {
        return this.f25482b.equals(iZVar.f25482b) && this.f25484d.equals(iZVar.f25484d) && this.f25485e.equals(iZVar.f25485e) && this.f25486f.equals(iZVar.f25486f) && this.f25487g.equals(iZVar.f25487g) && C8600oh.m42078a(this.f25488h, iZVar.f25488h) && C8600oh.m42078a(this.f25489i, iZVar.f25489i) && C8600oh.m42078a(this.f25490j, iZVar.f25490j) && C8600oh.m42078a(this.f25491k, iZVar.f25491k) && this.f25481a.f13107e == iZVar.f25481a.f13107e;
    }

    public boolean equals(Object obj) {
        if (obj instanceof C7660iZ) {
            C7660iZ iZVar = (C7660iZ) obj;
            if (this.f25481a.equals(iZVar.f25481a) && m44227a(iZVar)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int hashCode = this.f25482b.hashCode();
        int hashCode2 = this.f25484d.hashCode();
        int hashCode3 = this.f25485e.hashCode();
        int hashCode4 = (this.f25487g.hashCode() + ((this.f25486f.hashCode() + ((hashCode3 + ((hashCode2 + ((hashCode + ((this.f25481a.hashCode() + 527) * 31)) * 31)) * 31)) * 31)) * 31)) * 31;
        Proxy proxy = this.f25488h;
        int i = 0;
        int hashCode5 = (hashCode4 + (proxy != null ? proxy.hashCode() : 0)) * 31;
        SSLSocketFactory sSLSocketFactory = this.f25489i;
        int hashCode6 = (hashCode5 + (sSLSocketFactory != null ? sSLSocketFactory.hashCode() : 0)) * 31;
        HostnameVerifier hostnameVerifier = this.f25490j;
        int hashCode7 = (hashCode6 + (hostnameVerifier != null ? hostnameVerifier.hashCode() : 0)) * 31;
        C8563nx nxVar = this.f25491k;
        if (nxVar != null) {
            i = nxVar.hashCode();
        }
        return hashCode7 + i;
    }

    public String toString() {
        Object obj;
        StringBuilder a = C7565hQ.m44562a("Address{");
        a.append(this.f25481a.f13106d);
        a.append(C16737c.f52579I);
        a.append(this.f25481a.f13107e);
        if (this.f25488h != null) {
            a.append(", proxy=");
            obj = this.f25488h;
        } else {
            a.append(", proxySelector=");
            obj = this.f25487g;
        }
        a.append(obj);
        a.append(C2794j.f5766d);
        return a.toString();
    }
}
