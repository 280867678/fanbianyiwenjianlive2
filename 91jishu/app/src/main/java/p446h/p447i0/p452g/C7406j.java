package p446h.p447i0.p452g;

import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.just.agentweb.AgentWebPermissions;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.SocketTimeoutException;
import java.security.cert.CertificateException;
import java.util.List;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import p421f.p424c0.C7109f;
import p421f.p425s.C7170l;
import p421f.p425s.C7178t;
import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.C7261l;
import p446h.AbstractC7313d0;
import p446h.AbstractC7323f0;
import p446h.AbstractC7557x;
import p446h.C7292a0;
import p446h.C7308c0;
import p446h.C7320e0;
import p446h.C7332g0;
import p446h.C7553w;
import p446h.p447i0.C7340b;
import p446h.p447i0.p451f.C7373c;
import p446h.p447i0.p451f.C7377e;
import p446h.p447i0.p451f.C7381f;
import p446h.p447i0.p451f.C7390j;
import p446h.p447i0.p454i.C7420a;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: h.i0.g.j */
/* loaded from: classes2.dex */
public final class C7406j implements AbstractC7557x {

    /* renamed from: a */
    public static final C7407a f29799a = new C7407a(null);

    /* renamed from: c */
    private final C7292a0 f29800c;

    /* renamed from: h.i0.g.j$a */
    /* loaded from: classes2.dex */
    public static final class C7407a {
        private C7407a() {
        }

        public /* synthetic */ C7407a(C7256g c7256g) {
            this();
        }
    }

    public C7406j(C7292a0 c7292a0) {
        C7261l.m1863e(c7292a0, "client");
        this.f29800c = c7292a0;
    }

    /* renamed from: a */
    private final C7308c0 m1219a(C7320e0 c7320e0, String str) {
        String m1615H;
        C7553w m762q;
        AbstractC7313d0 abstractC7313d0 = null;
        if (!this.f29800c.m1754r() || (m1615H = C7320e0.m1615H(c7320e0, AgentWebPermissions.ACTION_LOCATION, null, 2, null)) == null || (m762q = c7320e0.m1606Q().m1663k().m762q(m1615H)) == null) {
            return null;
        }
        if (!C7261l.m1867a(m762q.m761r(), c7320e0.m1606Q().m1663k().m761r()) && !this.f29800c.m1753s()) {
            return null;
        }
        C7308c0.C7309a m1665i = c7320e0.m1606Q().m1665i();
        if (C7402f.m1235b(str)) {
            int m1620C = c7320e0.m1620C();
            C7402f c7402f = C7402f.f29785a;
            boolean z = c7402f.m1233d(str) || m1620C == 308 || m1620C == 307;
            if (c7402f.m1234c(str) && m1620C != 308 && m1620C != 307) {
                str = "GET";
            } else if (z) {
                abstractC7313d0 = c7320e0.m1606Q().m1673a();
            }
            m1665i.m1658e(str, abstractC7313d0);
            if (!z) {
                m1665i.m1656g("Transfer-Encoding");
                m1665i.m1656g("Content-Length");
                m1665i.m1656g("Content-Type");
            }
        }
        if (!C7340b.m1509g(c7320e0.m1606Q().m1663k(), m762q)) {
            m1665i.m1656g("Authorization");
        }
        return m1665i.m1653j(m762q).m1662a();
    }

    /* renamed from: b */
    private final C7308c0 m1218b(C7320e0 c7320e0, C7373c c7373c) {
        C7381f m1363h;
        C7332g0 m1274z = (c7373c == null || (m1363h = c7373c.m1363h()) == null) ? null : m1363h.m1274z();
        int m1620C = c7320e0.m1620C();
        String m1666h = c7320e0.m1606Q().m1666h();
        if (m1620C != 307 && m1620C != 308) {
            if (m1620C == 401) {
                return this.f29800c.m1766e().mo1489a(m1274z, c7320e0);
            }
            if (m1620C == 421) {
                AbstractC7313d0 m1673a = c7320e0.m1606Q().m1673a();
                if ((m1673a != null && m1673a.m1632g()) || c7373c == null || !c7373c.m1360k()) {
                    return null;
                }
                c7373c.m1363h().m1276x();
                return c7320e0.m1606Q();
            } else if (m1620C == 503) {
                C7320e0 m1609N = c7320e0.m1609N();
                if ((m1609N != null && m1609N.m1620C() == 503) || m1214f(c7320e0, SubsamplingScaleImageView.TILE_SIZE_AUTO) != 0) {
                    return null;
                }
                return c7320e0.m1606Q();
            } else if (m1620C == 407) {
                C7261l.m1865c(m1274z);
                if (m1274z.m1558b().type() != Proxy.Type.HTTP) {
                    throw new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy");
                }
                return this.f29800c.m1778C().mo1489a(m1274z, c7320e0);
            } else if (m1620C == 408) {
                if (!this.f29800c.m1775F()) {
                    return null;
                }
                AbstractC7313d0 m1673a2 = c7320e0.m1606Q().m1673a();
                if (m1673a2 != null && m1673a2.m1632g()) {
                    return null;
                }
                C7320e0 m1609N2 = c7320e0.m1609N();
                if ((m1609N2 != null && m1609N2.m1620C() == 408) || m1214f(c7320e0, 0) > 0) {
                    return null;
                }
                return c7320e0.m1606Q();
            } else {
                switch (m1620C) {
                    case IjkMediaCodecInfo.RANK_SECURE /* 300 */:
                    case 301:
                    case 302:
                    case 303:
                        break;
                    default:
                        return null;
                }
            }
        }
        return m1219a(c7320e0, m1666h);
    }

