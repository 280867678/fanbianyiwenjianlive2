package p448h.p449i0.p453f;

import java.io.IOException;
import java.net.Socket;
import java.util.List;
import p423f.C7118r;
import p423f.p437x.p439c.C7234l;
import p448h.AbstractC7511s;
import p448h.C7264a;
import p448h.C7265a0;
import p448h.C7305g0;
import p448h.C7526w;
import p448h.p449i0.C7313b;
import p448h.p449i0.p453f.C7364k;
import p448h.p449i0.p454g.AbstractC7372d;
import p448h.p449i0.p454g.C7376g;
import p448h.p449i0.p456i.C7393a;
import p448h.p449i0.p456i.C7441n;
import p448h.p449i0.p456i.EnumC7394b;
import p485tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* renamed from: h.i0.f.d */
/* loaded from: classes2.dex */
public final class C7349d {

    /* renamed from: a */
    private C7364k.C7366b f26847a;

    /* renamed from: b */
    private C7364k f26848b;

    /* renamed from: c */
    private int f26849c;

    /* renamed from: d */
    private int f26850d;

    /* renamed from: e */
    private int f26851e;

    /* renamed from: f */
    private C7305g0 f26852f;

    /* renamed from: g */
    private final C7359h f26853g;

    /* renamed from: h */
    private final C7264a f26854h;

    /* renamed from: i */
    private final C7350e f26855i;

    /* renamed from: j */
    private final AbstractC7511s f26856j;

