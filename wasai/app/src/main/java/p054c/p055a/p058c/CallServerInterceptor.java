package p054c.p055a.p058c;

import com.tencent.qcloud.core.http.HttpConstants;
import java.io.IOException;
import java.net.ProtocolException;
import p054c.Interceptor;
import p054c.Request;
import p054c.Response;
import p054c.p055a.Util;
import p054c.p055a.p057b.RealConnection;
import p054c.p055a.p057b.StreamAllocation;
import p462d.BufferedSink;
import p462d.Okio;

/* renamed from: c.a.c.b */
/* loaded from: classes.dex */
public final class CallServerInterceptor implements Interceptor {

    /* renamed from: a */
    private final boolean f4536a;

    public CallServerInterceptor(boolean z) {
        this.f4536a = z;
    }

    @Override // p054c.Interceptor
    public Response intercept(Interceptor.AbstractC0895a aVar) throws IOException {
        Response acVar;
        RealInterceptorChain gVar = (RealInterceptorChain) aVar;
        HttpCodec d = gVar.m21437d();
        StreamAllocation c = gVar.m21438c();
        RealConnection cVar = (RealConnection) gVar.mo20971b();
        Request a = gVar.mo20973a();
        long currentTimeMillis = System.currentTimeMillis();
        d.mo21379a(a);
        Response.C0876a aVar2 = null;
        if (HttpMethod.m21442c(a.m21194b()) && a.m21192d() != null) {
            if ("100-continue".equalsIgnoreCase(a.m21195a(HttpConstants.Header.EXPECT))) {
                d.mo21380a();
                aVar2 = d.mo21375a(true);
            }
            if (aVar2 == null) {
                BufferedSink a2 = Okio.m260a(d.mo21378a(a, a.m21192d().contentLength()));
                a.m21192d().writeTo(a2);
                a2.close();
            } else if (!cVar.m21519f()) {
                c.m21487d();
            }
        }
        d.mo21374b();
        if (aVar2 == null) {
            aVar2 = d.mo21375a(false);
        }
        Response a3 = aVar2.m21159a(a).m21156a(c.m21491b().m21520e()).m21160a(currentTimeMillis).m21150b(System.currentTimeMillis()).m21162a();
        int b = a3.m21172b();
        if (!this.f4536a || b != 101) {
            acVar = a3.m21166h().m21157a(d.mo21377a(a3)).m21162a();
        } else {
            acVar = a3.m21166h().m21157a(Util.f4518c).m21162a();
        }
        if ("close".equalsIgnoreCase(acVar.m21175a().m21195a(HttpConstants.Header.CONNECTION)) || "close".equalsIgnoreCase(acVar.m21174a(HttpConstants.Header.CONNECTION))) {
            c.m21487d();
        }
        if ((b != 204 && b != 205) || acVar.m21167g().mo21139b() <= 0) {
            return acVar;
        }
        throw new ProtocolException("HTTP " + b + " had non-zero Content-Length: " + acVar.m21167g().mo21139b());
    }
}
