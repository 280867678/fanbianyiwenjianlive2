package e.j0.k.i;

import d.j.b.d;
import e.j0.k.i.f;
import e.j0.k.i.j;
import javax.net.ssl.SSLSocket;

/* loaded from: classes.dex */
public final class e implements j.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f3352a;

    public e(String str) {
        this.f3352a = str;
    }

    @Override // e.j0.k.i.j.a
    public boolean a(SSLSocket sSLSocket) {
        d.d(sSLSocket, "sslSocket");
        String name = sSLSocket.getClass().getName();
        d.c(name, "sslSocket.javaClass.name");
        return d.m.e.v(name, this.f3352a + '.', false, 2);
    }

    @Override // e.j0.k.i.j.a
    public k b(SSLSocket sSLSocket) {
        d.d(sSLSocket, "sslSocket");
        f.a aVar = f.f3354g;
        Class<?> cls = sSLSocket.getClass();
        Class<?> cls2 = cls;
        while (cls2 != null && (!d.a(cls2.getSimpleName(), "OpenSSLSocketImpl"))) {
            cls2 = cls2.getSuperclass();
            if (cls2 == null) {
                throw new AssertionError("No OpenSSLSocketImpl superclass of socket of type " + cls);
            }
        }
        d.b(cls2);
        return new f(cls2);
    }
}
