package com.squareup.okhttp;

import com.squareup.okhttp.internal.p331a.C11857l;
import java.net.InetSocketAddress;
import java.net.Proxy;

/* renamed from: com.squareup.okhttp.w */
/* loaded from: classes5.dex */
public final class C11962w {

    /* renamed from: a */
    final C11810a f40720a;

    /* renamed from: b */
    final Proxy f40721b;

    /* renamed from: c */
    final InetSocketAddress f40722c;

    /* renamed from: d */
    final String f40723d;

    public C11962w(C11810a aVar, Proxy proxy, InetSocketAddress inetSocketAddress, String str) {
        if (aVar == null) {
            throw new NullPointerException("address == null");
        } else if (proxy == null) {
            throw new NullPointerException("proxy == null");
        } else if (inetSocketAddress == null) {
            throw new NullPointerException("inetSocketAddress == null");
        } else if (str != null) {
            this.f40720a = aVar;
            this.f40721b = proxy;
            this.f40722c = inetSocketAddress;
            this.f40723d = str;
        } else {
            throw new NullPointerException("tlsVersion == null");
        }
    }

    /* renamed from: a */
    public C11810a m31881a() {
        return this.f40720a;
    }

    /* renamed from: b */
    public Proxy m31880b() {
        return this.f40721b;
    }

    /* renamed from: c */
    public InetSocketAddress m31879c() {
        return this.f40722c;
    }

    /* renamed from: d */
    public String m31878d() {
        return this.f40723d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public boolean m31877e() {
        return !this.f40723d.equals(C11857l.f40267b);
    }

    /* renamed from: f */
    public boolean m31876f() {
        return this.f40720a.f40091e != null && this.f40721b.type() == Proxy.Type.HTTP;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C11962w)) {
            return false;
        }
        C11962w wVar = (C11962w) obj;
        return this.f40720a.equals(wVar.f40720a) && this.f40721b.equals(wVar.f40721b) && this.f40722c.equals(wVar.f40722c) && this.f40723d.equals(wVar.f40723d);
    }

    public int hashCode() {
        return ((((((527 + this.f40720a.hashCode()) * 31) + this.f40721b.hashCode()) * 31) + this.f40722c.hashCode()) * 31) + this.f40723d.hashCode();
    }
}