    /* renamed from: c */
    private final boolean m1217c(IOException iOException, boolean z) {
        if (iOException instanceof ProtocolException) {
            return false;
        }
        return iOException instanceof InterruptedIOException ? (iOException instanceof SocketTimeoutException) && !z : (!(iOException instanceof SSLHandshakeException) || !(iOException.getCause() instanceof CertificateException)) && !(iOException instanceof SSLPeerUnverifiedException);
    }

    /* renamed from: d */
    private final boolean m1216d(IOException iOException, C7377e c7377e, C7308c0 c7308c0, boolean z) {
        if (!this.f29800c.m1775F()) {
            return false;
        }
        return (!z || !m1215e(iOException, c7308c0)) && m1217c(iOException, z) && c7377e.m1314w();
    }

    /* renamed from: e */
    private final boolean m1215e(IOException iOException, C7308c0 c7308c0) {
        AbstractC7313d0 m1673a = c7308c0.m1673a();
        return (m1673a != null && m1673a.m1632g()) || (iOException instanceof FileNotFoundException);
    }

    /* renamed from: f */
    private final int m1214f(C7320e0 c7320e0, int i) {
        String m1615H = C7320e0.m1615H(c7320e0, "Retry-After", null, 2, null);
        if (m1615H != null) {
            if (!new C7109f("\\d+").m2190a(m1615H)) {
                return SubsamplingScaleImageView.TILE_SIZE_AUTO;
            }
            Integer valueOf = Integer.valueOf(m1615H);
            C7261l.m1864d(valueOf, "Integer.valueOf(header)");
            return valueOf.intValue();
        }
        return i;
    }

    @Override // p446h.AbstractC7557x
    public C7320e0 intercept(AbstractC7557x.AbstractC7558a abstractC7558a) {
        List m1981f;
        IOException e;
        C7373c m1322o;
        C7308c0 m1218b;
        C7261l.m1863e(abstractC7558a, "chain");
        C7403g c7403g = (C7403g) abstractC7558a;
        C7308c0 m1225i = c7403g.m1225i();
        C7377e m1229e = c7403g.m1229e();
        m1981f = C7170l.m1981f();
        boolean z = true;
        z = false;
        C7320e0 c7320e0 = null;
        boolean z2 = true;
        int i = 0;
        while (true) {
            m1229e.m1328h(m1225i, z2);
            try {
                if (m1229e.mo1338T()) {
                    throw new IOException("Canceled");
                }
                try {
                    try {
                        C7320e0 mo713a = c7403g.mo713a(m1225i);
                        if (c7320e0 != null) {
                            mo713a = mo713a.m1610M().m1587o(c7320e0.m1610M().m1600b(null).m1599c()).m1599c();
                        }
                        c7320e0 = mo713a;
                        m1322o = m1229e.m1322o();
                        m1218b = m1218b(c7320e0, m1322o);
                    } catch (IOException e2) {
                        e = e2;
                        if (!m1216d(e, m1229e, m1225i, !(e instanceof C7420a))) {
                            throw C7340b.m1517U(e, m1981f);
                        }
                        m1981f = C7178t.m1963E(m1981f, e);
                        m1229e.m1327i(z);
                        z2 = false;
                    }
                } catch (C7390j e3) {
                    if (!m1216d(e3.m1261c(), m1229e, m1225i, z)) {
                        throw C7340b.m1517U(e3.m1262b(), m1981f);
                    }
                    e = e3.m1262b();
                    m1981f = C7178t.m1963E(m1981f, e);
                    m1229e.m1327i(z);
                    z2 = false;
                }
                if (m1218b == null) {
                    if (m1322o != null && m1322o.m1359l()) {
                        m1229e.m1312y();
                    }
                    return c7320e0;
                }
                AbstractC7313d0 m1673a = m1218b.m1673a();
                if (m1673a != null && m1673a.m1632g()) {
                    return c7320e0;
                }
                AbstractC7323f0 m1604b = c7320e0.m1604b();
                if (m1604b != null) {
                    C7340b.m1506j(m1604b);
                }
                i++;
                if (i > 20) {
                    throw new ProtocolException("Too many follow-up requests: " + i);
                }
                m1229e.m1327i(z);
                m1225i = m1218b;
                z2 = true;
            } finally {
                m1229e.m1327i(z);
            }
        }
    }
}
