package p446h.p447i0.p452g;

import com.efs.sdk.base.Constants;
import java.util.List;
import p421f.p424c0.C7122p;
import p421f.p425s.C7170l;
import p421f.p435x.p437c.C7261l;
import p446h.AbstractC7313d0;
import p446h.AbstractC7323f0;
import p446h.AbstractC7530o;
import p446h.AbstractC7557x;
import p446h.C7308c0;
import p446h.C7320e0;
import p446h.C7527m;
import p446h.C7560y;
import p446h.p447i0.C7340b;
import p460i.C7594m;
import p460i.C7597p;

/* renamed from: h.i0.g.a */
/* loaded from: classes2.dex */
public final class C7395a implements AbstractC7557x {

    /* renamed from: a */
    private final AbstractC7530o f29776a;

    public C7395a(AbstractC7530o abstractC7530o) {
        C7261l.m1863e(abstractC7530o, "cookieJar");
        this.f29776a = abstractC7530o;
    }

    /* renamed from: a */
    private final String m1248a(List<C7527m> list) {
        StringBuilder sb = new StringBuilder();
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                C7170l.m1972o();
            }
            C7527m c7527m = (C7527m) obj;
            if (i > 0) {
                sb.append("; ");
            }
            sb.append(c7527m.m843e());
            sb.append('=');
            sb.append(c7527m.m841g());
            i = i2;
        }
        String sb2 = sb.toString();
        C7261l.m1864d(sb2, "StringBuilder().apply(builderAction).toString()");
        return sb2;
    }

    @Override // p446h.AbstractC7557x
    public C7320e0 intercept(AbstractC7557x.AbstractC7558a abstractC7558a) {
        boolean m2145m;
        AbstractC7323f0 m1604b;
        C7261l.m1863e(abstractC7558a, "chain");
        C7308c0 mo714S = abstractC7558a.mo714S();
        C7308c0.C7309a m1665i = mo714S.m1665i();
        AbstractC7313d0 m1673a = mo714S.m1673a();
        if (m1673a != null) {
            C7560y mo284b = m1673a.mo284b();
            if (mo284b != null) {
                m1665i.m1660c("Content-Type", mo284b.toString());
            }
            long mo285a = m1673a.mo285a();
            if (mo285a != -1) {
                m1665i.m1660c("Content-Length", String.valueOf(mo285a));
                m1665i.m1656g("Transfer-Encoding");
            } else {
                m1665i.m1660c("Transfer-Encoding", "chunked");
                m1665i.m1656g("Content-Length");
            }
        }
        boolean z = false;
        if (mo714S.m1670d("Host") == null) {
            m1665i.m1660c("Host", C7340b.m1524N(mo714S.m1663k(), false, 1, null));
        }
        if (mo714S.m1670d("Connection") == null) {
            m1665i.m1660c("Connection", "Keep-Alive");
        }
        if (mo714S.m1670d("Accept-Encoding") == null && mo714S.m1670d("Range") == null) {
            m1665i.m1660c("Accept-Encoding", Constants.CP_GZIP);
            z = true;
        }
        List<C7527m> mo830b = this.f29776a.mo830b(mo714S.m1663k());
        if (!mo830b.isEmpty()) {
            m1665i.m1660c("Cookie", m1248a(mo830b));
        }
        if (mo714S.m1670d("User-Agent") == null) {
            m1665i.m1660c("User-Agent", "okhttp/4.9.1");
        }
        C7320e0 mo713a = abstractC7558a.mo713a(m1665i.m1662a());
        C7401e.m1239f(this.f29776a, mo714S.m1663k(), mo713a.m1614I());
        C7320e0.C7321a m1583s = mo713a.m1610M().m1583s(mo714S);
        if (z) {
            m2145m = C7122p.m2145m(Constants.CP_GZIP, C7320e0.m1615H(mo713a, "Content-Encoding", null, 2, null), true);
            if (m2145m && C7401e.m1243b(mo713a) && (m1604b = mo713a.m1604b()) != null) {
                C7594m c7594m = new C7594m(m1604b.source());
                m1583s.m1591k(mo713a.m1614I().m799d().m787i("Content-Encoding").m787i("Content-Length").m790f());
                m1583s.m1600b(new C7404h(C7320e0.m1615H(mo713a, "Content-Type", null, 2, null), -1L, C7597p.m568d(c7594m)));
            }
        }
        return m1583s.m1599c();
    }
}
