package okhttp3.i0;

import java.io.IOException;
import java.net.Socket;
import javax.annotation.Nullable;
import javax.net.ssl.SSLSocket;
import okhttp3.b0;
import okhttp3.d0;
import okhttp3.e;
import okhttp3.f0;
import okhttp3.internal.connection.c;
import okhttp3.internal.connection.d;
import okhttp3.internal.connection.f;
import okhttp3.k;
import okhttp3.l;
import okhttp3.u;
import okhttp3.z;

/* compiled from: Internal.java */
/* loaded from: classes2.dex */
public abstract class a {

    /* renamed from: a  reason: collision with root package name */
    public static a f10347a;

    public static void a() {
        new z();
    }

    public abstract int a(d0.a aVar);

    @Nullable
    public abstract IOException a(e eVar, @Nullable IOException iOException);

    public abstract Socket a(k kVar, okhttp3.a aVar, f fVar);

    public abstract e a(z zVar, b0 b0Var);

    public abstract c a(k kVar, okhttp3.a aVar, f fVar, f0 f0Var);

    public abstract d a(k kVar);

    public abstract f a(e eVar);

    public abstract void a(l lVar, SSLSocket sSLSocket, boolean z);

    public abstract void a(u.a aVar, String str);

    public abstract void a(u.a aVar, String str, String str2);

    public abstract void a(z.b bVar, okhttp3.i0.e.f fVar);

    public abstract boolean a(IllegalArgumentException illegalArgumentException);

    public abstract boolean a(okhttp3.a aVar, okhttp3.a aVar2);

    public abstract boolean a(k kVar, c cVar);

    public abstract void b(k kVar, c cVar);
}
