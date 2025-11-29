package p448h.p449i0.p454g;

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
import p423f.p426c0.C7082f;
import p423f.p427s.C7143l;
import p423f.p427s.C7151t;
import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;
import p448h.AbstractC7286d0;
import p448h.AbstractC7296f0;
import p448h.AbstractC7530x;
import p448h.C7265a0;
import p448h.C7281c0;
import p448h.C7293e0;
import p448h.C7305g0;
import p448h.C7526w;
import p448h.p449i0.C7313b;
import p448h.p449i0.p453f.C7346c;
import p448h.p449i0.p453f.C7350e;
import p448h.p449i0.p453f.C7354f;
import p448h.p449i0.p453f.C7363j;
import p448h.p449i0.p456i.C7393a;
import p485tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: h.i0.g.j */
/* loaded from: classes2.dex */
public final class C7379j implements AbstractC7530x {

    /* renamed from: a */
    public static final C7380a f26950a = new C7380a(null);

    /* renamed from: c */
    private final C7265a0 f26951c;

    /* renamed from: h.i0.g.j$a */
    /* loaded from: classes2.dex */
    public static final class C7380a {
        private C7380a() {
        }

        public /* synthetic */ C7380a(C7229g c7229g) {
            this();
        }
    }

    public C7379j(C7265a0 c7265a0) {
        C7234l.m30617e(c7265a0, "client");
        this.f26951c = c7265a0;
    }

    /* renamed from: a */
    private final C7281c0 m31326a(C7293e0 c7293e0, String str) {
        String m30890H;
        C7526w mo25901q;
        AbstractC7286d0 abstractC7286d0 = null;
        if (!this.f26951c.mo25101r() || (m30890H = C7293e0.m30890H(c7293e0, AgentWebPermissions.ACTION_LOCATION, null, 2, null)) == null || (mo25901q = c7293e0.mo25251Q().mo25193k().mo25901q(m30890H)) == null) {
            return null;
        }
        if (!C7234l.m30613a(mo25901q.mo25902r(), c7293e0.mo25251Q().mo25193k().mo25902r()) && !this.f26951c.mo25102s()) {
            return null;
        }
        C7281c0.C7282a mo25191i = c7293e0.mo25251Q().mo25191i();
        if (C7375f.m31306b(str)) {
            int mo25238C = c7293e0.mo25238C();
            C7375f c7375f = C7375f.f26936a;
            boolean z = c7375f.mo25527d(str) || mo25238C == 308 || mo25238C == 307;
            if (c7375f.mo25526c(str) && mo25238C != 308 && mo25238C != 307) {
                str = "GET";
            } else if (z) {
                abstractC7286d0 = c7293e0.mo25251Q().mo25183a();
            }
            mo25191i.mo25199e(str, abstractC7286d0);
            if (!z) {
                mo25191i.mo25201g("Transfer-Encoding");
                mo25191i.mo25201g("Content-Length");
                mo25191i.mo25201g("Content-Type");
            }
        }
        if (!C7313b.m31005g(c7293e0.mo25251Q().mo25193k(), mo25901q)) {
            mo25191i.mo25201g("Authorization");
        }
        return mo25191i.mo25204j(mo25901q).mo25195a();
    }

