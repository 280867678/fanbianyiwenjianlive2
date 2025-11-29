package p451h.p452k0.p463l;

import java.io.IOException;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.SocketAddress;
import java.net.URI;
import java.util.List;
import p426f.p430s.C7511k;

/* renamed from: h.k0.l.a */
/* loaded from: classes2.dex */
public final class C7862a extends ProxySelector {

    /* renamed from: a */
    public static final C7862a f30874a = new C7862a();

    private C7862a() {
    }

    @Override // java.net.ProxySelector
    public void connectFailed(URI uri, SocketAddress socketAddress, IOException iOException) {
    }

    @Override // java.net.ProxySelector
    public List<Proxy> select(URI uri) {
        List<Proxy> m2105b;
        if (uri != null) {
            m2105b = C7511k.m2105b(Proxy.NO_PROXY);
            return m2105b;
        }
        throw new IllegalArgumentException("uri must not be null".toString());
    }
}
