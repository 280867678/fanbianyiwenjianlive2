package p446h.p447i0.p451f;

import java.io.IOException;
import java.net.Socket;
import java.util.List;
import p421f.C7145r;
import p421f.p435x.p437c.C7261l;
import p446h.AbstractC7538s;
import p446h.C7291a;
import p446h.C7292a0;
import p446h.C7332g0;
import p446h.C7553w;
import p446h.p447i0.C7340b;
import p446h.p447i0.p451f.C7391k;
import p446h.p447i0.p452g.AbstractC7399d;
import p446h.p447i0.p452g.C7403g;
import p446h.p447i0.p454i.C7420a;
import p446h.p447i0.p454i.C7468n;
import p446h.p447i0.p454i.EnumC7421b;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* renamed from: h.i0.f.d */
/* loaded from: classes2.dex */
public final class C7376d {

    /* renamed from: a */
    private C7391k.C7393b f29696a;

    /* renamed from: b */
    private C7391k f29697b;

    /* renamed from: c */
    private int f29698c;

    /* renamed from: d */
    private int f29699d;

    /* renamed from: e */
    private int f29700e;

    /* renamed from: f */
    private C7332g0 f29701f;

    /* renamed from: g */
    private final C7386h f29702g;

    /* renamed from: h */
    private final C7291a f29703h;

    /* renamed from: i */
    private final C7377e f29704i;

    /* renamed from: j */
    private final AbstractC7538s f29705j;