    /* renamed from: b */
    private final C7281c0 m31327b(C7293e0 c7293e0, C7346c c7346c) {
        C7354f mo25426h;
        C7305g0 mo25494z = (c7346c == null || (mo25426h = c7346c.mo25426h()) == null) ? null : mo25426h.mo25494z();
        int mo25238C = c7293e0.mo25238C();
        String mo25190h = c7293e0.mo25251Q().mo25190h();
        if (mo25238C != 307 && mo25238C != 308) {
            if (mo25238C == 401) {
                return this.f26951c.mo25089e().mo25153a(mo25494z, c7293e0);
            }
            if (mo25238C == 421) {
                AbstractC7286d0 mo25183a = c7293e0.mo25251Q().mo25183a();
                if ((mo25183a != null && mo25183a.mo25223g()) || c7346c == null || !c7346c.mo25429k()) {
                    return null;
                }
                c7346c.mo25426h().mo25492x();
                return c7293e0.mo25251Q();
            } else if (mo25238C == 503) {
                C7293e0 mo25248N = c7293e0.mo25248N();
                if ((mo25248N != null && mo25248N.mo25238C() == 503) || m31331f(c7293e0, SubsamplingScaleImageView.TILE_SIZE_AUTO) != 0) {
                    return null;
                }
                return c7293e0.mo25251Q();
            } else if (mo25238C == 407) {
                C7234l.m30615c(mo25494z);
                if (mo25494z.mo25311b().type() != Proxy.Type.HTTP) {
                    throw new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy");
                }
                return this.f26951c.mo25079C().mo25153a(mo25494z, c7293e0);
            } else if (mo25238C == 408) {
                if (!this.f26951c.mo25082F()) {
                    return null;
                }
                AbstractC7286d0 mo25183a2 = c7293e0.mo25251Q().mo25183a();
                if (mo25183a2 != null && mo25183a2.mo25223g()) {
                    return null;
                }
                C7293e0 mo25248N2 = c7293e0.mo25248N();
                if ((mo25248N2 != null && mo25248N2.mo25238C() == 408) || m31331f(c7293e0, 0) > 0) {
                    return null;
                }
                return c7293e0.mo25251Q();
            } else {
                switch (mo25238C) {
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
        return m31326a(c7293e0, mo25190h);
    }

    /* renamed from: c */
    private final boolean m31328c(IOException iOException, boolean z) {
        if (iOException instanceof ProtocolException) {
            return false;
        }
        return iOException instanceof InterruptedIOException ? (iOException instanceof SocketTimeoutException) && !z : (!(iOException instanceof SSLHandshakeException) || !(iOException.getCause() instanceof CertificateException)) && !(iOException instanceof SSLPeerUnverifiedException);
    }

    /* renamed from: d */
    private final boolean m31329d(IOException iOException, C7350e c7350e, C7281c0 c7281c0, boolean z) {
        if (!this.f26951c.mo25082F()) {
            return false;
        }
        return (!z || !m31330e(iOException, c7281c0)) && m31328c(iOException, z) && c7350e.mo25461w();
    }

    /* renamed from: e */
    private final boolean m31330e(IOException iOException, C7281c0 c7281c0) {
        AbstractC7286d0 mo25183a = c7281c0.mo25183a();
        return (mo25183a != null && mo25183a.mo25223g()) || (iOException instanceof FileNotFoundException);
    }

    /* renamed from: f */
    private final int m31331f(C7293e0 c7293e0, int i) {
        String m30890H = C7293e0.m30890H(c7293e0, "Retry-After", null, 2, null);
        if (m30890H != null) {
            if (!new C7082f("\\d+").mo24811a(m30890H)) {
                return SubsamplingScaleImageView.TILE_SIZE_AUTO;
            }
            Integer valueOf = Integer.valueOf(m30890H);
            C7234l.m30616d(valueOf, "Integer.valueOf(header)");
            return valueOf.intValue();
        }
        return i;
    }

    @Override // p448h.AbstractC7530x
    public C7293e0 intercept(AbstractC7530x.AbstractC7531a abstractC7531a) {
        List m30485f;
        IOException e;
        C7346c mo25453o;
        C7281c0 m31327b;
        C7234l.m30617e(abstractC7531a, "chain");
        C7376g c7376g = (C7376g) abstractC7531a;
        C7281c0 mo25537i = c7376g.mo25537i();
        C7350e mo25533e = c7376g.mo25533e();
        m30485f = C7143l.m30485f();
        boolean z = true;
        z = false;
        C7293e0 c7293e0 = null;
        boolean z2 = true;
        int i = 0;
        while (true) {
            mo25533e.mo25447h(mo25537i, z2);
            try {
                if (mo25533e.mo25233T()) {
                    throw new IOException("Canceled");
                }
                try {
                    try {
                        C7293e0 mo25529a = c7376g.mo25529a(mo25537i);
                        if (c7293e0 != null) {
                            mo25529a = mo25529a.mo25247M().mo25270o(c7293e0.mo25247M().mo25259b(null).mo25260c()).mo25260c();
                        }
                        c7293e0 = mo25529a;
                        mo25453o = mo25533e.mo25453o();
                        m31327b = m31327b(c7293e0, mo25453o);
                    } catch (IOException e2) {
                        e = e2;
                        if (!m31329d(e, mo25533e, mo25537i, !(e instanceof C7393a))) {
                            throw C7313b.m30997U(e, m30485f);
                        }
                        m30485f = C7151t.m30503E(m30485f, e);
                        mo25533e.mo25448i(z);
                        z2 = false;
                    }
                } catch (C7363j e3) {
                    if (!m31329d(e3.mo25506c(), mo25533e, mo25537i, z)) {
                        throw C7313b.m30997U(e3.mo25505b(), m30485f);
                    }
                    e = e3.mo25505b();
                    m30485f = C7151t.m30503E(m30485f, e);
                    mo25533e.mo25448i(z);
                    z2 = false;
                }
                if (m31327b == null) {
                    if (mo25453o != null && mo25453o.mo25430l()) {
                        mo25533e.mo25463y();
                    }
                    return c7293e0;
                }
                AbstractC7286d0 mo25183a = m31327b.mo25183a();
                if (mo25183a != null && mo25183a.mo25223g()) {
                    return c7293e0;
                }
                AbstractC7296f0 mo25253b = c7293e0.mo25253b();
                if (mo25253b != null) {
                    C7313b.m31008j(mo25253b);
                }
                i++;
                if (i > 20) {
                    throw new ProtocolException("Too many follow-up requests: " + i);
                }
                mo25533e.mo25448i(z);
                mo25537i = m31327b;
                z2 = true;
            } finally {
                mo25533e.mo25448i(z);
            }
        }
    }
}
