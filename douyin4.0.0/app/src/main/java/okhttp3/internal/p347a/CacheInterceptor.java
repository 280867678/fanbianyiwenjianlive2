package okhttp3.internal.p347a;

import java.io.IOException;
import java.util.concurrent.TimeUnit;
import okhttp3.C7478ab;
import okhttp3.C7483ad;
import okhttp3.C7580u;
import okhttp3.Interceptor;
import okhttp3.Protocol;
import okhttp3.ResponseBody;
import okhttp3.internal.C7516c;
import okhttp3.internal.Internal;
import okhttp3.internal.p347a.CacheStrategy;
import okhttp3.internal.p349c.HttpHeaders;
import okhttp3.internal.p349c.HttpMethod;
import okhttp3.internal.p349c.RealResponseBody;
import okio.AbstractC7607x;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.C7593c;
import okio.C7608y;
import okio.Okio;
import okio.Sink;

/* renamed from: okhttp3.internal.a.a */
/* loaded from: classes2.dex */
public final class CacheInterceptor implements Interceptor {

    /* renamed from: a */
    final InternalCache f36646a;

    public CacheInterceptor(InternalCache fVar) {
        this.f36646a = fVar;
    }

    @Override // okhttp3.Interceptor
    /* renamed from: a */
    public C7483ad mo544a(Interceptor.AbstractC7583a aVar) throws IOException {
        InternalCache fVar = this.f36646a;
        C7483ad a = fVar != null ? fVar.mo1659a(aVar.mo951a()) : null;
        CacheStrategy a2 = new CacheStrategy.C7506a(System.currentTimeMillis(), aVar.mo951a(), a).m1708a();
        C7478ab abVar = a2.f36652a;
        C7483ad adVar = a2.f36653b;
        InternalCache fVar2 = this.f36646a;
        if (fVar2 != null) {
            fVar2.mo1656a(a2);
        }
        if (a != null && adVar == null) {
            C7516c.m1641a(a.m1846h());
        }
        if (abVar == null && adVar == null) {
            return new C7483ad.C7484a().m1829a(aVar.mo951a()).m1830a(Protocol.HTTP_1_1).m1835a(504).m1833a("Unsatisfiable Request (only-if-cached)").m1827a(C7516c.f36747c).m1834a(-1L).m1824b(System.currentTimeMillis()).m1836a();
        }
        if (abVar == null) {
            return adVar.m1845i().m1821b(m1715a(adVar)).m1836a();
        }
        try {
            C7483ad a3 = aVar.mo949a(abVar);
            if (a3 == null && a != null) {
            }
            if (adVar != null) {
                if (a3.m1851c() == 304) {
                    C7483ad a4 = adVar.m1845i().m1825a(m1713a(adVar.m1847g(), a3.m1847g())).m1834a(a3.m1838p()).m1824b(a3.m1837q()).m1821b(m1715a(adVar)).m1828a(m1715a(a3)).m1836a();
                    a3.m1846h().close();
                    this.f36646a.mo1660a();
                    this.f36646a.mo1657a(adVar, a4);
                    return a4;
                }
                C7516c.m1641a(adVar.m1846h());
            }
            C7483ad a5 = a3.m1845i().m1821b(m1715a(adVar)).m1828a(m1715a(a3)).m1836a();
            if (this.f36646a != null) {
                if (HttpHeaders.m1582d(a5) && CacheStrategy.m1709a(a5, abVar)) {
                    return m1714a(this.f36646a.mo1658a(a5), a5);
                }
                if (HttpMethod.m1580a(abVar.m1889b())) {
                    try {
                        this.f36646a.mo1655b(abVar);
                    } catch (IOException unused) {
                    }
                }
            }
            return a5;
        } finally {
            if (a != null) {
                C7516c.m1641a(a.m1846h());
            }
        }
    }

    /* renamed from: a */
    private static C7483ad m1715a(C7483ad adVar) {
        return (adVar == null || adVar.m1846h() == null) ? adVar : adVar.m1845i().m1827a((ResponseBody) null).m1836a();
    }

