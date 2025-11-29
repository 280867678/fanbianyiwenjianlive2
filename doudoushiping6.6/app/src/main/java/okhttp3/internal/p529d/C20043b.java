package okhttp3.internal.p529d;

import java.io.IOException;
import java.net.ProtocolException;
import okhttp3.AbstractC20158w;
import okhttp3.C19971ab;
import okhttp3.C19977ad;
import okhttp3.internal.C20026c;
import okhttp3.internal.connection.C20034c;
import okhttp3.internal.connection.C20039f;
import okio.AbstractC20177d;
import okio.AbstractC20180g;
import okio.AbstractC20203v;
import okio.C20173c;
import okio.C20188o;
import org.eclipse.jetty.http.C20551j;

/* renamed from: okhttp3.internal.d.b */
/* loaded from: classes.dex */
public final class C20043b implements AbstractC20158w {

    /* renamed from: a */
    private final boolean f61766a;

    public C20043b(boolean z) {
        this.f61766a = z;
    }

    @Override // okhttp3.AbstractC20158w
    public C19977ad intercept(AbstractC20158w.AbstractC20159a aVar) throws IOException {
        C19977ad adVar;
        C20050g gVar = (C20050g) aVar;
        AbstractC20045c h = gVar.m8206h();
        C20039f g = gVar.m8207g();
        C20034c cVar = (C20034c) gVar.mo7633b();
        C19971ab a = gVar.mo7636a();
        long currentTimeMillis = System.currentTimeMillis();
        gVar.m8205i().m7773c(gVar.mo7631c());
        h.mo8096a(a);
        gVar.m8205i().m7781a(gVar.mo7631c(), a);
        C19977ad.C19978a aVar2 = null;
        if (C20049f.m8211c(a.m8569b()) && a.m8566d() != null) {
            if (C20551j.f63431f.equalsIgnoreCase(a.m8570a("Expect"))) {
                h.mo8097a();
                gVar.m8205i().m7771e(gVar.mo7631c());
                aVar2 = h.mo8092a(true);
            }
            if (aVar2 == null) {
                gVar.m8205i().m7772d(gVar.mo7631c());
                C20044a aVar3 = new C20044a(h.mo8095a(a, a.m8566d().contentLength()));
                AbstractC20177d a2 = C20188o.m7402a(aVar3);
                a.m8566d().writeTo(a2);
                a2.close();
                gVar.m8205i().m7788a(gVar.mo7631c(), aVar3.f61767a);
            } else if (!cVar.m8274f()) {
                g.m8245e();
            }
        }
        h.mo8091b();
        if (aVar2 == null) {
            gVar.m8205i().m7771e(gVar.mo7631c());
            aVar2 = h.mo8092a(false);
        }
        C19977ad a3 = aVar2.m8514a(a).m8511a(g.m8247c().mo7873c()).m8519a(currentTimeMillis).m8509b(System.currentTimeMillis()).m8521a();
        int c = a3.m8536c();
        if (c == 100) {
            a3 = h.mo8092a(false).m8514a(a).m8511a(g.m8247c().mo7873c()).m8519a(currentTimeMillis).m8509b(System.currentTimeMillis()).m8521a();
            c = a3.m8536c();
        }
        gVar.m8205i().m7780a(gVar.mo7631c(), a3);
        if (!this.f61766a || c != 101) {
            adVar = a3.m8530i().m8512a(h.mo8094a(a3)).m8521a();
        } else {
            adVar = a3.m8530i().m8512a(C20026c.f61676c).m8521a();
        }
        if ("close".equalsIgnoreCase(adVar.m8542a().m8570a("Connection")) || "close".equalsIgnoreCase(adVar.m8537b("Connection"))) {
            g.m8245e();
        }
        if ((c != 204 && c != 205) || adVar.m8531h().mo343b() <= 0) {
            return adVar;
        }
        throw new ProtocolException("HTTP " + c + " had non-zero Content-Length: " + adVar.m8531h().mo343b());
    }

    /* renamed from: okhttp3.internal.d.b$a */
    /* loaded from: classes.dex */
    static final class C20044a extends AbstractC20180g {

        /* renamed from: a */
        long f61767a;

        C20044a(AbstractC20203v vVar) {
            super(vVar);
        }

        @Override // okio.AbstractC20180g, okio.AbstractC20203v
        public void write(C20173c cVar, long j) throws IOException {
            super.write(cVar, j);
            this.f61767a += j;
        }
    }
}
