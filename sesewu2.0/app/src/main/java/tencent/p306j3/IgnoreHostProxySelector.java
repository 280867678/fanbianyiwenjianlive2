package tencent.p306j3;

import java.io.IOException;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.SocketAddress;
import java.net.URI;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* renamed from: tencent.j3.j */
/* loaded from: classes.dex */
public class IgnoreHostProxySelector extends ProxySelector {

    /* renamed from: d */
    public static final List<Proxy> f11403d = Collections.singletonList(Proxy.NO_PROXY);

    /* renamed from: a */
    public final ProxySelector f11404a;

    /* renamed from: b */
    public final String f11405b;

    /* renamed from: c */
    public final int f11406c;

    public IgnoreHostProxySelector(ProxySelector proxySelector, String str, int i) {
        Objects.requireNonNull(proxySelector);
        this.f11404a = proxySelector;
        Objects.requireNonNull(str);
        this.f11405b = str;
        this.f11406c = i;
    }

    @Override // java.net.ProxySelector
    public void connectFailed(URI uri, SocketAddress socketAddress, IOException iOException) {
        this.f11404a.connectFailed(uri, socketAddress, iOException);
    }

    @Override // java.net.ProxySelector
    public List<Proxy> select(URI uri) {
        return this.f11405b.equals(uri.getHost()) && this.f11406c == uri.getPort() ? f11403d : this.f11404a.select(uri);
    }
}
