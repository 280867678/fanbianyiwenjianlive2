package g.k0.h;

import g.c0;
import g.e0;
import g.k0.i.g;
import g.w;
import g.z;
import java.io.IOException;

/* compiled from: ConnectInterceptor.java */
/* loaded from: classes.dex */
public final class a implements w {

    /* renamed from: a  reason: collision with root package name */
    public final z f11963a;

    public a(z zVar) {
        this.f11963a = zVar;
    }

    @Override // g.w
    public e0 a(w.a aVar) throws IOException {
        g gVar = (g) aVar;
        c0 W = gVar.W();
        g g2 = gVar.g();
        return gVar.a(W, g2, g2.a(this.f11963a, aVar, !W.e().equals("GET")), g2.c());
    }
}
