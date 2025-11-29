package p451h.p452k0.p457g;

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
import p426f.p429c0.C7451f;
import p426f.p430s.C7512l;
import p426f.p430s.C7520t;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;
import p451h.AbstractC7656d0;
import p451h.AbstractC7666f0;
import p451h.AbstractC7921x;
import p451h.C7635a0;
import p451h.C7651c0;
import p451h.C7663e0;
import p451h.C7675g0;
import p451h.C7917w;
import p451h.p452k0.C7687b;
import p451h.p452k0.p456f.C7720c;
import p451h.p452k0.p456f.C7724e;
import p451h.p452k0.p456f.C7728f;
import p451h.p452k0.p456f.C7738j;
import p451h.p452k0.p459i.C7768a;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: h.k0.g.j */
/* loaded from: classes2.dex */
public final class C7754j implements AbstractC7921x {

    /* renamed from: a */
    public static final C7755a f30562a = new C7755a(null);

    /* renamed from: c */
    private final C7635a0 f30563c;

    /* renamed from: h.k0.g.j$a */
    /* loaded from: classes2.dex */
    public static final class C7755a {
        private C7755a() {
        }

        public /* synthetic */ C7755a(C7598g c7598g) {
            this();
        }
    }

    public C7754j(C7635a0 c7635a0) {
        C7603l.m1980e(c7635a0, "client");
        this.f30563c = c7635a0;
    }

    /* renamed from: a */
    private final C7651c0 m1318a(C7663e0 c7663e0, String str) {
        String m1726J;
        C7917w m810q;
        AbstractC7656d0 abstractC7656d0 = null;
        if (!this.f30563c.m1870r() || (m1726J = C7663e0.m1726J(c7663e0, AgentWebPermissions.ACTION_LOCATION, null, 2, null)) == null || (m810q = c7663e0.m1717S().m1777k().m810q(m1726J)) == null) {
            return null;
        }
        if (!C7603l.m1984a(m810q.m809r(), c7663e0.m1717S().m1777k().m809r()) && !this.f30563c.m1869s()) {
            return null;
        }
        C7651c0.C7652a m1779i = c7663e0.m1717S().m1779i();
        if (C7750f.m1334b(str)) {
            int m1731E = c7663e0.m1731E();
            C7750f c7750f = C7750f.f30548a;
            boolean z = c7750f.m1332d(str) || m1731E == 308 || m1731E == 307;
            if (c7750f.m1333c(str) && m1731E != 308 && m1731E != 307) {
                str = "GET";
            } else if (z) {
                abstractC7656d0 = c7663e0.m1717S().m1787a();
            }
            m1779i.m1772e(str, abstractC7656d0);
            if (!z) {
                m1779i.m1770g("Transfer-Encoding");
                m1779i.m1770g("Content-Length");
                m1779i.m1770g("Content-Type");
            }
        }
        if (!C7687b.m1611g(c7663e0.m1717S().m1777k(), m810q)) {
            m1779i.m1770g("Authorization");
        }
        return m1779i.m1767j(m810q).m1776a();
    }

