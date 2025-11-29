package p063c.p118i.p119a.p120a.p126g2;

import android.net.Uri;
import android.text.TextUtils;
import com.google.android.exoplayer2.upstream.AbstractC4476c0;
import com.google.android.exoplayer2.upstream.C4513j0;
import com.google.android.exoplayer2.upstream.C4557q;
import com.google.android.exoplayer2.upstream.C4558r;
import com.just.agentweb.AgentWebPermissions;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import p063c.p118i.p119a.p120a.C1838i0;
import p063c.p118i.p119a.p120a.p126g2.AbstractC1776d0;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;
import p063c.p118i.p182b.p184b.AbstractC2724s;

/* renamed from: c.i.a.a.g2.g0 */
/* loaded from: classes.dex */
public final class C1786g0 implements AbstractC1790i0 {

    /* renamed from: a */
    private final AbstractC4476c0.AbstractC4479c f7817a;

    /* renamed from: b */
    private final String f7818b;

    /* renamed from: c */
    private final boolean f7819c;

    /* renamed from: d */
    private final Map<String, String> f7820d;

    public C1786g0(String str, boolean z, AbstractC4476c0.AbstractC4479c abstractC4479c) {
        C2427f.m11762a(!z || !TextUtils.isEmpty(str));
        this.f7817a = abstractC4479c;
        this.f7818b = str;
        this.f7819c = z;
        this.f7820d = new HashMap();
    }

    /* renamed from: c */
    private static byte[] m8634c(AbstractC4476c0.AbstractC4479c abstractC4479c, String str, byte[] bArr, Map<String, String> map) {
        C4513j0 c4513j0 = new C4513j0(abstractC4479c.mo33091createDataSource());
        C4558r mo15866a = new C4558r.C4560b().mo15875j(str).mo15870e(map).mo15869d(2).mo15868c(bArr).mo15867b(1).mo15866a();
        int i = 0;
        C4558r c4558r = mo15866a;
        while (true) {
            try {
                C4557q c4557q = new C4557q(c4513j0, c4558r);
                try {
                    byte[] m11931S0 = C2458p0.m11931S0(c4557q);
                    C2458p0.m11972n(c4557q);
                    return m11931S0;
                } catch (AbstractC4476c0.C4482f e) {
                    String m8635d = m8635d(e, i);
                    if (m8635d == null) {
                        throw e;
                    }
                    i++;
                    c4558r = c4558r.mo15860a().mo15875j(m8635d).mo15866a();
                    C2458p0.m11972n(c4557q);
                }
            } catch (Exception e2) {
                throw new C1792j0(mo15866a, (Uri) C2427f.m11766e(c4513j0.mo15758q()), c4513j0.mo8485j(), c4513j0.mo15757p(), e2);
            }
        }
    }

    /* renamed from: d */
    private static String m8635d(AbstractC4476c0.C4482f c4482f, int i) {
        Map<String, List<String>> map;
        List<String> list;
        int i2 = c4482f.f17334c;
        if (((i2 == 307 || i2 == 308) && i < 5) && (map = c4482f.f17336e) != null && (list = map.get(AgentWebPermissions.ACTION_LOCATION)) != null && !list.isEmpty()) {
            return list.get(0);
        }
        return null;
    }

    @Override // p063c.p118i.p119a.p120a.p126g2.AbstractC1790i0
    /* renamed from: a */
    public byte[] mo7487a(UUID uuid, AbstractC1776d0.C1777a c1777a) {
        String mo7476b = c1777a.mo7476b();
        if (this.f7819c || TextUtils.isEmpty(mo7476b)) {
            mo7476b = this.f7818b;
        }
        if (!TextUtils.isEmpty(mo7476b)) {
            HashMap hashMap = new HashMap();
            UUID uuid2 = C1838i0.f7947e;
            hashMap.put("Content-Type", uuid2.equals(uuid) ? "text/xml" : C1838i0.f7945c.equals(uuid) ? "application/json" : "application/octet-stream");
            if (uuid2.equals(uuid)) {
                hashMap.put("SOAPAction", "http://schemas.microsoft.com/DRM/2007/03/protocols/AcquireLicense");
            }
            synchronized (this.f7820d) {
                hashMap.putAll(this.f7820d);
            }
            return m8634c(this.f7817a, mo7476b, c1777a.mo7475a(), hashMap);
        }
        throw new C1792j0(new C4558r.C4560b().mo15874i(Uri.EMPTY).mo15866a(), Uri.EMPTY, AbstractC2724s.m13365j(), 0L, new IllegalStateException("No license URL"));
    }

    @Override // p063c.p118i.p119a.p120a.p126g2.AbstractC1790i0
    /* renamed from: b */
    public byte[] mo7488b(UUID uuid, AbstractC1776d0.C1780d c1780d) {
        String mo7480b = c1780d.mo7480b();
        String m11900D = C2458p0.m11900D(c1780d.mo7479a());
        StringBuilder sb = new StringBuilder(String.valueOf(mo7480b).length() + 15 + String.valueOf(m11900D).length());
        sb.append(mo7480b);
        sb.append("&signedRequest=");
        sb.append(m11900D);
        return m8634c(this.f7817a, sb.toString(), null, Collections.emptyMap());
    }

    /* renamed from: e */
    public void mo7489e(String str, String str2) {
        C2427f.m11766e(str);
        C2427f.m11766e(str2);
        synchronized (this.f7820d) {
            this.f7820d.put(str, str2);
        }
    }
}
