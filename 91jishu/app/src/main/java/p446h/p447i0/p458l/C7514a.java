package p446h.p447i0.p458l;

import java.io.IOException;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.SocketAddress;
import java.net.URI;
import java.util.List;
import p421f.p425s.C7169k;

/* renamed from: h.i0.l.a */
/* loaded from: classes2.dex */
public final class C7514a extends ProxySelector {

    /* renamed from: a */
    public static final C7514a f30111a = new C7514a();

    private C7514a() {
    }

    @Override // java.net.ProxySelector
    public void connectFailed(URI uri, SocketAddress socketAddress, IOException iOException) {
    }

    @Override // java.net.ProxySelector
    public List<Proxy> select(URI uri) {
        List<Proxy> m1985b;
        if (uri != null) {
            m1985b = C7169k.m1985b(Proxy.NO_PROXY);
            return m1985b;
        }
        throw new IllegalArgumentException("uri must not be null".toString());
    }
}
