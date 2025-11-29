package okhttp3.internal.p320a;

import java.io.IOException;
import java.util.concurrent.TimeUnit;
import okhttp3.C6410ab;
import okhttp3.C6415ad;
import okhttp3.C6512u;
import okhttp3.Interceptor;
import okhttp3.Protocol;
import okhttp3.ResponseBody;
import okhttp3.internal.C6448c;
import okhttp3.internal.Internal;
import okhttp3.internal.p320a.CacheStrategy;
import okhttp3.internal.p322c.HttpHeaders;
import okhttp3.internal.p322c.HttpMethod;
import okhttp3.internal.p322c.RealResponseBody;
import okio.AbstractC6539x;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.C6525c;
import okio.C6540y;
import okio.Okio;
import okio.Sink;

/* renamed from: okhttp3.internal.a.a */
/* loaded from: classes2.dex */
public final class CacheInterceptor implements Interceptor {

    /* renamed from: a */
    final InternalCache f33128a;

    public CacheInterceptor(InternalCache fVar) {
        this.f33128a = fVar;
    }

    @Override // okhttp3.Interceptor
    /* renamed from: a */
    public C6415ad mo544a(Interceptor.AbstractC6515a aVar) throws IOException {
        InternalCache fVar = this.f33128a;
        C6415ad a = fVar != null ? fVar.mo1659a(aVar.mo951a()) : null;
        CacheStrategy a2 = new CacheStrategy.C6438a(System.currentTimeMillis(), aVar.mo951a(), a).m1708a();
        C6410ab abVar = a2.f33134a;
        C6415ad adVar = a2.f33135b;
        InternalCache fVar2 = this.f33128a;
        if (fVar2 != null) {
            fVar2.mo1656a(a2);
        }
        if (a != null && adVar == null) {
            C6448c.m1641a(a.m1846h());
        }
        if (abVar == null && adVar == null) {
            return new C6415ad.C6416a().m1829a(aVar.mo951a()).m1830a(Protocol.HTTP_1_1).m1835a(504).m1833a("Unsatisfiable Request (only-if-cached)").m1827a(C6448c.f33229c).m1834a(-1L).m1824b(System.currentTimeMillis()).m1836a();
        }
        if (abVar == null) {
            return adVar.m1845i().m1821b(m1715a(adVar)).m1836a();
        }
        try {
            C6415ad a3 = aVar.mo949a(abVar);
            if (a3 == null && a != null) {
            }
            if (adVar != null) {
                if (a3.m1851c() == 304) {
                    C6415ad a4 = adVar.m1845i().m1825a(m1713a(adVar.m1847g(), a3.m1847g())).m1834a(a3.m1838p()).m1824b(a3.m1837q()).m1821b(m1715a(adVar)).m1828a(m1715a(a3)).m1836a();
                    a3.m1846h().close();
                    this.f33128a.mo1660a();
                    this.f33128a.mo1657a(adVar, a4);
                    return a4;
                }
                C6448c.m1641a(adVar.m1846h());
            }
            C6415ad a5 = a3.m1845i().m1821b(m1715a(adVar)).m1828a(m1715a(a3)).m1836a();
            if (this.f33128a != null) {
                if (HttpHeaders.m1582d(a5) && CacheStrategy.m1709a(a5, abVar)) {
                    return m1714a(this.f33128a.mo1658a(a5), a5);
                }
                if (HttpMethod.m1580a(abVar.m1889b())) {
                    try {
                        this.f33128a.mo1655b(abVar);
                    } catch (IOException unused) {
                    }
                }
            }
            return a5;
        } finally {
            if (a != null) {
                C6448c.m1641a(a.m1846h());
            }
        }
    }

    /* renamed from: a */
    private static C6415ad m1715a(C6415ad adVar) {
        return (adVar == null || adVar.m1846h() == null) ? adVar : adVar.m1845i().m1827a((ResponseBody) null).m1836a();
    }

    /* renamed from: a */
    private C6415ad m1714a(final CacheRequest bVar, C6415ad adVar) throws IOException {
        Sink b;
        if (bVar == null || (b = bVar.mo1710b()) == null) {
            return adVar;
        }
        final BufferedSource c = adVar.m1846h().mo1569c();
        final BufferedSink a = Okio.m708a(b);
        return adVar.m1845i().m1827a(new RealResponseBody(adVar.m1852b(com.lzy.okgo.model.HttpHeaders.HEAD_KEY_CONTENT_TYPE), adVar.m1846h().mo1570b(), Okio.m707a(new AbstractC6539x() { // from class: okhttp3.internal.a.a.1

            /* renamed from: a */
            boolean f33129a;

            @Override // okio.AbstractC6539x
            /* renamed from: a */
            public long mo613a(C6525c cVar, long j) throws IOException {
                try {
                    long a2 = c.mo613a(cVar, j);
                    if (a2 == -1) {
                        if (!this.f33129a) {
                            this.f33129a = true;
                            a.close();
                        }
                        return -1L;
                    }
                    cVar.m780a(a.mo653c(), cVar.m777b() - a2, a2);
                    a.mo693I();
                    return a2;
                } catch (IOException e) {
                    if (!this.f33129a) {
                        this.f33129a = true;
                        bVar.mo1711a();
                    }
                    throw e;
                }
            }

            @Override // okio.AbstractC6539x
            /* renamed from: a */
            public C6540y mo614a() {
                return c.mo614a();
            }

            @Override // okio.AbstractC6539x, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                if (!this.f33129a && !C6448c.m1620a(this, 100, TimeUnit.MILLISECONDS)) {
                    this.f33129a = true;
                    bVar.mo1711a();
                }
                c.close();
            }
        }))).m1836a();
    }

    /* renamed from: a */
    private static C6512u m1713a(C6512u uVar, C6512u uVar2) {
        C6512u.C6513a aVar = new C6512u.C6513a();
        int a = uVar.m1065a();
        for (int i = 0; i < a; i++) {
            String a2 = uVar.m1064a(i);
            String b = uVar.m1057b(i);
            if ((!"Warning".equalsIgnoreCase(a2) || !b.startsWith("1")) && (m1712b(a2) || !m1716a(a2) || uVar2.m1063a(a2) == null)) {
                Internal.f33127a.mo870a(aVar, a2, b);
            }
        }
        int a3 = uVar2.m1065a();
        for (int i2 = 0; i2 < a3; i2++) {
            String a4 = uVar2.m1064a(i2);
            if (!m1712b(a4) && m1716a(a4)) {
                Internal.f33127a.mo870a(aVar, a4, uVar2.m1057b(i2));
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
