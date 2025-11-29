package e.a.m;

import com.amazonaws.http.HttpMethodName;
import com.lzy.okgo.model.HttpHeaders;
import com.slzhibo.library.utils.ConstantUtils;
import com.tencent.qcloud.core.http.HttpConstants;
import e.a.d;
import e.a.f;
import e.a.w.g;
import e.a.w.m;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.net.URI;
import java.util.HashMap;
import java.util.Map;

/* compiled from: HttpRequestFactory.java */
/* loaded from: classes.dex */
public class e {
    public d a(f<?> fVar, d dVar, b bVar) {
        boolean z = true;
        String a2 = g.a(fVar.i().toString(), fVar.h(), true);
        String a3 = g.a(fVar);
        HttpMethodName f2 = fVar.f();
        boolean z2 = fVar.g() != null;
        if ((f2 == HttpMethodName.POST) && !z2) {
            z = false;
        }
        if (a3 != null && z) {
            a2 = a2 + "?" + a3;
        }
        HashMap hashMap = new HashMap();
        a(hashMap, fVar, bVar, dVar);
        InputStream g2 = fVar.g();
        if (f2 == HttpMethodName.PATCH) {
            f2 = HttpMethodName.POST;
            hashMap.put("X-HTTP-Method-Override", HttpMethodName.PATCH.toString());
        }
        if (f2 == HttpMethodName.POST && fVar.g() == null && a3 != null) {
            byte[] bytes = a3.getBytes(m.f7853a);
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bytes);
            hashMap.put("Content-Length", String.valueOf(bytes.length));
            g2 = byteArrayInputStream;
        }
        if (!dVar.j() || hashMap.get(HttpHeaders.HEAD_KEY_ACCEPT_ENCODING) != null) {
            hashMap.put(HttpHeaders.HEAD_KEY_ACCEPT_ENCODING, "identity");
        } else {
            hashMap.put(HttpHeaders.HEAD_KEY_ACCEPT_ENCODING, "gzip");
        }
        d dVar2 = new d(f2.toString(), URI.create(a2), hashMap, g2);
        dVar2.a(fVar.j());
        return dVar2;
    }

    public final void a(Map<String, String> map, f<?> fVar, b bVar, d dVar) {
        URI i2 = fVar.i();
        String host = i2.getHost();
        if (g.a(i2)) {
            host = host + ":" + i2.getPort();
        }
        map.put(HttpConstants.Header.HOST, host);
        for (Map.Entry<String, String> entry : fVar.getHeaders().entrySet()) {
            map.put(entry.getKey(), entry.getValue());
        }
        if (map.get("Content-Type") == null || map.get("Content-Type").isEmpty()) {
            map.put("Content-Type", "application/x-www-form-urlencoded; charset=" + m.a("UTF-8"));
        }
        if (!(bVar == null || bVar.b() == null)) {
            map.put("User-Agent", a(dVar, bVar.b()));
        }
    }

    public final String a(d dVar, String str) {
        if (dVar.h().contains(str)) {
            return dVar.h();
        }
        return dVar.h() + ConstantUtils.PLACEHOLDER_STR_ONE + str;
    }
}
