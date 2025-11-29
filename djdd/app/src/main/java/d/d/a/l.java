package d.d.a;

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
    private static final List<Proxy> f7711d = Arrays.asList(Proxy.NO_PROXY);

    /* renamed from: a  reason: collision with root package name */
    private final ProxySelector f7712a;

    /* renamed from: b  reason: collision with root package name */
    private final String f7713b;

    /* renamed from: c  reason: collision with root package name */
    private final int f7714c;

    l(ProxySelector proxySelector, String str, int i2) {
        this.f7712a = (ProxySelector) o.a(proxySelector);
        this.f7713b = (String) o.a(str);
        this.f7714c = i2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(String str, int i2) {
        ProxySelector.setDefault(new l(ProxySelector.getDefault(), str, i2));
    }

    @Override // java.net.ProxySelector
    public void connectFailed(URI uri, SocketAddress socketAddress, IOException iOException) {
        this.f7712a.connectFailed(uri, socketAddress, iOException);
    }

    @Override // java.net.ProxySelector
    public List<Proxy> select(URI uri) {
        return this.f7713b.equals(uri.getHost()) && this.f7714c == uri.getPort() ? f7711d : this.f7712a.select(uri);
    }
}
