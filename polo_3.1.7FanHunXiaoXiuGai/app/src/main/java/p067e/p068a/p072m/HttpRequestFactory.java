package p067e.p068a.p072m;

import com.amazonaws.http.HttpMethodName;
import com.lzy.okgo.model.HttpHeaders;
import com.slzhibo.library.utils.ConstantUtils;
import com.tencent.qcloud.core.http.HttpConstants;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.net.URI;
import java.util.HashMap;
import java.util.Map;
import p067e.p068a.ClientConfiguration;
import p067e.p068a.Request;
import p067e.p068a.p097w.HttpUtils;
import p067e.p068a.p097w.StringUtils;

/* renamed from: e.a.m.e */
/* loaded from: classes.dex */
public class HttpRequestFactory {
    /* renamed from: a */
    public HttpRequest m10839a(Request<?> fVar, ClientConfiguration dVar, ExecutionContext bVar) {
        boolean z = true;
        String a = HttpUtils.m10483a(fVar.mo10968i().toString(), fVar.mo10969h(), true);
        String a2 = HttpUtils.m10485a(fVar);
        HttpMethodName f = fVar.mo10971f();
        boolean z2 = fVar.mo10970g() != null;
        if ((f == HttpMethodName.POST) && !z2) {
            z = false;
        }
        if (a2 != null && z) {
            a = a + "?" + a2;
        }
        HashMap hashMap = new HashMap();
        m10838a(hashMap, fVar, bVar, dVar);
        InputStream g = fVar.mo10970g();
        if (f == HttpMethodName.PATCH) {
            f = HttpMethodName.POST;
            hashMap.put("X-HTTP-Method-Override", HttpMethodName.PATCH.toString());
        }
        if (f == HttpMethodName.POST && fVar.mo10970g() == null && a2 != null) {
            byte[] bytes = a2.getBytes(StringUtils.f12095a);
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bytes);
            hashMap.put("Content-Length", String.valueOf(bytes.length));
            g = byteArrayInputStream;
        }
        if (!dVar.m10988j() || hashMap.get(HttpHeaders.HEAD_KEY_ACCEPT_ENCODING) != null) {
            hashMap.put(HttpHeaders.HEAD_KEY_ACCEPT_ENCODING, "identity");
        } else {
            hashMap.put(HttpHeaders.HEAD_KEY_ACCEPT_ENCODING, "gzip");
        }
        HttpRequest dVar2 = new HttpRequest(f.toString(), URI.create(a), hashMap, g);
        dVar2.m10846a(fVar.mo10967j());
        return dVar2;
    }

    /* renamed from: a */
    public final void m10838a(Map<String, String> map, Request<?> fVar, ExecutionContext bVar, ClientConfiguration dVar) {
        URI i = fVar.mo10968i();
        String host = i.getHost();
        if (HttpUtils.m10481a(i)) {
            host = host + ":" + i.getPort();
        }
        map.put(HttpConstants.Header.HOST, host);
        for (Map.Entry<String, String> entry : fVar.getHeaders().entrySet()) {
            map.put(entry.getKey(), entry.getValue());
        }
        if (map.get("Content-Type") == null || map.get("Content-Type").isEmpty()) {
            map.put("Content-Type", "application/x-www-form-urlencoded; charset=" + StringUtils.m10466a("UTF-8"));
        }
        if (!(bVar == null || bVar.m10850b() == null)) {
            map.put("User-Agent", m10840a(dVar, bVar.m10850b()));
        }
    }

    /* renamed from: a */
    public final String m10840a(ClientConfiguration dVar, String str) {
        if (dVar.m10990h().contains(str)) {
            return dVar.m10990h();
        }
        return dVar.m10990h() + ConstantUtils.PLACEHOLDER_STR_ONE + str;
    }
}
