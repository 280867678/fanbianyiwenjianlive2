package e.j0.k.i;

import d.j.b.d;
import e.b0;
import e.j0.k.d;
import e.j0.k.h;
import e.j0.k.i.j;
import java.util.ArrayList;
import java.util.List;
import javax.net.ssl.SSLSocket;
import org.conscrypt.Conscrypt;

/* loaded from: classes.dex */
public final class i implements k {

    /* renamed from: a  reason: collision with root package name */
    public static final j.a f3364a = new a();

    /* loaded from: classes.dex */
    public static final class a implements j.a {
        @Override // e.j0.k.i.j.a
        public boolean a(SSLSocket sSLSocket) {
            d.d(sSLSocket, "sslSocket");
            d.a aVar = e.j0.k.d.f3328f;
            return e.j0.k.d.f3327e && Conscrypt.isConscrypt(sSLSocket);
        }

        @Override // e.j0.k.i.j.a
        public k b(SSLSocket sSLSocket) {
            d.j.b.d.d(sSLSocket, "sslSocket");
            return new i();
        }
    }

    @Override // e.j0.k.i.k
    public boolean a(SSLSocket sSLSocket) {
        d.j.b.d.d(sSLSocket, "sslSocket");
        return Conscrypt.isConscrypt(sSLSocket);
    }

    @Override // e.j0.k.i.k
    public String b(SSLSocket sSLSocket) {
        d.j.b.d.d(sSLSocket, "sslSocket");
        if (a(sSLSocket)) {
            return Conscrypt.getApplicationProtocol(sSLSocket);
        }
        return null;
    }

    @Override // e.j0.k.i.k
    public boolean c() {
        d.a aVar = e.j0.k.d.f3328f;
        return e.j0.k.d.f3327e;
    }

    @Override // e.j0.k.i.k
    public void d(SSLSocket sSLSocket, String str, List<? extends b0> list) {
        d.j.b.d.d(sSLSocket, "sslSocket");
        d.j.b.d.d(list, "protocols");
        if (a(sSLSocket)) {
            Conscrypt.setUseSessionTickets(sSLSocket, true);
            Object[] array = ((ArrayList) h.f3345c.a(list)).toArray(new String[0]);
            if (array != null) {
                Conscrypt.setApplicationProtocols(sSLSocket, (String[]) array);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
        }
    }
}
