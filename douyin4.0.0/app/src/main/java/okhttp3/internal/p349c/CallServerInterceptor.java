package okhttp3.internal.p349c;

import com.lzy.okgo.model.HttpHeaders;
import java.io.IOException;
import java.net.ProtocolException;
import okhttp3.C7478ab;
import okhttp3.C7483ad;
import okhttp3.Interceptor;
import okhttp3.internal.C7516c;
import okhttp3.internal.connection.RealConnection;
import okhttp3.internal.connection.StreamAllocation;
import okio.BufferedSink;
import okio.C7593c;
import okio.ForwardingSink;
import okio.Okio;
import okio.Sink;

/* renamed from: okhttp3.internal.c.b */
/* loaded from: classes2.dex */
public final class CallServerInterceptor implements Interceptor {

    /* renamed from: a */
    private final boolean f36767a;

    public CallServerInterceptor(boolean z) {
        this.f36767a = z;
    }

    @Override // okhttp3.Interceptor
    /* renamed from: a */
    public C7483ad mo544a(Interceptor.AbstractC7583a aVar) throws IOException {
        C7483ad adVar;
        RealInterceptorChain gVar = (RealInterceptorChain) aVar;
        HttpCodec h = gVar.m1573h();
        StreamAllocation g = gVar.m1574g();
        RealConnection cVar = (RealConnection) gVar.mo948b();
        C7478ab a = gVar.mo951a();
        long currentTimeMillis = System.currentTimeMillis();
        gVar.m1572i().m1088c(gVar.mo946c());
        h.mo1389a(a);
        gVar.m1572i().m1096a(gVar.mo946c(), a);
        C7483ad.C7484a aVar2 = null;
        if (HttpMethod.m1578c(a.m1889b()) && a.m1886d() != null) {
            if ("100-continue".equalsIgnoreCase(a.m1890a("Expect"))) {
                h.mo1390a();
                gVar.m1572i().m1086e(gVar.mo946c());
                aVar2 = h.mo1385a(true);
            }
            if (aVar2 == null) {
                gVar.m1572i().m1087d(gVar.mo946c());
                C7519a aVar3 = new C7519a(h.mo1388a(a, a.m1886d().mo930b()));
                BufferedSink a2 = Okio.m708a(aVar3);
                a.m1886d().mo932a(a2);
                a2.close();
                gVar.m1572i().m1103a(gVar.mo946c(), aVar3.f36768a);
            } else if (!cVar.m1536f()) {
                g.m1507e();
            }
        }
        h.mo1384b();
        if (aVar2 == null) {
            gVar.m1572i().m1086e(gVar.mo946c());
            aVar2 = h.mo1385a(false);
        }
        C7483ad a3 = aVar2.m1829a(a).m1826a(g.m1509c().mo1183c()).m1834a(currentTimeMillis).m1824b(System.currentTimeMillis()).m1836a();
        int c = a3.m1851c();
        if (c == 100) {
            a3 = h.mo1385a(false).m1829a(a).m1826a(g.m1509c().mo1183c()).m1834a(currentTimeMillis).m1824b(System.currentTimeMillis()).m1836a();
            c = a3.m1851c();
        }
        gVar.m1572i().m1095a(gVar.mo946c(), a3);
        if (!this.f36767a || c != 101) {
            adVar = a3.m1845i().m1827a(h.mo1387a(a3)).m1836a();
        } else {
            adVar = a3.m1845i().m1827a(C7516c.f36747c).m1836a();
        }
        if (HttpHeaders.HEAD_VALUE_CONNECTION_CLOSE.equalsIgnoreCase(adVar.m1857a().m1890a(HttpHeaders.HEAD_KEY_CONNECTION)) || HttpHeaders.HEAD_VALUE_CONNECTION_CLOSE.equalsIgnoreCase(adVar.m1852b(HttpHeaders.HEAD_KEY_CONNECTION))) {
            g.m1507e();
        }
        if ((c != 204 && c != 205) || adVar.m1846h().mo1570b() <= 0) {
            return adVar;
        }
        throw new ProtocolException("HTTP " + c + " had non-zero Content-Length: " + adVar.m1846h().mo1570b());
    }

    /* compiled from: CallServerInterceptor.java */
    /* renamed from: okhttp3.internal.c.b$a */
    /* loaded from: classes2.dex */
    static final class C7519a extends ForwardingSink {

        /* renamed from: a */
        long f36768a;

        C7519a(Sink wVar) {
            super(wVar);
        }

        @Override // okio.ForwardingSink, okio.Sink
        /* renamed from: a_ */
        public void mo615a_(C7593c cVar, long j) throws IOException {
            super.mo615a_(cVar, j);
            this.f36768a += j;
        }
    }
}
