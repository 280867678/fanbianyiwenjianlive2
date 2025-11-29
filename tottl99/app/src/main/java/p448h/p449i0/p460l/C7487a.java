package p448h.p449i0.p460l;

import java.io.IOException;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.SocketAddress;
import java.net.URI;
import java.util.List;
import p423f.p427s.C7142k;

/* renamed from: h.i0.l.a */
/* loaded from: classes2.dex */
public final class C7487a extends ProxySelector {

    /* renamed from: a */
    public static final C7487a f27262a = new C7487a();

    private C7487a() {
    }

    @Override // java.net.ProxySelector
    public void connectFailed(URI uri, SocketAddress socketAddress, IOException iOException) {
    }

    @Override // java.net.ProxySelector
    public List<Proxy> select(URI uri) {
        List<Proxy> m30481b;
        if (uri != null) {
            m30481b = C7142k.m30481b(Proxy.NO_PROXY);
            return m30481b;
        }
        throw new IllegalArgumentException("uri must not be null".toString());
    }
}
