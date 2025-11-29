package p063c.p099g.p100a;

import java.io.IOException;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.SocketAddress;
import java.net.URI;
import java.util.Arrays;
import java.util.List;

/* renamed from: c.g.a.j */
/* loaded from: classes.dex */
class C1503j extends ProxySelector {

    /* renamed from: a */
    private static final List<Proxy> f6956a = Arrays.asList(Proxy.NO_PROXY);

    /* renamed from: b */
    private final ProxySelector f6957b;

    /* renamed from: c */
    private final String f6958c;

    /* renamed from: d */
    private final int f6959d;

    C1503j(ProxySelector proxySelector, String str, int i) {
        this.f6957b = (ProxySelector) C1508m.m20502d(proxySelector);
        this.f6958c = (String) C1508m.m20502d(str);
        this.f6959d = i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m20514a(String str, int i) {
        ProxySelector.setDefault(new C1503j(ProxySelector.getDefault(), str, i));
    }

    @Override // java.net.ProxySelector
    public void connectFailed(URI uri, SocketAddress socketAddress, IOException iOException) {
        this.f6957b.connectFailed(uri, socketAddress, iOException);
    }

    @Override // java.net.ProxySelector
    public List<Proxy> select(URI uri) {
        return this.f6958c.equals(uri.getHost()) && this.f6959d == uri.getPort() ? f6956a : this.f6957b.select(uri);
    }
}
