package okhttp3.internal.p527b;

import java.io.IOException;
import java.util.concurrent.TimeUnit;
import okhttp3.AbstractC19979ae;
import okhttp3.AbstractC20158w;
import okhttp3.C19971ab;
import okhttp3.C19977ad;
import okhttp3.C20154u;
import okhttp3.Protocol;
import okhttp3.internal.AbstractC20008a;
import okhttp3.internal.C20026c;
import okhttp3.internal.p527b.C20014c;
import okhttp3.internal.p529d.C20048e;
import okhttp3.internal.p529d.C20049f;
import okhttp3.internal.p529d.C20051h;
import okio.AbstractC20177d;
import okio.AbstractC20178e;
import okio.AbstractC20203v;
import okio.AbstractC20204w;
import okio.C20173c;
import okio.C20188o;
import okio.C20205x;
import org.eclipse.jetty.http.C20552k;

/* renamed from: okhttp3.internal.b.a */
/* loaded from: classes.dex */
public final class C20011a implements AbstractC20158w {

    /* renamed from: a */
    final AbstractC20025f f61596a;

    public C20011a(AbstractC20025f fVar) {
        this.f61596a = fVar;
    }

    @Override // okhttp3.AbstractC20158w
    public C19977ad intercept(AbstractC20158w.AbstractC20159a aVar) throws IOException {
        AbstractC20025f fVar = this.f61596a;
        C19977ad a = fVar != null ? fVar.mo8344a(aVar.mo7636a()) : null;
        C20014c a2 = new C20014c.C20015a(System.currentTimeMillis(), aVar.mo7636a(), a).m8393a();
        C19971ab abVar = a2.f61602a;
        C19977ad adVar = a2.f61603b;
        AbstractC20025f fVar2 = this.f61596a;
        if (fVar2 != null) {
            fVar2.mo8341a(a2);
        }
        if (a != null && adVar == null) {
            C20026c.m8336a(a.m8531h());
        }
        if (abVar == null && adVar == null) {
            return new C19977ad.C19978a().m8514a(aVar.mo7636a()).m8515a(Protocol.HTTP_1_1).m8520a(504).m8518a("Unsatisfiable Request (only-if-cached)").m8512a(C20026c.f61676c).m8519a(-1L).m8509b(System.currentTimeMillis()).m8521a();
        }
        if (abVar == null) {
            return adVar.m8530i().m8506b(m8400a(adVar)).m8521a();
        }
        try {
            C19977ad a3 = aVar.mo7634a(abVar);
            if (a3 == null && a != null) {
            }
            if (adVar != null) {
                if (a3.m8536c() == 304) {
                    C19977ad a4 = adVar.m8530i().m8510a(m8398a(adVar.m8532g(), a3.m8532g())).m8519a(a3.m8523p()).m8509b(a3.m8522q()).m8506b(m8400a(adVar)).m8513a(m8400a(a3)).m8521a();
                    a3.m8531h().close();
                    this.f61596a.mo8345a();
                    this.f61596a.mo8342a(adVar, a4);
                    return a4;
                }
                C20026c.m8336a(adVar.m8531h());
            }
            C19977ad a5 = a3.m8530i().m8506b(m8400a(adVar)).m8513a(m8400a(a3)).m8521a();
            if (this.f61596a != null) {
                if (C20048e.m8215d(a5) && C20014c.m8394a(a5, abVar)) {
                    return m8399a(this.f61596a.mo8343a(a5), a5);
                }
                if (C20049f.m8213a(abVar.m8569b())) {
                    try {
                        this.f61596a.mo8340b(abVar);
                    } catch (IOException unused) {
                    }
                }
            }
            return a5;
        } finally {
            if (a != null) {
                C20026c.m8336a(a.m8531h());
            }
        }
    }

    /* renamed from: a */
    private static C19977ad m8400a(C19977ad adVar) {
        return (adVar == null || adVar.m8531h() == null) ? adVar : adVar.m8530i().m8512a((AbstractC19979ae) null).m8521a();
    }

    /* renamed from: a */
    private C19977ad m8399a(final AbstractC20013b bVar, C19977ad adVar) throws IOException {
        AbstractC20203v b;
        if (bVar == null || (b = bVar.mo8395b()) == null) {
            return adVar;
        }
        final AbstractC20178e c = adVar.m8531h().mo342c();
        final AbstractC20177d a = C20188o.m7402a(b);
        return adVar.m8530i().m8512a(new C20051h(adVar.m8537b("Content-Type"), adVar.m8531h().mo343b(), C20188o.m7401a(new AbstractC20204w() { // from class: okhttp3.internal.b.a.1

            /* renamed from: a */
            boolean f61597a;

            @Override // okio.AbstractC20204w
            /* renamed from: b */
            public long mo345b(C20173c cVar, long j) throws IOException {
                try {
                    long b2 = c.mo345b(cVar, j);
                    if (b2 == -1) {
                        if (!this.f61597a) {
                            this.f61597a = true;
                            a.close();
                        }
                        return -1L;
                    }
                    cVar.m7473a(a.mo7351b(), cVar.m7488a() - b2, b2);
                    a.mo7387H();
                    return b2;
                } catch (IOException e) {
                    if (!this.f61597a) {
                        this.f61597a = true;
                        bVar.mo8396a();
                    }
                    throw e;
                }
            }

            @Override // okio.AbstractC20204w
            public C20205x timeout() {
                return c.timeout();
            }

            @Override // okio.AbstractC20204w, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                if (!this.f61597a && !C20026c.m8315a(this, 100, TimeUnit.MILLISECONDS)) {
                    this.f61597a = true;
                    bVar.mo8396a();
                }
                c.close();
            }
        }))).m8521a();
    }

    /* renamed from: a */
    private static C20154u m8398a(C20154u uVar, C20154u uVar2) {
        C20154u.C20155a aVar = new C20154u.C20155a();
        int a = uVar.m7750a();
        for (int i = 0; i < a; i++) {
            String a2 = uVar.m7749a(i);
            String b = uVar.m7742b(i);
            if ((!C20552k.f63620j.equalsIgnoreCase(a2) || !b.startsWith("1")) && (m8397b(a2) || !m8401a(a2) || uVar2.m7748a(a2) == null)) {
                AbstractC20008a.f61594a.mo7558a(aVar, a2, b);
            }
        }
        int a3 = uVar2.m7750a();
        for (int i2 = 0; i2 < a3; i2++) {
            String a4 = uVar2.m7749a(i2);
            if (!m8397b(a4) && m8401a(a4)) {
                AbstractC20008a.f61594a.mo7558a(aVar, a4, uVar2.m7742b(i2));
            }
        }
        return aVar.m7735a();
    }

    /* renamed from: a */
    static boolean m8401a(String str) {
        return !"Connection".equalsIgnoreCase(str) && !C20552k.f63461J.equalsIgnoreCase(str) && !C20552k.f63477Z.equalsIgnoreCase(str) && !"Proxy-Authorization".equalsIgnoreCase(str) && !"TE".equalsIgnoreCase(str) && !"Trailers".equalsIgnoreCase(str) && !C20552k.f63617g.equalsIgnoreCase(str) && !"Upgrade".equalsIgnoreCase(str);
    }

    /* renamed from: b */
    static boolean m8397b(String str) {
        return "Content-Length".equalsIgnoreCase(str) || "Content-Encoding".equalsIgnoreCase(str) || "Content-Type".equalsIgnoreCase(str);
    }
}
