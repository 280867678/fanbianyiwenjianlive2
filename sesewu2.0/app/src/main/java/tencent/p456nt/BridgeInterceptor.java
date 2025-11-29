package tencent.p456nt;

import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.logging.Logger;
import tencent.p332jt.AbstractC2790h0;
import tencent.p332jt.C2793i0;
import tencent.p332jt.C2805v;
import tencent.p332jt.Cookie;
import tencent.p332jt.CookieJar;
import tencent.p332jt.Interceptor;
import tencent.p332jt.MediaType;
import tencent.p332jt.Request;
import tencent.p363kt.C3002e;
import tencent.p704vt.GzipSource;
import tencent.p704vt.Okio;
import tencent.p704vt.RealBufferedSource;

/* renamed from: tencent.nt.a */
/* loaded from: classes.dex */
public final class BridgeInterceptor implements Interceptor {

    /* renamed from: a */
    public final CookieJar f15029a;

    public BridgeInterceptor(CookieJar pVar) {
        this.f15029a = pVar;
    }

    @Override // tencent.p332jt.Interceptor
    /* renamed from: a */
    public C2793i0 mo61a(Interceptor.AbstractC2808a aVar) {
        boolean z;
        Request d0Var = ((RealInterceptorChain) aVar).f15039e;
        Objects.requireNonNull(d0Var);
        Request.C2780a aVar2 = new Request.C2780a(d0Var);
        AbstractC2790h0 h0Var = d0Var.f12101d;
        if (h0Var != null) {
            MediaType b = h0Var.mo7566b();
            if (b != null) {
                aVar2.m7661b("Content-Type", b.f12309a);
            }
            long a = h0Var.mo7567a();
            if (a != -1) {
                aVar2.m7661b("Content-Length", Long.toString(a));
                aVar2.f12106c.m7594e("Transfer-Encoding");
            } else {
                aVar2.m7661b("Transfer-Encoding", "chunked");
                aVar2.f12106c.m7594e("Content-Length");
            }
        }
        if (d0Var.f12100c.m7605c("Host") == null) {
            aVar2.m7661b("Host", C3002e.m7295m(d0Var.f12098a, false));
        }
        if (d0Var.f12100c.m7605c("Connection") == null) {
            aVar2.m7661b("Connection", "Keep-Alive");
        }
        if (d0Var.f12100c.m7605c("Accept-Encoding") == null && d0Var.f12100c.m7605c("Range") == null) {
            aVar2.m7661b("Accept-Encoding", "gzip");
            z = true;
        } else {
            z = false;
        }
        List<Cookie> a2 = this.f15029a.mo7616a(d0Var.f12098a);
        if (!a2.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            int size = a2.size();
            for (int i = 0; i < size; i++) {
                if (i > 0) {
                    sb.append("; ");
                }
                Cookie oVar = a2.get(i);
                sb.append(oVar.f12253a);
                sb.append('=');
                sb.append(oVar.f12254b);
            }
            aVar2.m7661b("Cookie", sb.toString());
        }
        if (d0Var.f12100c.m7605c("User-Agent") == null) {
            aVar2.m7661b("User-Agent", "okhttp/3.14.9");
        }
        C2793i0 a3 = ((RealInterceptorChain) aVar).m6688a(aVar2.m7662a());
        HttpHeaders.m6691d(this.f15029a, d0Var.f12098a, a3.f12176f);
        C2793i0.C2794a aVar3 = new C2793i0.C2794a(a3);
        aVar3.f12185a = d0Var;
        if (z) {
            String c = a3.f12176f.m7605c("Content-Encoding");
            String str = null;
            if (c == null) {
                c = null;
            }
            if ("gzip".equalsIgnoreCase(c) && HttpHeaders.m6693b(a3)) {
                GzipSource mVar = new GzipSource(a3.f12177g.mo5350T());
                C2805v.C2806a e = a3.f12176f.m7603e();
                e.m7594e("Content-Encoding");
                e.m7594e("Content-Length");
                List<String> list = e.f12288a;
                C2805v.C2806a aVar4 = new C2805v.C2806a();
                Collections.addAll(aVar4.f12288a, (String[]) list.toArray(new String[list.size()]));
                aVar3.f12190f = aVar4;
                String c2 = a3.f12176f.m7605c("Content-Type");
                if (c2 != null) {
                    str = c2;
                }
                Logger logger = Okio.f22808a;
                aVar3.f12191g = new RealResponseBody(str, -1L, new RealBufferedSource(mVar));
            }
        }
        return aVar3.m7641a();
    }
}
