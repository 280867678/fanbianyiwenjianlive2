package okhttp3.internal.connection;

import java.io.IOException;
import okhttp3.AbstractC20158w;
import okhttp3.C19971ab;
import okhttp3.C19977ad;
import okhttp3.C20164z;
import okhttp3.internal.p529d.C20050g;

/* renamed from: okhttp3.internal.connection.a */
/* loaded from: classes.dex */
public final class C20032a implements AbstractC20158w {

    /* renamed from: a */
    public final C20164z f61715a;

    public C20032a(C20164z zVar) {
        this.f61715a = zVar;
    }

    @Override // okhttp3.AbstractC20158w
    public C19977ad intercept(AbstractC20158w.AbstractC20159a aVar) throws IOException {
        C20050g gVar = (C20050g) aVar;
        C19971ab a = gVar.mo7636a();
        C20039f g = gVar.m8207g();
        return gVar.m8208a(a, g, g.m8252a(this.f61715a, aVar, !a.m8569b().equals("GET")), g.m8247c());
    }
}