    public C7376d(C7386h c7386h, C7291a c7291a, C7377e c7377e, AbstractC7538s abstractC7538s) {
        C7261l.m1863e(c7386h, "connectionPool");
        C7261l.m1863e(c7291a, "address");
        C7261l.m1863e(c7377e, "call");
        C7261l.m1863e(abstractC7538s, "eventListener");
        this.f29702g = c7386h;
        this.f29703h = c7291a;
        this.f29704i = c7377e;
        this.f29705j = abstractC7538s;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x013a  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final C7381f m1347b(int i, int i2, int i3, int i4, boolean z) {
        List<C7332g0> m1252a;
        C7381f m1325k;
        Socket m1315v;
        if (!this.f29704i.mo1338T()) {
            C7381f m1325k2 = this.f29704i.m1325k();
            boolean z2 = true;
            if (m1325k2 != null) {
                synchronized (m1325k2) {
                    if (!m1325k2.m1284p() && m1342g(m1325k2.m1274z().m1559a().m1781l())) {
                        m1315v = null;
                        C7145r c7145r = C7145r.f29143a;
                    }
                    m1315v = this.f29704i.m1315v();
                    C7145r c7145r2 = C7145r.f29143a;
                }
                if (this.f29704i.m1325k() != null) {
                    if (m1315v != null) {
                        z2 = false;
                    }
                    if (!z2) {
                        throw new IllegalStateException("Check failed.".toString());
                    }
                    return m1325k2;
                }
                if (m1315v != null) {
                    C7340b.m1505k(m1315v);
                }
                this.f29705j.connectionReleased(this.f29704i, m1325k2);
            }
            this.f29698c = 0;
            this.f29699d = 0;
            this.f29700e = 0;
            if (!this.f29702g.m1271a(this.f29703h, this.f29704i, null, false)) {
                C7332g0 c7332g0 = this.f29701f;
                try {
                    if (c7332g0 != null) {
                        C7261l.m1865c(c7332g0);
                        this.f29701f = null;
                    } else {
                        C7391k.C7393b c7393b = this.f29696a;
                        if (c7393b != null) {
                            C7261l.m1865c(c7393b);
                            if (c7393b.m1251b()) {
                                C7391k.C7393b c7393b2 = this.f29696a;
                                C7261l.m1865c(c7393b2);
                                c7332g0 = c7393b2.m1250c();
                            }
                        }
                        C7391k c7391k = this.f29697b;
                        if (c7391k == null) {
                            c7391k = new C7391k(this.f29703h, this.f29704i.m1326j().m1752t(), this.f29704i, this.f29705j);
                            this.f29697b = c7391k;
                        }
                        C7391k.C7393b m1257d = c7391k.m1257d();
                        this.f29696a = m1257d;
                        m1252a = m1257d.m1252a();
                        if (this.f29704i.mo1338T()) {
                            throw new IOException("Canceled");
                        }
                        if (!this.f29702g.m1271a(this.f29703h, this.f29704i, m1252a, false)) {
                            c7332g0 = m1257d.m1250c();
                            C7381f c7381f = new C7381f(this.f29702g, c7332g0);
                            this.f29704i.m1313x(c7381f);
                            c7381f.m1294f(i, i2, i3, i4, z, this.f29704i, this.f29705j);
                            this.f29704i.m1313x(null);
                            this.f29704i.m1326j().m1752t().m1266a(c7381f.m1274z());
                            if (!this.f29702g.m1271a(this.f29703h, this.f29704i, m1252a, true)) {
                                m1325k = this.f29704i.m1325k();
                                C7261l.m1865c(m1325k);
                                this.f29701f = c7332g0;
                                C7340b.m1505k(c7381f.m1301D());
                                this.f29705j.connectionAcquired(this.f29704i, m1325k);
                                return m1325k;
                            }
                            synchronized (c7381f) {
                                this.f29702g.m1267e(c7381f);
                                this.f29704i.m1333c(c7381f);
                                C7145r c7145r3 = C7145r.f29143a;
                            }
                            this.f29705j.connectionAcquired(this.f29704i, c7381f);
                            return c7381f;
                        }
                    }
                    c7381f.m1294f(i, i2, i3, i4, z, this.f29704i, this.f29705j);
                    this.f29704i.m1313x(null);
                    this.f29704i.m1326j().m1752t().m1266a(c7381f.m1274z());
                    if (!this.f29702g.m1271a(this.f29703h, this.f29704i, m1252a, true)) {
                    }
                } catch (Throwable th) {
                    this.f29704i.m1313x(null);
                    throw th;
                }
                m1252a = null;
                C7381f c7381f2 = new C7381f(this.f29702g, c7332g0);
                this.f29704i.m1313x(c7381f2);
            }
            m1325k = this.f29704i.m1325k();
            C7261l.m1865c(m1325k);
            this.f29705j.connectionAcquired(this.f29704i, m1325k);
            return m1325k;
        }
        throw new IOException("Canceled");
    }

    /* renamed from: c */
    private final C7381f m1346c(int i, int i2, int i3, int i4, boolean z, boolean z2) {
        while (true) {
            C7381f m1347b = m1347b(i, i2, i3, i4, z);
            if (m1347b.m1279u(z2)) {
                return m1347b;
            }
            m1347b.m1275y();
            if (this.f29701f == null) {
                C7391k.C7393b c7393b = this.f29696a;
                boolean z3 = true;
                if (!(c7393b != null ? c7393b.m1251b() : true)) {
                    C7391k c7391k = this.f29697b;
                    if (c7391k != null) {
                        z3 = c7391k.m1259b();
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
    private final C7332g0 m1343f() {
        C7381f m1325k;
        if (this.f29698c > 1 || this.f29699d > 1 || this.f29700e > 0 || (m1325k = this.f29704i.m1325k()) == null) {
            return null;
        }
        synchronized (m1325k) {
            if (m1325k.m1283q() != 0) {
                return null;
            }
            if (C7340b.m1509g(m1325k.m1274z().m1559a().m1781l(), this.f29703h.m1781l())) {
                return m1325k.m1274z();
            }
            return null;
        }
    }

    /* renamed from: a */
    public final AbstractC7399d m1348a(C7292a0 c7292a0, C7403g c7403g) {
        C7261l.m1863e(c7292a0, "client");
        C7261l.m1863e(c7403g, "chain");
        try {
            return m1346c(c7403g.m1228f(), c7403g.m1226h(), c7403g.m1224j(), c7292a0.m1746z(), c7292a0.m1775F(), !C7261l.m1867a(c7403g.m1225i().m1666h(), "GET")).m1277w(c7292a0, c7403g);
        } catch (C7390j e) {
            m1341h(e.m1261c());
            throw e;
        } catch (IOException e2) {
            m1341h(e2);
            throw new C7390j(e2);
        }
    }

    /* renamed from: d */
    public final C7291a m1345d() {
        return this.f29703h;
    }

    /* renamed from: e */
    public final boolean m1344e() {
        C7391k c7391k;
        if (this.f29698c == 0 && this.f29699d == 0 && this.f29700e == 0) {
            return false;
        }
        if (this.f29701f != null) {
            return true;
        }
        C7332g0 m1343f = m1343f();
        if (m1343f != null) {
            this.f29701f = m1343f;
            return true;
        }
        C7391k.C7393b c7393b = this.f29696a;
        if ((c7393b != null && c7393b.m1251b()) || (c7391k = this.f29697b) == null) {
            return true;
        }
        return c7391k.m1259b();
    }

    /* renamed from: g */
    public final boolean m1342g(C7553w c7553w) {
        C7261l.m1863e(c7553w, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
        C7553w m1781l = this.f29703h.m1781l();
        return c7553w.m765n() == m1781l.m765n() && C7261l.m1867a(c7553w.m770i(), m1781l.m770i());
    }

    /* renamed from: h */
    public final void m1341h(IOException iOException) {
        C7261l.m1863e(iOException, "e");
        this.f29701f = null;
        if ((iOException instanceof C7468n) && ((C7468n) iOException).f30046a == EnumC7421b.REFUSED_STREAM) {
            this.f29698c++;
        } else if (iOException instanceof C7420a) {
            this.f29699d++;
        } else {
            this.f29700e++;
        }
    }
}
