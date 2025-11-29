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
class C1485j extends ProxySelector {

    /* renamed from: a */
    private static final List<Proxy> f6950a = Arrays.asList(Proxy.NO_PROXY);

    /* renamed from: b */
    private final ProxySelector f6951b;

    /* renamed from: c */
    private final String f6952c;

    /* renamed from: d */
    private final int f6953d;

    C1485j(ProxySelector proxySelector, String str, int i) {
        this.f6951b = (ProxySelector) C1490m.m7552d(proxySelector);
        this.f6952c = (String) C1490m.m7552d(str);
        this.f6953d = i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m7540a(String str, int i) {
        ProxySelector.setDefault(new C1485j(ProxySelector.getDefault(), str, i));
    }

    @Override // java.net.ProxySelector
    public void connectFailed(URI uri, SocketAddress socketAddress, IOException iOException) {
        this.f6951b.connectFailed(uri, socketAddress, iOException);
    }

    @Override // java.net.ProxySelector
    public List<Proxy> select(URI uri) {
        return this.f6952c.equals(uri.getHost()) && this.f6953d == uri.getPort() ? f6950a : this.f6951b.select(uri);
    }
}
