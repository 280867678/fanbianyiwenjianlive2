package p451h.p452k0.p456f;

import java.io.IOException;
import java.net.Socket;
import java.util.List;
import p426f.C7487r;
import p426f.p440x.p442c.C7603l;
import p451h.AbstractC7902s;
import p451h.C7634a;
import p451h.C7635a0;
import p451h.C7675g0;
import p451h.C7917w;
import p451h.p452k0.C7687b;
import p451h.p452k0.p456f.C7739k;
import p451h.p452k0.p457g.AbstractC7747d;
import p451h.p452k0.p457g.C7751g;
import p451h.p452k0.p459i.C7768a;
import p451h.p452k0.p459i.C7816n;
import p451h.p452k0.p459i.EnumC7769b;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* renamed from: h.k0.f.d */
/* loaded from: classes2.dex */
public final class C7723d {

    /* renamed from: a */
    private C7739k.C7741b f30456a;

    /* renamed from: b */
    private C7739k f30457b;

    /* renamed from: c */
    private int f30458c;

    /* renamed from: d */
    private int f30459d;

    /* renamed from: e */
    private int f30460e;

    /* renamed from: f */
    private C7675g0 f30461f;

    /* renamed from: g */
    private final C7734h f30462g;

    /* renamed from: h */
    private final C7634a f30463h;

    /* renamed from: i */
    private final C7724e f30464i;

    /* renamed from: j */
    private final AbstractC7902s f30465j;

