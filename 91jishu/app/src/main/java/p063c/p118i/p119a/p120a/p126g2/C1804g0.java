package p063c.p118i.p119a.p120a.p126g2;

import android.net.Uri;
import android.text.TextUtils;
import com.google.android.exoplayer2.upstream.AbstractC4498c0;
import com.google.android.exoplayer2.upstream.C4535j0;
import com.google.android.exoplayer2.upstream.C4579q;
import com.google.android.exoplayer2.upstream.C4580r;
import com.just.agentweb.AgentWebPermissions;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import p063c.p118i.p119a.p120a.C1856i0;
import p063c.p118i.p119a.p120a.p126g2.AbstractC1794d0;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;
import p063c.p118i.p182b.p184b.AbstractC2742s;

/* renamed from: c.i.a.a.g2.g0 */
/* loaded from: classes.dex */
public final class C1804g0 implements AbstractC1808i0 {

    /* renamed from: a */
    private final AbstractC4498c0.AbstractC4501c f7823a;

    /* renamed from: b */
    private final String f7824b;

    /* renamed from: c */
    private final boolean f7825c;

    /* renamed from: d */
    private final Map<String, String> f7826d;

    public C1804g0(String str, boolean z, AbstractC4498c0.AbstractC4501c abstractC4501c) {
        C2445f.m17564a(!z || !TextUtils.isEmpty(str));
        this.f7823a = abstractC4501c;
        this.f7824b = str;
        this.f7825c = z;
        this.f7826d = new HashMap();
    }

    /* renamed from: c */
    private static byte[] m19725c(AbstractC4498c0.AbstractC4501c abstractC4501c, String str, byte[] bArr, Map<String, String> map) {
        C4535j0 c4535j0 = new C4535j0(abstractC4501c.mo26626createDataSource());
        C4580r m11018a = new C4580r.C4582b().m11009j(str).m11014e(map).m11015d(2).m11016c(bArr).m11017b(1).m11018a();
        int i = 0;
        C4580r c4580r = m11018a;
        while (true) {
            try {
                C4579q c4579q = new C4579q(c4535j0, c4580r);
                try {
                    byte[] m17418S0 = C2476p0.m17418S0(c4579q);
                    C2476p0.m17377n(c4579q);
                    return m17418S0;
                } catch (AbstractC4498c0.C4504f e) {
                    String m19724d = m19724d(e, i);
                    if (m19724d == null) {
                        throw e;
                    }
                    i++;
                    c4580r = c4580r.m11024a().m11009j(m19724d).m11018a();
                    C2476p0.m17377n(c4579q);
                }
            } catch (Exception e2) {
                throw new C1810j0(m11018a, (Uri) C2445f.m17560e(c4535j0.m11187q()), c4535j0.mo7224j(), c4535j0.m11188p(), e2);
            }
        }
    }

    /* renamed from: d */
    private static String m19724d(AbstractC4498c0.C4504f c4504f, int i) {
        Map<String, List<String>> map;
        List<String> list;
        int i2 = c4504f.f17347c;
        if (((i2 == 307 || i2 == 308) && i < 5) && (map = c4504f.f17349e) != null && (list = map.get(AgentWebPermissions.ACTION_LOCATION)) != null && !list.isEmpty()) {
            return list.get(0);
        }
        return null;
    }

    @Override // p063c.p118i.p119a.p120a.p126g2.AbstractC1808i0
    /* renamed from: a */
    public byte[] mo19722a(UUID uuid, AbstractC1794d0.C1795a c1795a) {
        String m19753b = c1795a.m19753b();
        if (this.f7825c || TextUtils.isEmpty(m19753b)) {
            m19753b = this.f7824b;
        }
        if (!TextUtils.isEmpty(m19753b)) {
            HashMap hashMap = new HashMap();
            UUID uuid2 = C1856i0.f7953e;
            hashMap.put("Content-Type", uuid2.equals(uuid) ? "text/xml" : C1856i0.f7951c.equals(uuid) ? "application/json" : "application/octet-stream");
            if (uuid2.equals(uuid)) {
                hashMap.put("SOAPAction", "http://schemas.microsoft.com/DRM/2007/03/protocols/AcquireLicense");
            }
            synchronized (this.f7826d) {
                hashMap.putAll(this.f7826d);
            }
            return m19725c(this.f7823a, m19753b, c1795a.m19754a(), hashMap);
        }
        throw new C1810j0(new C4580r.C4582b().m11010i(Uri.EMPTY).m11018a(), Uri.EMPTY, AbstractC2742s.m16169j(), 0L, new IllegalStateException("No license URL"));
    }

    @Override // p063c.p118i.p119a.p120a.p126g2.AbstractC1808i0
    /* renamed from: b */
    public byte[] mo19721b(UUID uuid, AbstractC1794d0.C1798d c1798d) {
        String m19751b = c1798d.m19751b();
        String m17449D = C2476p0.m17449D(c1798d.m19752a());
        StringBuilder sb = new StringBuilder(String.valueOf(m19751b).length() + 15 + String.valueOf(m17449D).length());
        sb.append(m19751b);
        sb.append("&signedRequest=");
        sb.append(m17449D);
        return m19725c(this.f7823a, sb.toString(), null, Collections.emptyMap());
    }

    /* renamed from: e */
    public void m19723e(String str, String str2) {
        C2445f.m17560e(str);
        C2445f.m17560e(str2);
        synchronized (this.f7826d) {
            this.f7826d.put(str, str2);
        }
    }
}
