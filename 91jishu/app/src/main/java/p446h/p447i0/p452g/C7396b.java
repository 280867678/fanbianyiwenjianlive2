package p446h.p447i0.p452g;

import java.net.ProtocolException;
import p421f.p424c0.C7122p;
import p421f.p435x.p437c.C7261l;
import p446h.AbstractC7313d0;
import p446h.AbstractC7323f0;
import p446h.AbstractC7557x;
import p446h.C7308c0;
import p446h.C7320e0;
import p446h.p447i0.C7340b;
import p446h.p447i0.p451f.C7373c;
import p460i.AbstractC7587g;
import p460i.C7597p;

/* renamed from: h.i0.g.b */
/* loaded from: classes2.dex */
public final class C7396b implements AbstractC7557x {

    /* renamed from: a */
    private final boolean f29777a;

    public C7396b(boolean z) {
        this.f29777a = z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0133, code lost:
        if (r1 != false) goto L50;
     */
    @Override // p446h.AbstractC7557x
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C7320e0 intercept(AbstractC7557x.AbstractC7558a abstractC7558a) {
        C7320e0.C7321a c7321a;
        boolean z;
        C7320e0.C7321a m1610M;
        AbstractC7323f0 m1356o;
        boolean m2145m;
        boolean m2145m2;
        boolean m2145m3;
        C7261l.m1863e(abstractC7558a, "chain");
        C7403g c7403g = (C7403g) abstractC7558a;
        C7373c m1227g = c7403g.m1227g();
        C7261l.m1865c(m1227g);
        C7308c0 m1225i = c7403g.m1225i();
        AbstractC7313d0 m1673a = m1225i.m1673a();
        long currentTimeMillis = System.currentTimeMillis();
        m1227g.m1351t(m1225i);
        Long l = null;
        if (!C7402f.m1235b(m1225i.m1666h()) || m1673a == null) {
            m1227g.m1357n();
            c7321a = null;
            z = true;
        } else {
            m2145m3 = C7122p.m2145m("100-continue", m1225i.m1670d("Expect"), true);
            if (m2145m3) {
                m1227g.m1365f();
                c7321a = m1227g.m1355p(true);
                m1227g.m1353r();
                z = false;
            } else {
                c7321a = null;
                z = true;
            }
            if (c7321a != null) {
                m1227g.m1357n();
                if (!m1227g.m1363h().m1278v()) {
                    m1227g.m1358m();
                }
            } else if (m1673a.m1633f()) {
                m1227g.m1365f();
                m1673a.mo283h(C7597p.m569c(m1227g.m1368c(m1225i, true)));
            } else {
                AbstractC7587g m569c = C7597p.m569c(m1227g.m1368c(m1225i, false));
                m1673a.mo283h(m569c);
                m569c.close();
            }
        }
        if (m1673a == null || !m1673a.m1633f()) {
            m1227g.m1366e();
        }
        if (c7321a == null) {
            c7321a = m1227g.m1355p(false);
            C7261l.m1865c(c7321a);
            if (z) {
                m1227g.m1353r();
                z = false;
            }
        }
        C7320e0 m1599c = c7321a.m1583s(m1225i).m1593i(m1227g.m1363h().m1282r()).m1582t(currentTimeMillis).m1585q(System.currentTimeMillis()).m1599c();
        int m1620C = m1599c.m1620C();
        if (m1620C == 100) {
            C7320e0.C7321a m1355p = m1227g.m1355p(false);
            C7261l.m1865c(m1355p);
            if (z) {
                m1227g.m1353r();
            }
            m1599c = m1355p.m1583s(m1225i).m1593i(m1227g.m1363h().m1282r()).m1582t(currentTimeMillis).m1585q(System.currentTimeMillis()).m1599c();
            m1620C = m1599c.m1620C();
        }
        m1227g.m1354q(m1599c);
        if (!this.f29777a || m1620C != 101) {
            m1610M = m1599c.m1610M();
            m1356o = m1227g.m1356o(m1599c);
        } else {
            m1610M = m1599c.m1610M();
            m1356o = C7340b.f29555c;
        }
        C7320e0 m1599c2 = m1610M.m1600b(m1356o).m1599c();
        m2145m = C7122p.m2145m("close", m1599c2.m1606Q().m1670d("Connection"), true);
        if (!m2145m) {
            m2145m2 = C7122p.m2145m("close", C7320e0.m1615H(m1599c2, "Connection", null, 2, null), true);
        }
        m1227g.m1358m();
        if (m1620C == 204 || m1620C == 205) {
            AbstractC7323f0 m1604b = m1599c2.m1604b();
            if ((m1604b != null ? m1604b.contentLength() : -1L) > 0) {
                StringBuilder sb = new StringBuilder();
                sb.append("HTTP ");
                sb.append(m1620C);
                sb.append(" had non-zero Content-Length: ");
                AbstractC7323f0 m1604b2 = m1599c2.m1604b();
                if (m1604b2 != null) {
                    l = Long.valueOf(m1604b2.contentLength());
                }
                sb.append(l);
                throw new ProtocolException(sb.toString());
            }
        }
        return m1599c2;
    }
}
