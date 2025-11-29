package com.danikula.videocache;

import java.io.IOException;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.SocketAddress;
import java.net.URI;
import java.util.Arrays;
import java.util.List;

/* compiled from: IgnoreHostProxySelector.java */
/* loaded from: classes.dex */
class l extends ProxySelector {

    /* renamed from: d  reason: collision with root package name */
    private static final List<Proxy> f4356d = Arrays.asList(Proxy.NO_PROXY);

    /* renamed from: a  reason: collision with root package name */
    private final ProxySelector f4357a;

    /* renamed from: b  reason: collision with root package name */
    private final String f4358b;

    /* renamed from: c  reason: collision with root package name */
    private final int f4359c;

    l(ProxySelector proxySelector, String str, int i) {
        this.f4357a = (ProxySelector) n.a(proxySelector);
        this.f4358b = (String) n.a(str);
        this.f4359c = i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(String str, int i) {
        ProxySelector.setDefault(new l(ProxySelector.getDefault(), str, i));
    }

    @Override // java.net.ProxySelector
    public void connectFailed(URI uri, SocketAddress socketAddress, IOException iOException) {
        this.f4357a.connectFailed(uri, socketAddress, iOException);
    }

    @Override // java.net.ProxySelector
    public List<Proxy> select(URI uri) {
        return this.f4358b.equals(uri.getHost()) && this.f4359c == uri.getPort() ? f4356d : this.f4357a.select(uri);
    }
}