    public C7723d(C7734h c7734h, C7634a c7634a, C7724e c7724e, AbstractC7902s abstractC7902s) {
        C7603l.m1980e(c7734h, "connectionPool");
        C7603l.m1980e(c7634a, "address");
        C7603l.m1980e(c7724e, "call");
        C7603l.m1980e(abstractC7902s, "eventListener");
        this.f30462g = c7734h;
        this.f30463h = c7634a;
        this.f30464i = c7724e;
        this.f30465j = abstractC7902s;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x013a  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final C7728f m1447b(int i, int i2, int i3, int i4, boolean z) {
        List<C7675g0> m1351a;
        C7728f m1425k;
        Socket m1415v;
        if (!this.f30464i.mo1438T()) {
            C7728f m1425k2 = this.f30464i.m1425k();
            boolean z2 = true;
            if (m1425k2 != null) {
                synchronized (m1425k2) {
                    if (!m1425k2.m1383p() && m1442g(m1425k2.m1404A().m1670a().m1898l())) {
                        m1415v = null;
                        C7487r c7487r = C7487r.f29901a;
                    }
                    m1415v = this.f30464i.m1415v();
                    C7487r c7487r2 = C7487r.f29901a;
                }
                if (this.f30464i.m1425k() != null) {
                    if (m1415v != null) {
                        z2 = false;
                    }
                    if (!z2) {
                        throw new IllegalStateException("Check failed.".toString());
                    }
                    return m1425k2;
                }
                if (m1415v != null) {
                    C7687b.m1607k(m1415v);
                }
                this.f30465j.connectionReleased(this.f30464i, m1425k2);
            }
            this.f30458c = 0;
            this.f30459d = 0;
            this.f30460e = 0;
            if (!this.f30462g.m1370a(this.f30463h, this.f30464i, null, false)) {
                C7675g0 c7675g0 = this.f30461f;
                try {
                    if (c7675g0 != null) {
                        C7603l.m1982c(c7675g0);
                        this.f30461f = null;
                    } else {
                        C7739k.C7741b c7741b = this.f30456a;
                        if (c7741b != null) {
                            C7603l.m1982c(c7741b);
                            if (c7741b.m1350b()) {
                                C7739k.C7741b c7741b2 = this.f30456a;
                                C7603l.m1982c(c7741b2);
                                c7675g0 = c7741b2.m1349c();
                            }
                        }
                        C7739k c7739k = this.f30457b;
                        if (c7739k == null) {
                            c7739k = new C7739k(this.f30463h, this.f30464i.m1426j().m1868t(), this.f30464i, this.f30465j);
                            this.f30457b = c7739k;
                        }
                        C7739k.C7741b m1356d = c7739k.m1356d();
                        this.f30456a = m1356d;
                        m1351a = m1356d.m1351a();
                        if (this.f30464i.mo1438T()) {
                            throw new IOException("Canceled");
                        }
                        if (!this.f30462g.m1370a(this.f30463h, this.f30464i, m1351a, false)) {
                            c7675g0 = m1356d.m1349c();
                            C7728f c7728f = new C7728f(this.f30462g, c7675g0);
                            this.f30464i.m1413x(c7728f);
                            c7728f.m1393f(i, i2, i3, i4, z, this.f30464i, this.f30465j);
                            this.f30464i.m1413x(null);
                            this.f30464i.m1426j().m1868t().m1365a(c7728f.m1404A());
                            if (!this.f30462g.m1370a(this.f30463h, this.f30464i, m1351a, true)) {
                                m1425k = this.f30464i.m1425k();
                                C7603l.m1982c(m1425k);
                                this.f30461f = c7675g0;
                                C7687b.m1607k(c7728f.m1400E());
                                this.f30465j.connectionAcquired(this.f30464i, m1425k);
                                return m1425k;
                            }
                            synchronized (c7728f) {
                                this.f30462g.m1366e(c7728f);
                                this.f30464i.m1433c(c7728f);
                                C7487r c7487r3 = C7487r.f29901a;
                            }
                            this.f30465j.connectionAcquired(this.f30464i, c7728f);
                            return c7728f;
                        }
                    }
                    c7728f.m1393f(i, i2, i3, i4, z, this.f30464i, this.f30465j);
                    this.f30464i.m1413x(null);
                    this.f30464i.m1426j().m1868t().m1365a(c7728f.m1404A());
                    if (!this.f30462g.m1370a(this.f30463h, this.f30464i, m1351a, true)) {
                    }
                } catch (Throwable th) {
                    this.f30464i.m1413x(null);
                    throw th;
                }
                m1351a = null;
                C7728f c7728f2 = new C7728f(this.f30462g, c7675g0);
                this.f30464i.m1413x(c7728f2);
            }
            m1425k = this.f30464i.m1425k();
            C7603l.m1982c(m1425k);
            this.f30465j.connectionAcquired(this.f30464i, m1425k);
            return m1425k;
        }
        throw new IOException("Canceled");
    }

    /* renamed from: c */
    private final C7728f m1446c(int i, int i2, int i3, int i4, boolean z, boolean z2) {
        while (true) {
            C7728f m1447b = m1447b(i, i2, i3, i4, z);
            if (m1447b.m1378u(z2)) {
                return m1447b;
            }
            m1447b.m1373z();
            if (this.f30461f == null) {
                C7739k.C7741b c7741b = this.f30456a;
                boolean z3 = true;
                if (!(c7741b != null ? c7741b.m1350b() : true)) {
                    C7739k c7739k = this.f30457b;
                    if (c7739k != null) {
                        z3 = c7739k.m1358b();
                    }
                    if (!z3) {
                        throw new IOException("exhausted all routes");
                    }
                } else {
                    continue;
                }
            }
        }
    }

    /* renamed from: f */
    private final C7675g0 m1443f() {
        C7728f m1425k;
        if (this.f30458c > 1 || this.f30459d > 1 || this.f30460e > 0 || (m1425k = this.f30464i.m1425k()) == null) {
            return null;
        }
        synchronized (m1425k) {
            if (m1425k.m1382q() != 0) {
                return null;
            }
            if (C7687b.m1611g(m1425k.m1404A().m1670a().m1898l(), this.f30463h.m1898l())) {
                return m1425k.m1404A();
            }
            return null;
        }
    }

    /* renamed from: a */
    public final AbstractC7747d m1448a(C7635a0 c7635a0, C7751g c7751g) {
        C7603l.m1980e(c7635a0, "client");
        C7603l.m1980e(c7751g, "chain");
        try {
            return m1446c(c7751g.m1327f(), c7751g.m1325h(), c7751g.m1323j(), c7635a0.m1897A(), c7635a0.m1891G(), !C7603l.m1984a(c7751g.m1324i().m1780h(), "GET")).m1376w(c7635a0, c7751g);
        } catch (C7738j e) {
            m1441h(e.m1360c());
            throw e;
        } catch (IOException e2) {
            m1441h(e2);
            throw new C7738j(e2);
        }
    }

    /* renamed from: d */
    public final C7634a m1445d() {
        return this.f30463h;
    }

    /* renamed from: e */
    public final boolean m1444e() {
        C7739k c7739k;
        if (this.f30458c == 0 && this.f30459d == 0 && this.f30460e == 0) {
            return false;
        }
        if (this.f30461f != null) {
            return true;
        }
        C7675g0 m1443f = m1443f();
        if (m1443f != null) {
            this.f30461f = m1443f;
            return true;
        }
        C7739k.C7741b c7741b = this.f30456a;
        if ((c7741b != null && c7741b.m1350b()) || (c7739k = this.f30457b) == null) {
            return true;
        }
        return c7739k.m1358b();
    }

    /* renamed from: g */
    public final boolean m1442g(C7917w c7917w) {
        C7603l.m1980e(c7917w, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
        C7917w m1898l = this.f30463h.m1898l();
        return c7917w.m813n() == m1898l.m813n() && C7603l.m1984a(c7917w.m818i(), m1898l.m818i());
    }

    /* renamed from: h */
    public final void m1441h(IOException iOException) {
        C7603l.m1980e(iOException, "e");
        this.f30461f = null;
        if ((iOException instanceof C7816n) && ((C7816n) iOException).f30809a == EnumC7769b.REFUSED_STREAM) {
            this.f30458c++;
        } else if (iOException instanceof C7768a) {
            this.f30459d++;
        } else {
            this.f30460e++;
        }
    }
}
