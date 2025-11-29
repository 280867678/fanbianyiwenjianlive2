package e.j0.k.i;

import d.j.b.d;
import e.b0;
import e.j0.k.c;
import e.j0.k.h;
import e.j0.k.i.j;
import java.util.ArrayList;
import java.util.List;
import javax.net.ssl.SSLSocket;
import org.bouncycastle.jsse.BCSSLParameters;
import org.bouncycastle.jsse.BCSSLSocket;

/* loaded from: classes.dex */
public final class g implements k {

    /* renamed from: a  reason: collision with root package name */
    public static final j.a f3360a = new a();

    /* loaded from: classes.dex */
    public static final class a implements j.a {
        @Override // e.j0.k.i.j.a
        public boolean a(SSLSocket sSLSocket) {
            d.d(sSLSocket, "sslSocket");
            c.a aVar = c.f3325f;
            return c.f3324e && (sSLSocket instanceof BCSSLSocket);
        }

        @Override // e.j0.k.i.j.a
        public k b(SSLSocket sSLSocket) {
            d.d(sSLSocket, "sslSocket");
            return new g();
        }
    }

    @Override // e.j0.k.i.k
    public boolean a(SSLSocket sSLSocket) {
        d.d(sSLSocket, "sslSocket");
        return sSLSocket instanceof BCSSLSocket;
    }

    @Override // e.j0.k.i.k
    public String b(SSLSocket sSLSocket) {
        d.d(sSLSocket, "sslSocket");
        String applicationProtocol = ((BCSSLSocket) sSLSocket).getApplicationProtocol();
        if (applicationProtocol != null && (applicationProtocol.hashCode() != 0 || !applicationProtocol.equals(""))) {
            return applicationProtocol;
        }
        return null;
    }

    @Override // e.j0.k.i.k
    public boolean c() {
        c.a aVar = c.f3325f;
        return c.f3324e;
    }

    @Override // e.j0.k.i.k
    public void d(SSLSocket sSLSocket, String str, List<? extends b0> list) {
        d.d(sSLSocket, "sslSocket");
        d.d(list, "protocols");
        if (a(sSLSocket)) {
            BCSSLSocket bCSSLSocket = (BCSSLSocket) sSLSocket;
            BCSSLParameters parameters = bCSSLSocket.getParameters();
            d.c(parameters, "sslParameters");
            Object[] array = ((ArrayList) h.f3345c.a(list)).toArray(new String[0]);
            if (array != null) {
                parameters.setApplicationProtocols((String[]) array);
                bCSSLSocket.setParameters(parameters);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
        }
    }
}
