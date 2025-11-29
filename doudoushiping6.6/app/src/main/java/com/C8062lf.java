package com;

import com.alipay.sdk.util.C2794j;
import java.net.InetSocketAddress;
import java.net.Proxy;

/* compiled from: ۖۖۖۖۢۖۢۖۢۖۖۖۢۢۢۢۖۢۢۢۖۖۢۢۖۢۖۖۖۢ */
/* renamed from: com.lf */
/* loaded from: classes6.dex */
public final class C8062lf {

    /* renamed from: a */
    public final C7660iZ f26228a;

    /* renamed from: b */
    public final Proxy f26229b;

    /* renamed from: c */
    public final InetSocketAddress f26230c;

    public C8062lf(C7660iZ iZVar, Proxy proxy, InetSocketAddress inetSocketAddress) {
        if (iZVar == null) {
            throw new NullPointerException("address == null");
        } else if (proxy == null) {
            throw new NullPointerException("proxy == null");
        } else if (inetSocketAddress != null) {
            this.f26228a = iZVar;
            this.f26229b = proxy;
            this.f26230c = inetSocketAddress;
        } else {
            throw new NullPointerException("inetSocketAddress == null");
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C8062lf)) {
            return false;
        }
        C8062lf lfVar = (C8062lf) obj;
        return this.f26228a.equals(lfVar.f26228a) && this.f26229b.equals(lfVar.f26229b) && this.f26230c.equals(lfVar.f26230c);
    }

    public int hashCode() {
        int hashCode = this.f26229b.hashCode();
        return this.f26230c.hashCode() + ((hashCode + ((this.f26228a.hashCode() + 527) * 31)) * 31);
    }

    public String toString() {
        StringBuilder a = C7565hQ.m44562a("Route{");
        a.append(this.f26230c);
        a.append(C2794j.f5766d);
        return a.toString();
    }
}
