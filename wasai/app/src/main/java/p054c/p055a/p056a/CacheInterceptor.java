package p054c.p055a.p056a;

import com.tencent.qcloud.core.http.HttpConstants;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import p054c.Headers;
import p054c.Interceptor;
import p054c.Protocol;
import p054c.Request;
import p054c.Response;
import p054c.ResponseBody;
import p054c.p055a.Internal;
import p054c.p055a.Util;
import p054c.p055a.p056a.CacheStrategy;
import p054c.p055a.p058c.HttpHeaders;
import p054c.p055a.p058c.HttpMethod;
import p054c.p055a.p058c.RealResponseBody;
import p462d.Buffer;
import p462d.BufferedSink;
import p462d.BufferedSource;
import p462d.Okio;
import p462d.Sink;
import p462d.Source;
import p462d.Timeout;

/* renamed from: c.a.a.a */
/* loaded from: classes.dex */
public final class CacheInterceptor implements Interceptor {

    /* renamed from: a */
    final InternalCache f4426a;

    public CacheInterceptor(InternalCache eVar) {
        this.f4426a = eVar;
    }

    @Override // p054c.Interceptor
    public Response intercept(Interceptor.AbstractC0895a aVar) throws IOException {
        InternalCache eVar = this.f4426a;
        Response a = eVar != null ? eVar.m21539a(aVar.mo20973a()) : null;
        CacheStrategy a2 = new CacheStrategy.C0828a(System.currentTimeMillis(), aVar.mo20973a(), a).m21556a();
        Request aaVar = a2.f4432a;
        Response acVar = a2.f4433b;
        InternalCache eVar2 = this.f4426a;
        if (eVar2 != null) {
            eVar2.m21540a(a2);
        }
        if (a != null && acVar == null) {
            Util.m21479a(a.m21167g());
        }
        if (aaVar == null && acVar == null) {
            return new Response.C0876a().m21159a(aVar.mo20973a()).m21154a(Protocol.HTTP_1_1).m21161a(504).m21153a("Unsatisfiable Request (only-if-cached)").m21157a(Util.f4518c).m21160a(-1L).m21150b(System.currentTimeMillis()).m21162a();
        }
        if (aaVar == null) {
            return acVar.m21166h().m21149b(m21562a(acVar)).m21162a();
        }
        try {
            Response a3 = aVar.mo20972a(aaVar);
            if (a3 == null && a != null) {
            }
            if (acVar != null) {
                if (a3.m21172b() == 304) {
                    Response a4 = acVar.m21166h().m21155a(m21561a(acVar.m21168f(), a3.m21168f())).m21160a(a3.m21164j()).m21150b(a3.m21163k()).m21149b(m21562a(acVar)).m21158a(m21562a(a3)).m21162a();
                    a3.m21167g().close();
                    this.f4426a.m21541a();
                    this.f4426a.m21537a(acVar, a4);
                    return a4;
                }
                Util.m21479a(acVar.m21167g());
            }
            Response a5 = a3.m21166h().m21149b(m21562a(acVar)).m21158a(m21562a(a3)).m21162a();
            if (this.f4426a != null) {
                if (HttpHeaders.m21446b(a5) && CacheStrategy.m21557a(a5, aaVar)) {
                    return m21563a(this.f4426a.m21538a(a5), a5);
                }
                if (HttpMethod.m21444a(aaVar.m21194b())) {
                    try {
                        this.f4426a.m21536b(aaVar);
                    } catch (IOException unused) {
                    }
                }
            }
            return a5;
        } finally {
            if (a != null) {
                Util.m21479a(a.m21167g());
            }
        }
    }

    /* renamed from: a */
    private static Response m21562a(Response acVar) {
        return (acVar == null || acVar.m21167g() == null) ? acVar : acVar.m21166h().m21157a((ResponseBody) null).m21162a();
    }

    /* renamed from: a */
    private Response m21563a(final CacheRequest bVar, Response acVar) throws IOException {
        Sink a;
        if (bVar == null || (a = bVar.m21559a()) == null) {
            return acVar;
        }
        final BufferedSource d = acVar.m21167g().mo21138d();
        final BufferedSink a2 = Okio.m260a(a);
        return acVar.m21166h().m21157a(new RealResponseBody(acVar.m21168f(), Okio.m259a(new Source() { // from class: c.a.a.a.1

            /* renamed from: a */
            boolean f4427a;

            @Override // p462d.Source
            /* renamed from: a */
            public long mo184a(Buffer cVar, long j) throws IOException {
                try {
                    long a3 = d.mo184a(cVar, j);
                    if (a3 == -1) {
                        if (!this.f4427a) {
                            this.f4427a = true;
                            a2.close();
                        }
                        return -1L;
                    }
                    cVar.m307a(a2.mo224b(), cVar.m312a() - a3, a3);
                    a2.mo233x();
                    return a3;
                } catch (IOException e) {
                    if (!this.f4427a) {
                        this.f4427a = true;
                        bVar.m21558b();
                    }
                    throw e;
                }
            }

            @Override // p462d.Source
            public Timeout timeout() {
                return d.timeout();
            }

            @Override // p462d.Source, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                if (!this.f4427a && !Util.m21480a(this, 100, TimeUnit.MILLISECONDS)) {
                    this.f4427a = true;
                    bVar.m21558b();
                }
                d.close();
            }
        }))).m21162a();
    }

    /* renamed from: a */
    private static Headers m21561a(Headers sVar, Headers sVar2) {
        Headers.C0892a aVar = new Headers.C0892a();
        int a = sVar.m21048a();
        for (int i = 0; i < a; i++) {
            String a2 = sVar.m21047a(i);
            String b = sVar.m21042b(i);
            if ((!"Warning".equalsIgnoreCase(a2) || !b.startsWith("1")) && (!m21560a(a2) || sVar2.m21046a(a2) == null)) {
                Internal.f4425a.mo20919a(aVar, a2, b);
            }
        }
        int a3 = sVar2.m21048a();
        for (int i2 = 0; i2 < a3; i2++) {
            String a4 = sVar2.m21047a(i2);
            if (!HttpConstants.Header.CONTENT_LENGTH.equalsIgnoreCase(a4) && m21560a(a4)) {
                Internal.f4425a.mo20919a(aVar, a4, sVar2.m21042b(i2));
            }
        }
        return aVar.m21039a();
    }

    /* renamed from: a */
    static boolean m21560a(String str) {
        return !HttpConstants.Header.CONNECTION.equalsIgnoreCase(str) && !"Keep-Alive".equalsIgnoreCase(str) && !"Proxy-Authenticate".equalsIgnoreCase(str) && !"Proxy-Authorization".equalsIgnoreCase(str) && !"TE".equalsIgnoreCase(str) && !"Trailers".equalsIgnoreCase(str) && !HttpConstants.Header.TRANSFER_ENCODING.equalsIgnoreCase(str) && !"Upgrade".equalsIgnoreCase(str);
    }
}
