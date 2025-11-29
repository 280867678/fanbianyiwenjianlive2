package p063c.p118i.p119a.p120a.p126g2;

import android.net.Uri;
import com.google.android.exoplayer2.upstream.AbstractC4498c0;
import com.google.android.exoplayer2.upstream.C4590w;
import java.util.Map;
import p063c.p118i.p119a.p120a.C1603a1;
import p063c.p118i.p119a.p120a.p126g2.C1827r;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;
import p063c.p118i.p182b.p186d.C2764c;

/* renamed from: c.i.a.a.g2.s */
/* loaded from: classes.dex */
public final class C1835s implements AbstractC1849z {

    /* renamed from: a */
    private final Object f7911a = new Object();

    /* renamed from: b */
    private C1603a1.C1608e f7912b;

    /* renamed from: c */
    private AbstractC1847y f7913c;

    /* renamed from: d */
    private AbstractC4498c0.AbstractC4501c f7914d;

    /* renamed from: e */
    private String f7915e;

    /* renamed from: b */
    private AbstractC1847y m19660b(C1603a1.C1608e c1608e) {
        AbstractC4498c0.AbstractC4501c abstractC4501c = this.f7914d;
        if (abstractC4501c == null) {
            abstractC4501c = new C4590w.C4592b().m10953b(this.f7915e);
        }
        Uri uri = c1608e.f7178b;
        C1804g0 c1804g0 = new C1804g0(uri == null ? null : uri.toString(), c1608e.f7182f, abstractC4501c);
        for (Map.Entry<String, String> entry : c1608e.f7179c.entrySet()) {
            c1804g0.m19723e(entry.getKey(), entry.getValue());
        }
        C1827r m19672a = new C1827r.C1829b().m19668e(c1608e.f7177a, C1802f0.f7817a).m19671b(c1608e.f7180d).m19670c(c1608e.f7181e).m19669d(C2764c.m16101h(c1608e.f7183g)).m19672a(c1804g0);
        m19672a.m19673t(0, c1608e.m20342a());
        return m19672a;
    }

    @Override // p063c.p118i.p119a.p120a.p126g2.AbstractC1849z
    /* renamed from: a */
    public AbstractC1847y mo19612a(C1603a1 c1603a1) {
        AbstractC1847y abstractC1847y;
        C2445f.m17560e(c1603a1.f7138b);
        C1603a1.C1608e c1608e = c1603a1.f7138b.f7193c;
        if (c1608e == null || C2476p0.f10472a < 18) {
            return AbstractC1847y.f7930a;
        }
        synchronized (this.f7911a) {
            if (!C2476p0.m17401b(c1608e, this.f7912b)) {
                this.f7912b = c1608e;
                this.f7913c = m19660b(c1608e);
            }
            abstractC1847y = (AbstractC1847y) C2445f.m17560e(this.f7913c);
        }
        return abstractC1847y;
    }
}
