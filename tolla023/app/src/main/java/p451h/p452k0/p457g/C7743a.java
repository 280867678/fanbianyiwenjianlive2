package p451h.p452k0.p457g;

import com.efs.sdk.base.Constants;
import java.util.List;
import p426f.p429c0.C7464p;
import p426f.p430s.C7512l;
import p426f.p440x.p442c.C7603l;
import p451h.AbstractC7656d0;
import p451h.AbstractC7666f0;
import p451h.AbstractC7894o;
import p451h.AbstractC7921x;
import p451h.C7651c0;
import p451h.C7663e0;
import p451h.C7891m;
import p451h.C7924y;
import p451h.p452k0.C7687b;
import p466i.C7961n;
import p466i.C7964q;

/* renamed from: h.k0.g.a */
/* loaded from: classes2.dex */
public final class C7743a implements AbstractC7921x {

    /* renamed from: a */
    private final AbstractC7894o f30539a;

    public C7743a(AbstractC7894o abstractC7894o) {
        C7603l.m1980e(abstractC7894o, "cookieJar");
        this.f30539a = abstractC7894o;
    }

    /* renamed from: a */
    private final String m1347a(List<C7891m> list) {
        StringBuilder sb = new StringBuilder();
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                C7512l.m2091p();
            }
            C7891m c7891m = (C7891m) obj;
            if (i > 0) {
                sb.append("; ");
            }
            sb.append(c7891m.m891e());
            sb.append('=');
            sb.append(c7891m.m889g());
            i = i2;
        }
        String sb2 = sb.toString();
        C7603l.m1981d(sb2, "StringBuilder().apply(builderAction).toString()");
        return sb2;
    }

    @Override // p451h.AbstractC7921x
    public C7663e0 intercept(AbstractC7921x.AbstractC7922a abstractC7922a) {
        boolean m2271m;
        AbstractC7666f0 m1715b;
        C7603l.m1980e(abstractC7922a, "chain");
        C7651c0 mo762S = abstractC7922a.mo762S();
        C7651c0.C7652a m1779i = mo762S.m1779i();
        AbstractC7656d0 m1787a = mo762S.m1787a();
        if (m1787a != null) {
            C7924y mo316b = m1787a.mo316b();
            if (mo316b != null) {
                m1779i.m1774c("Content-Type", mo316b.toString());
            }
            long mo317a = m1787a.mo317a();
            if (mo317a != -1) {
                m1779i.m1774c("Content-Length", String.valueOf(mo317a));
                m1779i.m1770g("Transfer-Encoding");
            } else {
                m1779i.m1774c("Transfer-Encoding", "chunked");
                m1779i.m1770g("Content-Length");
            }
        }
        boolean z = false;
        if (mo762S.m1784d("Host") == null) {
            m1779i.m1774c("Host", C7687b.m1626P(mo762S.m1777k(), false, 1, null));
        }
        if (mo762S.m1784d("Connection") == null) {
            m1779i.m1774c("Connection", "Keep-Alive");
        }
        if (mo762S.m1784d("Accept-Encoding") == null && mo762S.m1784d("Range") == null) {
            m1779i.m1774c("Accept-Encoding", Constants.CP_GZIP);
            z = true;
        }
        List<C7891m> mo878b = this.f30539a.mo878b(mo762S.m1777k());
        if (!mo878b.isEmpty()) {
            m1779i.m1774c("Cookie", m1347a(mo878b));
        }
        if (mo762S.m1784d("User-Agent") == null) {
            m1779i.m1774c("User-Agent", "okhttp/4.9.1");
        }
        C7663e0 mo761a = abstractC7922a.mo761a(m1779i.m1776a());
        C7749e.m1338f(this.f30539a, mo762S.m1777k(), mo761a.m1725K());
        C7663e0.C7664a m1694s = mo761a.m1721O().m1694s(mo762S);
        if (z) {
            m2271m = C7464p.m2271m(Constants.CP_GZIP, C7663e0.m1726J(mo761a, "Content-Encoding", null, 2, null), true);
            if (m2271m && C7749e.m1342b(mo761a) && (m1715b = mo761a.m1715b()) != null) {
                C7961n c7961n = new C7961n(m1715b.source());
                m1694s.m1702k(mo761a.m1725K().m847d().m835i("Content-Encoding").m835i("Content-Length").m838f());
                m1694s.m1711b(new C7752h(C7663e0.m1726J(mo761a, "Content-Type", null, 2, null), -1L, C7964q.m603d(c7961n)));
            }
        }
        return m1694s.m1710c();
    }
}