    /* renamed from: a */
    private C7483ad m1714a(final CacheRequest bVar, C7483ad adVar) throws IOException {
        Sink b;
        if (bVar == null || (b = bVar.mo1710b()) == null) {
            return adVar;
        }
        final BufferedSource c = adVar.m1846h().mo1569c();
        final BufferedSink a = Okio.m708a(b);
        return adVar.m1845i().m1827a(new RealResponseBody(adVar.m1852b(com.lzy.okgo.model.HttpHeaders.HEAD_KEY_CONTENT_TYPE), adVar.m1846h().mo1570b(), Okio.m707a(new AbstractC7607x() { // from class: okhttp3.internal.a.a.1

            /* renamed from: a */
            boolean f36647a;

            @Override // okio.AbstractC7607x
            /* renamed from: a */
            public long mo613a(C7593c cVar, long j) throws IOException {
                try {
                    long a2 = c.mo613a(cVar, j);
                    if (a2 == -1) {
                        if (!this.f36647a) {
                            this.f36647a = true;
                            a.close();
                        }
                        return -1L;
                    }
                    cVar.m780a(a.mo653c(), cVar.m777b() - a2, a2);
                    a.mo693I();
                    return a2;
                } catch (IOException e) {
                    if (!this.f36647a) {
                        this.f36647a = true;
                        bVar.mo1711a();
                    }
                    throw e;
                }
            }

            @Override // okio.AbstractC7607x
            /* renamed from: a */
            public C7608y mo614a() {
                return c.mo614a();
            }

            @Override // okio.AbstractC7607x, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                if (!this.f36647a && !C7516c.m1620a(this, 100, TimeUnit.MILLISECONDS)) {
                    this.f36647a = true;
                    bVar.mo1711a();
                }
                c.close();
            }
        }))).m1836a();
    }

    /* renamed from: a */
    private static C7580u m1713a(C7580u uVar, C7580u uVar2) {
        C7580u.C7581a aVar = new C7580u.C7581a();
        int a = uVar.m1065a();
        for (int i = 0; i < a; i++) {
            String a2 = uVar.m1064a(i);
            String b = uVar.m1057b(i);
            if ((!"Warning".equalsIgnoreCase(a2) || !b.startsWith("1")) && (m1712b(a2) || !m1716a(a2) || uVar2.m1063a(a2) == null)) {
                Internal.f36645a.mo870a(aVar, a2, b);
            }
        }
        int a3 = uVar2.m1065a();
        for (int i2 = 0; i2 < a3; i2++) {
            String a4 = uVar2.m1064a(i2);
            if (!m1712b(a4) && m1716a(a4)) {
                Internal.f36645a.mo870a(aVar, a4, uVar2.m1057b(i2));
            }
        }
        return aVar.m1050a();
    }

    /* renamed from: a */
    static boolean m1716a(String str) {
        return !com.lzy.okgo.model.HttpHeaders.HEAD_KEY_CONNECTION.equalsIgnoreCase(str) && !"Keep-Alive".equalsIgnoreCase(str) && !"Proxy-Authenticate".equalsIgnoreCase(str) && !"Proxy-Authorization".equalsIgnoreCase(str) && !"TE".equalsIgnoreCase(str) && !"Trailers".equalsIgnoreCase(str) && !"Transfer-Encoding".equalsIgnoreCase(str) && !"Upgrade".equalsIgnoreCase(str);
    }

    /* renamed from: b */
    static boolean m1712b(String str) {
        return com.lzy.okgo.model.HttpHeaders.HEAD_KEY_CONTENT_LENGTH.equalsIgnoreCase(str) || com.lzy.okgo.model.HttpHeaders.HEAD_KEY_CONTENT_ENCODING.equalsIgnoreCase(str) || com.lzy.okgo.model.HttpHeaders.HEAD_KEY_CONTENT_TYPE.equalsIgnoreCase(str);
    }
}
