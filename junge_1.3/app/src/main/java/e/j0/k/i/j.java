package e.j0.k.i;

import d.j.b.d;
import e.b0;
import java.util.List;
import javax.net.ssl.SSLSocket;

/* loaded from: classes.dex */
public final class j implements k {

    /* renamed from: a  reason: collision with root package name */
    public k f3365a;

    /* renamed from: b  reason: collision with root package name */
    public final a f3366b;

    /* loaded from: classes.dex */
    public interface a {
        boolean a(SSLSocket sSLSocket);

        k b(SSLSocket sSLSocket);
    }

    public j(a aVar) {
        d.d(aVar, "socketAdapterFactory");
        this.f3366b = aVar;
    }

    @Override // e.j0.k.i.k
    public boolean a(SSLSocket sSLSocket) {
        d.d(sSLSocket, "sslSocket");
        return this.f3366b.a(sSLSocket);
    }

    @Override // e.j0.k.i.k
    public String b(SSLSocket sSLSocket) {
        d.d(sSLSocket, "sslSocket");
        k e2 = e(sSLSocket);
        if (e2 != null) {
            return e2.b(sSLSocket);
        }
        return null;
    }

    @Override // e.j0.k.i.k
    public boolean c() {
        return true;
    }

    @Override // e.j0.k.i.k
    public void d(SSLSocket sSLSocket, String str, List<? extends b0> list) {
        d.d(sSLSocket, "sslSocket");
        d.d(list, "protocols");
        k e2 = e(sSLSocket);
        if (e2 != null) {
            e2.d(sSLSocket, str, list);
        }
    }

    public final synchronized k e(SSLSocket sSLSocket) {
        if (this.f3365a == null && this.f3366b.a(sSLSocket)) {
            this.f3365a = this.f3366b.b(sSLSocket);
        }
        return this.f3365a;
    }
}
