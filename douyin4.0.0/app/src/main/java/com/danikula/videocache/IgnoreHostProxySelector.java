package com.danikula.videocache;

import java.io.IOException;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.SocketAddress;
import java.net.URI;
import java.util.Arrays;
import java.util.List;

/* renamed from: com.danikula.videocache.l */
/* loaded from: classes.dex */
class IgnoreHostProxySelector extends ProxySelector {

    /* renamed from: a */
    private static final List<Proxy> f14728a = Arrays.asList(Proxy.NO_PROXY);

    /* renamed from: b */
    private final ProxySelector f14729b;

    /* renamed from: c */
    private final String f14730c;

    /* renamed from: d */
    private final int f14731d;

    IgnoreHostProxySelector(ProxySelector proxySelector, String str, int i) {
        this.f14729b = (ProxySelector) C2380n.m26645a(proxySelector);
        this.f14730c = (String) C2380n.m26645a(str);
        this.f14731d = i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m26654a(String str, int i) {
        ProxySelector.setDefault(new IgnoreHostProxySelector(ProxySelector.getDefault(), str, i));
    }

    @Override // java.net.ProxySelector
    public List<Proxy> select(URI uri) {
        return this.f14730c.equals(uri.getHost()) && this.f14731d == uri.getPort() ? f14728a : this.f14729b.select(uri);
    }

    @Override // java.net.ProxySelector
    public void connectFailed(URI uri, SocketAddress socketAddress, IOException iOException) {
        this.f14729b.connectFailed(uri, socketAddress, iOException);
    }
}
