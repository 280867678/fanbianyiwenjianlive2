package p451h.p452k0.p457g;

import java.net.ProtocolException;
import p426f.p429c0.C7464p;
import p426f.p440x.p442c.C7603l;
import p451h.AbstractC7656d0;
import p451h.AbstractC7666f0;
import p451h.AbstractC7921x;
import p451h.C7651c0;
import p451h.C7663e0;
import p451h.p452k0.C7687b;
import p451h.p452k0.p456f.C7720c;
import p466i.AbstractC7953g;
import p466i.C7964q;

/* renamed from: h.k0.g.b */
/* loaded from: classes2.dex */
public final class C7744b implements AbstractC7921x {

    /* renamed from: a */
    private final boolean f30540a;

    public C7744b(boolean z) {
        this.f30540a = z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0133, code lost:
        if (r1 != false) goto L50;
     */
    @Override // p451h.AbstractC7921x
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C7663e0 intercept(AbstractC7921x.AbstractC7922a abstractC7922a) {
        C7663e0.C7664a c7664a;
        boolean z;
        C7663e0.C7664a m1721O;
        AbstractC7666f0 m1457p;
        boolean m2271m;
        boolean m2271m2;
        boolean m2271m3;
        C7603l.m1980e(abstractC7922a, "chain");
        C7751g c7751g = (C7751g) abstractC7922a;
        C7720c m1326g = c7751g.m1326g();
        C7603l.m1982c(m1326g);
        C7651c0 m1324i = c7751g.m1324i();
        AbstractC7656d0 m1787a = m1324i.m1787a();
        long currentTimeMillis = System.currentTimeMillis();
        m1326g.m1451v(m1324i);
        Long l = null;
        if (!C7750f.m1334b(m1324i.m1780h()) || m1787a == null) {
            m1326g.m1458o();
            c7664a = null;
            z = true;
        } else {
            m2271m3 = C7464p.m2271m("100-continue", m1324i.m1784d("Expect"), true);
            if (m2271m3) {
                m1326g.m1467f();
                c7664a = m1326g.m1456q(true);
                m1326g.m1454s();
                z = false;
            } else {
                c7664a = null;
                z = true;
            }
            if (c7664a != null) {
                m1326g.m1458o();
                if (!m1326g.m1465h().m1377v()) {
                    m1326g.m1459n();
                }
            } else if (m1787a.m1746g()) {
                m1326g.m1467f();
                m1787a.mo315i(C7964q.m604c(m1326g.m1470c(m1324i, true)));
            } else {
                AbstractC7953g m604c = C7964q.m604c(m1326g.m1470c(m1324i, false));
                m1787a.mo315i(m604c);
                m604c.close();
            }
        }
        if (m1787a == null || !m1787a.m1746g()) {
            m1326g.m1468e();
        }
        if (c7664a == null) {
            c7664a = m1326g.m1456q(false);
            C7603l.m1982c(c7664a);
            if (z) {
                m1326g.m1454s();
                z = false;
            }
        }
        C7663e0 m1710c = c7664a.m1694s(m1324i).m1704i(m1326g.m1465h().m1381r()).m1693t(currentTimeMillis).m1696q(System.currentTimeMillis()).m1710c();
        int m1731E = m1710c.m1731E();
        if (m1731E == 100) {
            C7663e0.C7664a m1456q = m1326g.m1456q(false);
            C7603l.m1982c(m1456q);
            if (z) {
                m1326g.m1454s();
            }
            m1710c = m1456q.m1694s(m1324i).m1704i(m1326g.m1465h().m1381r()).m1693t(currentTimeMillis).m1696q(System.currentTimeMillis()).m1710c();
            m1731E = m1710c.m1731E();
        }
        m1326g.m1455r(m1710c);
        if (!this.f30540a || m1731E != 101) {
            m1721O = m1710c.m1721O();
            m1457p = m1326g.m1457p(m1710c);
        } else {
            m1721O = m1710c.m1721O();
            m1457p = C7687b.f30315c;
        }
        C7663e0 m1710c2 = m1721O.m1711b(m1457p).m1710c();
        m2271m = C7464p.m2271m("close", m1710c2.m1717S().m1784d("Connection"), true);
        if (!m2271m) {
            m2271m2 = C7464p.m2271m("close", C7663e0.m1726J(m1710c2, "Connection", null, 2, null), true);
        }
        m1326g.m1459n();
        if (m1731E == 204 || m1731E == 205) {
            AbstractC7666f0 m1715b = m1710c2.m1715b();
            if ((m1715b != null ? m1715b.contentLength() : -1L) > 0) {
                StringBuilder sb = new StringBuilder();
                sb.append("HTTP ");
                sb.append(m1731E);
                sb.append(" had non-zero Content-Length: ");
                AbstractC7666f0 m1715b2 = m1710c2.m1715b();
                if (m1715b2 != null) {
                    l = Long.valueOf(m1715b2.contentLength());
                }
                sb.append(l);
                throw new ProtocolException(sb.toString());
            }
        }
        return m1710c2;
    }
}
