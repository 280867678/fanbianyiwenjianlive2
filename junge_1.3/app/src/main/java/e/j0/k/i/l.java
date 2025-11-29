package e.j0.k.i;

import d.j.b.c;
import d.j.b.d;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;

/* loaded from: classes.dex */
public final class l extends f {
    public static final a h = new a(null);

    /* loaded from: classes.dex */
    public static final class a {
        public a(c cVar) {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(Class<? super SSLSocket> cls, Class<? super SSLSocketFactory> cls2, Class<?> cls3) {
        super(cls);
        d.d(cls, "sslSocketClass");
        d.d(cls2, "sslSocketFactoryClass");
        d.d(cls3, "paramClass");
    }
}
