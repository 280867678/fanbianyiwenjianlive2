package p448h.p449i0.p454g;

import java.net.ProtocolException;
import p423f.p426c0.C7095p;
import p423f.p437x.p439c.C7234l;
import p448h.AbstractC7286d0;
import p448h.AbstractC7296f0;
import p448h.AbstractC7530x;
import p448h.C7281c0;
import p448h.C7293e0;
import p448h.p449i0.C7313b;
import p448h.p449i0.p453f.C7346c;
import p462i.AbstractC7560g;
import p462i.C7570p;

/* renamed from: h.i0.g.b */
/* loaded from: classes2.dex */
public final class C7369b implements AbstractC7530x {

    /* renamed from: a */
    private final boolean f26928a;

    public C7369b(boolean z) {
        this.f26928a = z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0133, code lost:
        if (r1 != false) goto L50;
     */
    @Override // p448h.AbstractC7530x
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C7293e0 intercept(AbstractC7530x.AbstractC7531a abstractC7531a) {
        C7293e0.C7294a c7294a;
        boolean z;
        C7293e0.C7294a mo25247M;
        AbstractC7296f0 mo25433o;
        boolean m30315m;
        boolean m30315m2;
        boolean m30315m3;
        C7234l.m30617e(abstractC7531a, "chain");
        C7376g c7376g = (C7376g) abstractC7531a;
        C7346c mo25535g = c7376g.mo25535g();
        C7234l.m30615c(mo25535g);
        C7281c0 mo25537i = c7376g.mo25537i();
        AbstractC7286d0 mo25183a = mo25537i.mo25183a();
        long currentTimeMillis = System.currentTimeMillis();
        mo25535g.mo25437t(mo25537i);
        Long l = null;
        if (!C7375f.m31306b(mo25537i.mo25190h()) || mo25183a == null) {
            mo25535g.mo25432n();
            c7294a = null;
            z = true;
        } else {
            m30315m3 = C7095p.m30315m("100-continue", mo25537i.mo25186d("Expect"), true);
            if (m30315m3) {
                mo25535g.mo25424f();
                c7294a = mo25535g.mo25434p(true);
                mo25535g.mo25436r();
                z = false;
            } else {
                c7294a = null;
                z = true;
            }
            if (c7294a != null) {
                mo25535g.mo25432n();
                if (!mo25535g.mo25426h().mo25490v()) {
                    mo25535g.mo25431m();
                }
            } else if (mo25183a.mo25222f()) {
                mo25535g.mo25424f();
                mo25183a.mo25224h(C7570p.m32193c(mo25535g.mo25421c(mo25537i, true)));
            } else {
                AbstractC7560g m32193c = C7570p.m32193c(mo25535g.mo25421c(mo25537i, false));
                mo25183a.mo25224h(m32193c);
                m32193c.close();
            }
        }
        if (mo25183a == null || !mo25183a.mo25222f()) {
            mo25535g.mo25423e();
        }
        if (c7294a == null) {
            c7294a = mo25535g.mo25434p(false);
            C7234l.m30615c(c7294a);
            if (z) {
                mo25535g.mo25436r();
                z = false;
            }
        }
        C7293e0 mo25260c = c7294a.mo25274s(mo25537i).mo25264i(mo25535g.mo25426h().mo25485r()).mo25275t(currentTimeMillis).mo25272q(System.currentTimeMillis()).mo25260c();
        int mo25238C = mo25260c.mo25238C();
        if (mo25238C == 100) {
            C7293e0.C7294a mo25434p = mo25535g.mo25434p(false);
            C7234l.m30615c(mo25434p);
            if (z) {
                mo25535g.mo25436r();
            }
            mo25260c = mo25434p.mo25274s(mo25537i).mo25264i(mo25535g.mo25426h().mo25485r()).mo25275t(currentTimeMillis).mo25272q(System.currentTimeMillis()).mo25260c();
            mo25238C = mo25260c.mo25238C();
        }
        mo25535g.mo25435q(mo25260c);
        if (!this.f26928a || mo25238C != 101) {
            mo25247M = mo25260c.mo25247M();
            mo25433o = mo25535g.mo25433o(mo25260c);
        } else {
            mo25247M = mo25260c.mo25247M();
            mo25433o = C7313b.f26706c;
        }
        C7293e0 mo25260c2 = mo25247M.mo25259b(mo25433o).mo25260c();
        m30315m = C7095p.m30315m("close", mo25260c2.mo25251Q().mo25186d("Connection"), true);
        if (!m30315m) {
            m30315m2 = C7095p.m30315m("close", C7293e0.m30890H(mo25260c2, "Connection", null, 2, null), true);
        }
        mo25535g.mo25431m();
        if (mo25238C == 204 || mo25238C == 205) {
            AbstractC7296f0 mo25253b = mo25260c2.mo25253b();
            if ((mo25253b != null ? mo25253b.contentLength() : -1L) > 0) {
                StringBuilder sb = new StringBuilder();
                sb.append("HTTP ");
                sb.append(mo25238C);
                sb.append(" had non-zero Content-Length: ");
                AbstractC7296f0 mo25253b2 = mo25260c2.mo25253b();
                if (mo25253b2 != null) {
                    l = Long.valueOf(mo25253b2.contentLength());
                }
                sb.append(l);
                throw new ProtocolException(sb.toString());
            }
        }
        return mo25260c2;
    }
}
