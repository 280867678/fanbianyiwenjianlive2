package g.k0;

import g.c0;
import g.e;
import g.e0;
import g.g0;
import g.k;
import g.k0.f.f;
import g.k0.h.c;
import g.k0.h.d;
import g.k0.h.g;
import g.l;
import g.u;
import g.z;
import java.io.IOException;
import java.net.Socket;
import javax.annotation.Nullable;
import javax.net.ssl.SSLSocket;

/* compiled from: Internal.java */
/* loaded from: classes.dex */
public abstract class a {
    public static a instance;

    public static void a() {
        new z();
    }

    public abstract int a(e0.a aVar);

    public abstract e a(z zVar, c0 c0Var);

    public abstract c a(k kVar, g.a aVar, g gVar, g0 g0Var);

    public abstract d a(k kVar);

    public abstract g a(e eVar);

    @Nullable
    public abstract IOException a(e eVar, @Nullable IOException iOException);

    public abstract Socket a(k kVar, g.a aVar, g gVar);

    public abstract void a(l lVar, SSLSocket sSLSocket, boolean z);

    public abstract void a(u.a aVar, String str);

    public abstract void a(u.a aVar, String str, String str2);

    public abstract void a(z.b bVar, f fVar);

    public abstract boolean a(g.a aVar, g.a aVar2);

    public abstract boolean a(k kVar, c cVar);

    public abstract boolean a(IllegalArgumentException illegalArgumentException);

    public abstract void b(k kVar, c cVar);
}