    /* renamed from: b */
    private final C7651c0 m1317b(C7663e0 c7663e0, C7720c c7720c) {
        C7728f m1465h;
        C7675g0 m1404A = (c7720c == null || (m1465h = c7720c.m1465h()) == null) ? null : m1465h.m1404A();
        int m1731E = c7663e0.m1731E();
        String m1780h = c7663e0.m1717S().m1780h();
        if (m1731E != 307 && m1731E != 308) {
            if (m1731E == 401) {
                return this.f30563c.m1882e().mo1591a(m1404A, c7663e0);
            }
            if (m1731E == 421) {
                AbstractC7656d0 m1787a = c7663e0.m1717S().m1787a();
                if ((m1787a != null && m1787a.m1745h()) || c7720c == null || !c7720c.m1462k()) {
                    return null;
                }
                c7720c.m1465h().m1374y();
                return c7663e0.m1717S();
            } else if (m1731E == 503) {
                C7663e0 m1720P = c7663e0.m1720P();
                if ((m1720P != null && m1720P.m1731E() == 503) || m1313f(c7663e0, SubsamplingScaleImageView.TILE_SIZE_AUTO) != 0) {
                    return null;
                }
                return c7663e0.m1717S();
            } else if (m1731E == 407) {
                C7603l.m1982c(m1404A);
                if (m1404A.m1669b().type() != Proxy.Type.HTTP) {
                    throw new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy");
                }
                return this.f30563c.m1894D().mo1591a(m1404A, c7663e0);
            } else if (m1731E == 408) {
                if (!this.f30563c.m1891G()) {
                    return null;
                }
                AbstractC7656d0 m1787a2 = c7663e0.m1717S().m1787a();
                if (m1787a2 != null && m1787a2.m1745h()) {
                    return null;
                }
                C7663e0 m1720P2 = c7663e0.m1720P();
                if ((m1720P2 != null && m1720P2.m1731E() == 408) || m1313f(c7663e0, 0) > 0) {
                    return null;
                }
                return c7663e0.m1717S();
            } else {
                switch (m1731E) {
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
        return m1318a(c7663e0, m1780h);
    }

    /* renamed from: c */
    private final boolean m1316c(IOException iOException, boolean z) {
        if (iOException instanceof ProtocolException) {
            return false;
        }
        return iOException instanceof InterruptedIOException ? (iOException instanceof SocketTimeoutException) && !z : (!(iOException instanceof SSLHandshakeException) || !(iOException.getCause() instanceof CertificateException)) && !(iOException instanceof SSLPeerUnverifiedException);
    }

    /* renamed from: d */
    private final boolean m1315d(IOException iOException, C7724e c7724e, C7651c0 c7651c0, boolean z) {
        if (!this.f30563c.m1891G()) {
            return false;
        }
        return (!z || !m1314e(iOException, c7651c0)) && m1316c(iOException, z) && c7724e.m1414w();
    }

    /* renamed from: e */
    private final boolean m1314e(IOException iOException, C7651c0 c7651c0) {
        AbstractC7656d0 m1787a = c7651c0.m1787a();
        return (m1787a != null && m1787a.m1745h()) || (iOException instanceof FileNotFoundException);
    }

    /* renamed from: f */
    private final int m1313f(C7663e0 c7663e0, int i) {
        String m1726J = C7663e0.m1726J(c7663e0, "Retry-After", null, 2, null);
        if (m1726J != null) {
            if (!new C7451f("\\d+").m2319a(m1726J)) {
                return SubsamplingScaleImageView.TILE_SIZE_AUTO;
            }
            Integer valueOf = Integer.valueOf(m1726J);
            C7603l.m1981d(valueOf, "Integer.valueOf(header)");
            return valueOf.intValue();
        }
        return i;
    }

    @Override // p451h.AbstractC7921x
    public C7663e0 intercept(AbstractC7921x.AbstractC7922a abstractC7922a) {
        List m2100g;
        C7720c m1422o;
        C7651c0 m1317b;
        C7603l.m1980e(abstractC7922a, "chain");
        C7751g c7751g = (C7751g) abstractC7922a;
        C7651c0 m1324i = c7751g.m1324i();
        C7724e m1328e = c7751g.m1328e();
        m2100g = C7512l.m2100g();
        boolean z = true;
        z = false;
        C7663e0 c7663e0 = null;
        boolean z2 = true;
        int i = 0;
        while (true) {
            m1328e.m1428h(m1324i, z2);
            try {
                if (m1328e.mo1438T()) {
                    throw new IOException("Canceled");
                }
                try {
                    C7663e0 mo761a = c7751g.mo761a(m1324i);
                    if (c7663e0 != null) {
                        mo761a = mo761a.m1721O().m1698o(c7663e0.m1721O().m1711b(null).m1710c()).m1710c();
                    }
                    c7663e0 = mo761a;
                    m1422o = m1328e.m1422o();
                    m1317b = m1317b(c7663e0, m1422o);
                } catch (C7738j e) {
                    if (!m1315d(e.m1360c(), m1328e, m1324i, z)) {
                        throw C7687b.m1619W(e.m1361b(), m2100g);
                    }
                    e = e.m1361b();
                    m2100g = C7520t.m2079G(m2100g, e);
                    m1328e.m1427i(z);
                    z2 = false;
                } catch (IOException e2) {
                    e = e2;
                    if (!m1315d(e, m1328e, m1324i, !(e instanceof C7768a))) {
                        throw C7687b.m1619W(e, m2100g);
                    }
                    m2100g = C7520t.m2079G(m2100g, e);
                    m1328e.m1427i(z);
                    z2 = false;
                }
                if (m1317b == null) {
                    if (m1422o != null && m1422o.m1461l()) {
                        m1328e.m1412y();
                    }
                    return c7663e0;
                }
                AbstractC7656d0 m1787a = m1317b.m1787a();
                if (m1787a != null && m1787a.m1745h()) {
                    return c7663e0;
                }
                AbstractC7666f0 m1715b = c7663e0.m1715b();
                if (m1715b != null) {
                    C7687b.m1608j(m1715b);
                }
                i++;
                if (i > 20) {
                    throw new ProtocolException("Too many follow-up requests: " + i);
                }
                m1328e.m1427i(z);
                m1324i = m1317b;
                z2 = true;
            } finally {
                m1328e.m1427i(z);
            }
        }
    }
}
