package com.danikula.videocache;

import java.io.IOException;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.SocketAddress;
import java.net.URI;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public class IgnoreHostProxySelector extends ProxySelector {

    /* renamed from: a */
    public static final List<Proxy> f12589a = Collections.singletonList(Proxy.NO_PROXY);

    /* renamed from: b */
    public final ProxySelector f12590b;

    /* renamed from: c */
    public final String f12591c;

    /* renamed from: d */
    public final int f12592d;

    public IgnoreHostProxySelector(ProxySelector proxySelector, String str, int i) {
        Preconditions.m31714a(proxySelector);
        this.f12590b = proxySelector;
        Preconditions.m31714a(str);
        this.f12591c = str;
        this.f12592d = i;
    }

    /* renamed from: a */
    public static void m31722a(String str, int i) {
        ProxySelector.setDefault(new IgnoreHostProxySelector(ProxySelector.getDefault(), str, i));
    }

    @Override // java.net.ProxySelector
    public void connectFailed(URI uri, SocketAddress socketAddress, IOException iOException) {
        this.f12590b.connectFailed(uri, socketAddress, iOException);
    }

    @Override // java.net.ProxySelector
    public List<Proxy> select(URI uri) {
        return this.f12591c.equals(uri.getHost()) && this.f12592d == uri.getPort() ? f12589a : this.f12590b.select(uri);
    }
}
