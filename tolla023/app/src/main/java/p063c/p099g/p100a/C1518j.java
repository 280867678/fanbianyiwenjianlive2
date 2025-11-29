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
class C1518j extends ProxySelector {

    /* renamed from: a */
    private static final List<Proxy> f6961a = Arrays.asList(Proxy.NO_PROXY);

    /* renamed from: b */
    private final ProxySelector f6962b;

    /* renamed from: c */
    private final String f6963c;

    /* renamed from: d */
    private final int f6964d;

    C1518j(ProxySelector proxySelector, String str, int i) {
        this.f6962b = (ProxySelector) C1523m.m21532d(proxySelector);
        this.f6963c = (String) C1523m.m21532d(str);
        this.f6964d = i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m21544a(String str, int i) {
        ProxySelector.setDefault(new C1518j(ProxySelector.getDefault(), str, i));
    }

    @Override // java.net.ProxySelector
    public void connectFailed(URI uri, SocketAddress socketAddress, IOException iOException) {
        this.f6962b.connectFailed(uri, socketAddress, iOException);
    }

    @Override // java.net.ProxySelector
    public List<Proxy> select(URI uri) {
        return this.f6963c.equals(uri.getHost()) && this.f6964d == uri.getPort() ? f6961a : this.f6962b.select(uri);
    }
}
