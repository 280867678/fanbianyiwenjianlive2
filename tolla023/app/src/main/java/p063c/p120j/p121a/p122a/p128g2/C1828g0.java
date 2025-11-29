package p063c.p120j.p121a.p122a.p128g2;

import android.net.Uri;
import android.text.TextUtils;
import com.google.android.exoplayer2.upstream.AbstractC4571c0;
import com.google.android.exoplayer2.upstream.C4608j0;
import com.google.android.exoplayer2.upstream.C4652q;
import com.google.android.exoplayer2.upstream.C4653r;
import com.just.agentweb.AgentWebPermissions;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import p063c.p120j.p121a.p122a.C1880i0;
import p063c.p120j.p121a.p122a.p128g2.AbstractC1818d0;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;
import p063c.p120j.p184b.p186b.AbstractC2766s;

/* renamed from: c.j.a.a.g2.g0 */
/* loaded from: classes.dex */
public final class C1828g0 implements AbstractC1832i0 {

    /* renamed from: a */
    private final AbstractC4571c0.AbstractC4574c f7851a;

    /* renamed from: b */
    private final String f7852b;

    /* renamed from: c */
    private final boolean f7853c;

    /* renamed from: d */
    private final Map<String, String> f7854d;

    public C1828g0(String str, boolean z, AbstractC4571c0.AbstractC4574c abstractC4574c) {
        C2469f.m18571a(!z || !TextUtils.isEmpty(str));
        this.f7851a = abstractC4574c;
        this.f7852b = str;
        this.f7853c = z;
        this.f7854d = new HashMap();
    }

    /* renamed from: c */
    private static byte[] m20732c(AbstractC4571c0.AbstractC4574c abstractC4574c, String str, byte[] bArr, Map<String, String> map) {
        C4608j0 c4608j0 = new C4608j0(abstractC4574c.mo27661createDataSource());
        C4653r m11928a = new C4653r.C4655b().m11919j(str).m11924e(map).m11925d(2).m11926c(bArr).m11927b(1).m11928a();
        int i = 0;
        C4653r c4653r = m11928a;
        while (true) {
            try {
                C4652q c4652q = new C4652q(c4608j0, c4653r);
                try {
                    byte[] m18425S0 = C2500p0.m18425S0(c4652q);
                    C2500p0.m18384n(c4652q);
                    return m18425S0;
                } catch (AbstractC4571c0.C4577f e) {
                    String m20731d = m20731d(e, i);
                    if (m20731d == null) {
                        throw e;
                    }
                    i++;
                    c4653r = c4653r.m11934a().m11919j(m20731d).m11928a();
                    C2500p0.m18384n(c4652q);
                }
            } catch (Exception e2) {
                throw new C1834j0(m11928a, (Uri) C2469f.m18567e(c4608j0.m12097q()), c4608j0.mo7985j(), c4608j0.m12098p(), e2);
            }
        }
    }

    /* renamed from: d */
    private static String m20731d(AbstractC4571c0.C4577f c4577f, int i) {
        Map<String, List<String>> map;
        List<String> list;
        int i2 = c4577f.f17520c;
        if (((i2 == 307 || i2 == 308) && i < 5) && (map = c4577f.f17522e) != null && (list = map.get(AgentWebPermissions.ACTION_LOCATION)) != null && !list.isEmpty()) {
            return list.get(0);
        }
        return null;
    }

    @Override // p063c.p120j.p121a.p122a.p128g2.AbstractC1832i0
    /* renamed from: a */
    public byte[] mo20729a(UUID uuid, AbstractC1818d0.C1819a c1819a) {
        String m20760b = c1819a.m20760b();
        if (this.f7853c || TextUtils.isEmpty(m20760b)) {
            m20760b = this.f7852b;
        }
        if (!TextUtils.isEmpty(m20760b)) {
            HashMap hashMap = new HashMap();
            UUID uuid2 = C1880i0.f7981e;
            hashMap.put("Content-Type", uuid2.equals(uuid) ? "text/xml" : C1880i0.f7979c.equals(uuid) ? "application/json" : "application/octet-stream");
            if (uuid2.equals(uuid)) {
                hashMap.put("SOAPAction", "http://schemas.microsoft.com/DRM/2007/03/protocols/AcquireLicense");
            }
            synchronized (this.f7854d) {
                hashMap.putAll(this.f7854d);
            }
            return m20732c(this.f7851a, m20760b, c1819a.m20761a(), hashMap);
        }
        throw new C1834j0(new C4653r.C4655b().m11920i(Uri.EMPTY).m11928a(), Uri.EMPTY, AbstractC2766s.m17176j(), 0L, new IllegalStateException("No license URL"));
    }

    @Override // p063c.p120j.p121a.p122a.p128g2.AbstractC1832i0
    /* renamed from: b */
    public byte[] mo20728b(UUID uuid, AbstractC1818d0.C1822d c1822d) {
        String m20758b = c1822d.m20758b();
        String m18456D = C2500p0.m18456D(c1822d.m20759a());
        StringBuilder sb = new StringBuilder(String.valueOf(m20758b).length() + 15 + String.valueOf(m18456D).length());
        sb.append(m20758b);
        sb.append("&signedRequest=");
        sb.append(m18456D);
        return m20732c(this.f7851a, sb.toString(), null, Collections.emptyMap());
    }

    /* renamed from: e */
    public void m20730e(String str, String str2) {
        C2469f.m18567e(str);
        C2469f.m18567e(str2);
        synchronized (this.f7854d) {
            this.f7854d.put(str, str2);
        }
    }
}
