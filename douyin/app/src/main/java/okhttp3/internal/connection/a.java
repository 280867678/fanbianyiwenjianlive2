package okhttp3.internal.connection;

import java.io.IOException;
import okhttp3.b0;
import okhttp3.d0;
import okhttp3.i0.g.g;
import okhttp3.w;
import okhttp3.z;

/* compiled from: ConnectInterceptor.java */
/* loaded from: classes2.dex */
public final class a implements w {

    /* renamed from: a  reason: collision with root package name */
    public final z f10442a;

    public a(z zVar) {
        this.f10442a = zVar;
    }

    @Override // okhttp3.w
    public d0 a(w.a aVar) throws IOException {
        g gVar = (g) aVar;
        b0 x = gVar.x();
        f g = gVar.g();
        return gVar.a(x, g, g.a(this.f10442a, aVar, !x.e().equals("GET")), g.c());
    }
}
