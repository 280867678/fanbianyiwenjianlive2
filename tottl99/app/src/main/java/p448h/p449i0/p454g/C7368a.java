package p448h.p449i0.p454g;

import com.efs.sdk.base.Constants;
import java.util.List;
import p423f.p426c0.C7095p;
import p423f.p427s.C7143l;
import p423f.p437x.p439c.C7234l;
import p448h.AbstractC7286d0;
import p448h.AbstractC7296f0;
import p448h.AbstractC7503o;
import p448h.AbstractC7530x;
import p448h.C7281c0;
import p448h.C7293e0;
import p448h.C7500m;
import p448h.C7533y;
import p448h.p449i0.C7313b;
import p462i.C7567m;
import p462i.C7570p;

/* renamed from: h.i0.g.a */
/* loaded from: classes2.dex */
public final class C7368a implements AbstractC7530x {

    /* renamed from: a */
    private final AbstractC7503o f26927a;

    public C7368a(AbstractC7503o abstractC7503o) {
        C7234l.m30617e(abstractC7503o, "cookieJar");
        this.f26927a = abstractC7503o;
    }

    /* renamed from: a */
    private final String m31286a(List<C7500m> list) {
        StringBuilder sb = new StringBuilder();
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                C7143l.m30494o();
            }
            C7500m c7500m = (C7500m) obj;
            if (i > 0) {
                sb.append("; ");
            }
            sb.append(c7500m.mo25819e());
            sb.append('=');
            sb.append(c7500m.mo25822g());
            i = i2;
        }
        String sb2 = sb.toString();
        C7234l.m30616d(sb2, "StringBuilder().apply(builderAction).toString()");
        return sb2;
    }

    @Override // p448h.AbstractC7530x
    public C7293e0 intercept(AbstractC7530x.AbstractC7531a abstractC7531a) {
        boolean m30315m;
        AbstractC7296f0 mo25253b;
        C7234l.m30617e(abstractC7531a, "chain");
        C7281c0 mo25528S = abstractC7531a.mo25528S();
        C7281c0.C7282a mo25191i = mo25528S.mo25191i();
        AbstractC7286d0 mo25183a = mo25528S.mo25183a();
        if (mo25183a != null) {
            C7533y mo25221b = mo25183a.mo25221b();
            if (mo25221b != null) {
                mo25191i.mo25197c("Content-Type", mo25221b.toString());
            }
            long mo25220a = mo25183a.mo25220a();
            if (mo25220a != -1) {
                mo25191i.mo25197c("Content-Length", String.valueOf(mo25220a));
                mo25191i.mo25201g("Transfer-Encoding");
            } else {
                mo25191i.mo25197c("Transfer-Encoding", "chunked");
                mo25191i.mo25201g("Content-Length");
            }
        }
        boolean z = false;
        if (mo25528S.mo25186d("Host") == null) {
            mo25191i.mo25197c("Host", C7313b.m30990N(mo25528S.mo25193k(), false, 1, null));
        }
        if (mo25528S.mo25186d("Connection") == null) {
            mo25191i.mo25197c("Connection", "Keep-Alive");
        }
        if (mo25528S.mo25186d("Accept-Encoding") == null && mo25528S.mo25186d("Range") == null) {
            mo25191i.mo25197c("Accept-Encoding", Constants.CP_GZIP);
            z = true;
        }
        List<C7500m> mo25829b = this.f26927a.mo25829b(mo25528S.mo25193k());
        if (!mo25829b.isEmpty()) {
            mo25191i.mo25197c("Cookie", m31286a(mo25829b));
        }
        if (mo25528S.mo25186d("User-Agent") == null) {
            mo25191i.mo25197c("User-Agent", "okhttp/4.9.1");
        }
        C7293e0 mo25529a = abstractC7531a.mo25529a(mo25191i.mo25195a());
        C7374e.m31303f(this.f26927a, mo25528S.mo25193k(), mo25529a.mo25243I());
        C7293e0.C7294a mo25274s = mo25529a.mo25247M().mo25274s(mo25528S);
        if (z) {
            m30315m = C7095p.m30315m(Constants.CP_GZIP, C7293e0.m30890H(mo25529a, "Content-Encoding", null, 2, null), true);
            if (m30315m && C7374e.m31299b(mo25529a) && (mo25253b = mo25529a.mo25253b()) != null) {
                C7567m c7567m = new C7567m(mo25253b.source());
                mo25274s.mo25266k(mo25529a.mo25243I().mo25866d().mo25882i("Content-Encoding").mo25882i("Content-Length").mo25879f());
                mo25274s.mo25259b(new C7377h(C7293e0.m30890H(mo25529a, "Content-Type", null, 2, null), -1L, C7570p.m32194d(c7567m)));
            }
        }
        return mo25274s.mo25260c();
    }
}
