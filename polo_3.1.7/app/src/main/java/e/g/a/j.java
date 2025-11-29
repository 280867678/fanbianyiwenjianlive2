package e.g.a;

import java.io.IOException;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.SocketAddress;
import java.net.URI;
import java.util.Arrays;
import java.util.List;

/* compiled from: IgnoreHostProxySelector.java */
/* loaded from: classes.dex */
public class j extends ProxySelector {

    /* renamed from: d  reason: collision with root package name */
    public static final List<Proxy> f8827d = Arrays.asList(Proxy.NO_PROXY);

    /* renamed from: a  reason: collision with root package name */
    public final ProxySelector f8828a;

    /* renamed from: b  reason: collision with root package name */
    public final String f8829b;

    /* renamed from: c  reason: collision with root package name */
    public final int f8830c;

    public j(ProxySelector proxySelector, String str, int i2) {
        l.a(proxySelector);
        this.f8828a = proxySelector;
        l.a(str);
        this.f8829b = str;
        this.f8830c = i2;
    }

    public static void a(String str, int i2) {
        ProxySelector.setDefault(new j(ProxySelector.getDefault(), str, i2));
    }

    @Override // java.net.ProxySelector
    public void connectFailed(URI uri, SocketAddress socketAddress, IOException iOException) {
        this.f8828a.connectFailed(uri, socketAddress, iOException);
    }

    @Override // java.net.ProxySelector
    public List<Proxy> select(URI uri) {
        return this.f8829b.equals(uri.getHost()) && this.f8830c == uri.getPort() ? f8827d : this.f8828a.select(uri);
    }
}