    public C7349d(C7359h c7359h, C7264a c7264a, C7350e c7350e, AbstractC7511s abstractC7511s) {
        C7234l.m30617e(c7359h, "connectionPool");
        C7234l.m30617e(c7264a, "address");
        C7234l.m30617e(c7350e, "call");
        C7234l.m30617e(abstractC7511s, "eventListener");
        this.f26853g = c7359h;
        this.f26854h = c7264a;
        this.f26855i = c7350e;
        this.f26856j = abstractC7511s;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x013a  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final C7354f m31179b(int i, int i2, int i3, int i4, boolean z) {
        List<C7305g0> mo25510a;
        C7354f mo25450k;
        Socket mo25460v;
        if (!this.f26855i.mo25233T()) {
            C7354f mo25450k2 = this.f26855i.mo25450k();
            boolean z2 = true;
            if (mo25450k2 != null) {
                synchronized (mo25450k2) {
                    if (!mo25450k2.mo25483p() && mo25442g(mo25450k2.mo25494z().mo25310a().mo25075l())) {
                        mo25460v = null;
                        C7118r c7118r = C7118r.f26294a;
                    }
                    mo25460v = this.f26855i.mo25460v();
                    C7118r c7118r2 = C7118r.f26294a;
                }
                if (this.f26855i.mo25450k() != null) {
                    if (mo25460v != null) {
                        z2 = false;
                    }
                    if (!z2) {
                        throw new IllegalStateException("Check failed.".toString());
                    }
                    return mo25450k2;
                }
                if (mo25460v != null) {
                    C7313b.m31009k(mo25460v);
                }
                this.f26856j.connectionReleased(this.f26855i, mo25450k2);
            }
            this.f26849c = 0;
            this.f26850d = 0;
            this.f26851e = 0;
            if (!this.f26853g.mo25497a(this.f26854h, this.f26855i, null, false)) {
                C7305g0 c7305g0 = this.f26852f;
                try {
                    if (c7305g0 != null) {
                        C7234l.m30615c(c7305g0);
                        this.f26852f = null;
                    } else {
                        C7364k.C7366b c7366b = this.f26847a;
                        if (c7366b != null) {
                            C7234l.m30615c(c7366b);
                            if (c7366b.mo25511b()) {
                                C7364k.C7366b c7366b2 = this.f26847a;
                                C7234l.m30615c(c7366b2);
                                c7305g0 = c7366b2.mo25512c();
                            }
                        }
                        C7364k c7364k = this.f26848b;
                        if (c7364k == null) {
                            c7364k = new C7364k(this.f26854h, this.f26855i.mo25449j().mo25103t(), this.f26855i, this.f26856j);
                            this.f26848b = c7364k;
                        }
                        C7364k.C7366b mo25508d = c7364k.mo25508d();
                        this.f26847a = mo25508d;
                        mo25510a = mo25508d.mo25510a();
                        if (this.f26855i.mo25233T()) {
                            throw new IOException("Canceled");
                        }
                        if (!this.f26853g.mo25497a(this.f26854h, this.f26855i, mo25510a, false)) {
                            c7305g0 = mo25508d.mo25512c();
                            C7354f c7354f = new C7354f(this.f26853g, c7305g0);
                            this.f26855i.mo25462x(c7354f);
                            c7354f.mo25479f(i, i2, i3, i4, z, this.f26855i, this.f26856j);
                            this.f26855i.mo25462x(null);
                            this.f26855i.mo25449j().mo25103t().mo25501a(c7354f.mo25494z());
                            if (!this.f26853g.mo25497a(this.f26854h, this.f26855i, mo25510a, true)) {
                                mo25450k = this.f26855i.mo25450k();
                                C7234l.m30615c(mo25450k);
                                this.f26852f = c7305g0;
                                C7313b.m31009k(c7354f.mo25474D());
                                this.f26856j.connectionAcquired(this.f26855i, mo25450k);
                                return mo25450k;
                            }
                            synchronized (c7354f) {
                                this.f26853g.mo25500e(c7354f);
                                this.f26855i.mo25444c(c7354f);
                                C7118r c7118r3 = C7118r.f26294a;
                            }
                            this.f26856j.connectionAcquired(this.f26855i, c7354f);
                            return c7354f;
                        }
                    }
                    c7354f.mo25479f(i, i2, i3, i4, z, this.f26855i, this.f26856j);
                    this.f26855i.mo25462x(null);
                    this.f26855i.mo25449j().mo25103t().mo25501a(c7354f.mo25494z());
                    if (!this.f26853g.mo25497a(this.f26854h, this.f26855i, mo25510a, true)) {
                    }
                } catch (Throwable th) {
                    this.f26855i.mo25462x(null);
                    throw th;
                }
                mo25510a = null;
                C7354f c7354f2 = new C7354f(this.f26853g, c7305g0);
                this.f26855i.mo25462x(c7354f2);
            }
            mo25450k = this.f26855i.mo25450k();
            C7234l.m30615c(mo25450k);
            this.f26856j.connectionAcquired(this.f26855i, mo25450k);
            return mo25450k;
        }
        throw new IOException("Canceled");
    }

    /* renamed from: c */
    private final C7354f m31180c(int i, int i2, int i3, int i4, boolean z, boolean z2) {
        while (true) {
            C7354f m31179b = m31179b(i, i2, i3, i4, z);
            if (m31179b.mo25489u(z2)) {
                return m31179b;
            }
            m31179b.mo25493y();
            if (this.f26852f == null) {
                C7364k.C7366b c7366b = this.f26847a;
                boolean z3 = true;
                if (!(c7366b != null ? c7366b.mo25511b() : true)) {
                    C7364k c7364k = this.f26848b;
                    if (c7364k != null) {
                        z3 = c7364k.mo25507b();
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
    private final C7305g0 m31181f() {
        C7354f mo25450k;
        if (this.f26849c > 1 || this.f26850d > 1 || this.f26851e > 0 || (mo25450k = this.f26855i.mo25450k()) == null) {
            return null;
        }
        synchronized (mo25450k) {
            if (mo25450k.mo25484q() != 0) {
                return null;
            }
            if (C7313b.m31005g(mo25450k.mo25494z().mo25310a().mo25075l(), this.f26854h.mo25075l())) {
                return mo25450k.mo25494z();
            }
            return null;
        }
    }

    /* renamed from: a */
    public final AbstractC7372d mo25439a(C7265a0 c7265a0, C7376g c7376g) {
        C7234l.m30617e(c7265a0, "client");
        C7234l.m30617e(c7376g, "chain");
        try {
            return m31180c(c7376g.mo25534f(), c7376g.mo25536h(), c7376g.mo25538j(), c7265a0.mo25109z(), c7265a0.mo25082F(), !C7234l.m30613a(c7376g.mo25537i().mo25190h(), "GET")).mo25491w(c7265a0, c7376g);
        } catch (C7363j e) {
            mo25443h(e.mo25506c());
            throw e;
        } catch (IOException e2) {
            mo25443h(e2);
            throw new C7363j(e2);
        }
    }

    /* renamed from: d */
    public final C7264a mo25440d() {
        return this.f26854h;
    }

    /* renamed from: e */
    public final boolean mo25441e() {
        C7364k c7364k;
        if (this.f26849c == 0 && this.f26850d == 0 && this.f26851e == 0) {
            return false;
        }
        if (this.f26852f != null) {
            return true;
        }
        C7305g0 m31181f = m31181f();
        if (m31181f != null) {
            this.f26852f = m31181f;
            return true;
        }
        C7364k.C7366b c7366b = this.f26847a;
        if ((c7366b != null && c7366b.mo25511b()) || (c7364k = this.f26848b) == null) {
            return true;
        }
        return c7364k.mo25507b();
    }

    /* renamed from: g */
    public final boolean mo25442g(C7526w c7526w) {
        C7234l.m30617e(c7526w, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
        C7526w mo25075l = this.f26854h.mo25075l();
        return c7526w.mo25898n() == mo25075l.mo25898n() && C7234l.m30613a(c7526w.mo25893i(), mo25075l.mo25893i());
    }

    /* renamed from: h */
    public final void mo25443h(IOException iOException) {
        C7234l.m30617e(iOException, "e");
        this.f26852f = null;
        if ((iOException instanceof C7441n) && ((C7441n) iOException).f27197a == EnumC7394b.REFUSED_STREAM) {
            this.f26849c++;
        } else if (iOException instanceof C7393a) {
            this.f26850d++;
        } else {
            this.f26851e++;
        }
    }
}
