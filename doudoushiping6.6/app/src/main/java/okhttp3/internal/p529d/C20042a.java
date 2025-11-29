package okhttp3.internal.p529d;

import java.io.IOException;
import java.util.List;
import okhttp3.AbstractC19973ac;
import okhttp3.AbstractC20141n;
import okhttp3.AbstractC20158w;
import okhttp3.C19971ab;
import okhttp3.C19977ad;
import okhttp3.C20139m;
import okhttp3.C20160x;
import okhttp3.internal.C20026c;
import okhttp3.internal.C20041d;
import okio.C20184k;
import okio.C20188o;
import org.eclipse.jetty.http.C20551j;
import org.eclipse.jetty.http.C20552k;

/* renamed from: okhttp3.internal.d.a */
/* loaded from: classes.dex */
public final class C20042a implements AbstractC20158w {

    /* renamed from: a */
    private final AbstractC20141n f61765a;

    public C20042a(AbstractC20141n nVar) {
        this.f61765a = nVar;
    }

    @Override // okhttp3.AbstractC20158w
    public C19977ad intercept(AbstractC20158w.AbstractC20159a aVar) throws IOException {
        C19971ab a = aVar.mo7636a();
        C19971ab.C19972a f = a.m8564f();
        AbstractC19973ac d = a.m8566d();
        if (d != null) {
            C20160x contentType = d.contentType();
            if (contentType != null) {
                f.m8557a("Content-Type", contentType.toString());
            }
            long contentLength = d.contentLength();
            if (contentLength != -1) {
                f.m8557a("Content-Length", Long.toString(contentLength));
                f.m8549b(C20552k.f63617g);
            } else {
                f.m8557a(C20552k.f63617g, C20551j.f63427b);
                f.m8549b("Content-Length");
            }
        }
        boolean z = false;
        if (a.m8570a("Host") == null) {
            f.m8557a("Host", C20026c.m8317a(a.m8572a(), false));
        }
        if (a.m8570a("Connection") == null) {
            f.m8557a("Connection", C20552k.f63461J);
        }
        if (a.m8570a("Accept-Encoding") == null && a.m8570a("Range") == null) {
            z = true;
            f.m8557a("Accept-Encoding", "gzip");
        }
        List<C20139m> a2 = this.f61765a.mo7812a(a.m8572a());
        if (!a2.isEmpty()) {
            f.m8557a("Cookie", m8239a(a2));
        }
        if (a.m8570a("User-Agent") == null) {
            f.m8557a("User-Agent", C20041d.m8240a());
        }
        C19977ad a3 = aVar.mo7634a(f.m8544d());
        C20048e.m8228a(this.f61765a, a.m8572a(), a3.m8532g());
        C19977ad.C19978a a4 = a3.m8530i().m8514a(a);
        if (z && "gzip".equalsIgnoreCase(a3.m8537b("Content-Encoding")) && C20048e.m8215d(a3)) {
            C20184k kVar = new C20184k(a3.m8531h().mo342c());
            a4.m8510a(a3.m8532g().m7738d().m7727c("Content-Encoding").m7727c("Content-Length").m7735a());
            a4.m8512a(new C20051h(a3.m8537b("Content-Type"), -1L, C20188o.m7401a(kVar)));
        }
        return a4.m8521a();
    }

    /* renamed from: a */
    private String m8239a(List<C20139m> list) {
        StringBuilder sb = new StringBuilder();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (i > 0) {
                sb.append("; ");
            }
            C20139m mVar = list.get(i);
            sb.append(mVar.m7842a());
            sb.append('=');
            sb.append(mVar.m7832b());
        }
        return sb.toString();
    }
}
