package p067e.p157g.p158a;

import java.io.IOException;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.SocketAddress;
import java.net.URI;
import java.util.Arrays;
import java.util.List;

/* renamed from: e.g.a.j */
/* loaded from: classes.dex */
public class IgnoreHostProxySelector extends ProxySelector {

    /* renamed from: d */
    public static final List<Proxy> f13308d = Arrays.asList(Proxy.NO_PROXY);

    /* renamed from: a */
    public final ProxySelector f13309a;

    /* renamed from: b */
    public final String f13310b;

    /* renamed from: c */
    public final int f13311c;

    public IgnoreHostProxySelector(ProxySelector proxySelector, String str, int i) {
        Preconditions.m8905a(proxySelector);
        this.f13309a = proxySelector;
        Preconditions.m8905a(str);
        this.f13310b = str;
        this.f13311c = i;
    }

    /* renamed from: a */
    public static void m8913a(String str, int i) {
        ProxySelector.setDefault(new IgnoreHostProxySelector(ProxySelector.getDefault(), str, i));
    }

    @Override // java.net.ProxySelector
    public void connectFailed(URI uri, SocketAddress socketAddress, IOException iOException) {
        this.f13309a.connectFailed(uri, socketAddress, iOException);
    }

    @Override // java.net.ProxySelector
    public List<Proxy> select(URI uri) {
        return this.f13310b.equals(uri.getHost()) && this.f13311c == uri.getPort() ? f13308d : this.f13309a.select(uri);
    }
}
