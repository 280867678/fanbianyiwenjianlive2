package com.danikula.videocache;

import java.io.IOException;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.SocketAddress;
import java.net.URI;
import java.util.Arrays;
import java.util.List;

/* renamed from: com.danikula.videocache.l */
/* loaded from: classes2.dex */
class C4470l extends ProxySelector {

    /* renamed from: a */
    private static final List<Proxy> f13062a = Arrays.asList(Proxy.NO_PROXY);

    /* renamed from: b */
    private final ProxySelector f13063b;

    /* renamed from: c */
    private final String f13064c;

    /* renamed from: d */
    private final int f13065d;

    C4470l(ProxySelector proxySelector, String str, int i) {
        this.f13063b = (ProxySelector) C4475o.m55617a(proxySelector);
        this.f13064c = (String) C4475o.m55617a(str);
        this.f13065d = i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m55626a(String str, int i) {
        ProxySelector.setDefault(new C4470l(ProxySelector.getDefault(), str, i));
    }

    @Override // java.net.ProxySelector
    public List<Proxy> select(URI uri) {
        return this.f13064c.equals(uri.getHost()) && this.f13065d == uri.getPort() ? f13062a : this.f13063b.select(uri);
    }

    @Override // java.net.ProxySelector
    public void connectFailed(URI uri, SocketAddress socketAddress, IOException iOException) {
        this.f13063b.connectFailed(uri, socketAddress, iOException);
    }
}
