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
    private static final List<Proxy> f12790a = Arrays.asList(Proxy.NO_PROXY);

    /* renamed from: b */
    private final ProxySelector f12791b;

    /* renamed from: c */
    private final String f12792c;

    /* renamed from: d */
    private final int f12793d;

    IgnoreHostProxySelector(ProxySelector proxySelector, String str, int i) {
        this.f12791b = (ProxySelector) C2032n.m23962a(proxySelector);
        this.f12792c = (String) C2032n.m23962a(str);
        this.f12793d = i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m23971a(String str, int i) {
        ProxySelector.setDefault(new IgnoreHostProxySelector(ProxySelector.getDefault(), str, i));
    }

    @Override // java.net.ProxySelector
    public List<Proxy> select(URI uri) {
        return this.f12792c.equals(uri.getHost()) && this.f12793d == uri.getPort() ? f12790a : this.f12791b.select(uri);
    }

    @Override // java.net.ProxySelector
    public void connectFailed(URI uri, SocketAddress socketAddress, IOException iOException) {
        this.f12791b.connectFailed(uri, socketAddress, iOException);
    }
}
