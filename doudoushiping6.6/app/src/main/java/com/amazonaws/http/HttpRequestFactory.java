package com.amazonaws.http;

import com.amazonaws.ClientConfiguration;
import com.amazonaws.Request;
import com.amazonaws.util.HttpUtils;
import com.amazonaws.util.StringUtils;
import com.tomatolive.library.utils.ConstantUtils;
import com.xiaomi.mipush.sdk.C16737c;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.net.URI;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public class HttpRequestFactory {

    /* renamed from: a */
    private static final String f6291a = "UTF-8";

    /* renamed from: a */
    public HttpRequest m65965a(Request<?> request, ClientConfiguration clientConfiguration, ExecutionContext executionContext) {
        boolean z = true;
        String a = HttpUtils.m61942a(request.mo66318f().toString(), request.mo66322c(), true);
        String b = HttpUtils.m61937b(request);
        HttpMethodName e = request.mo66319e();
        boolean z2 = request.mo66316h() != null;
        if ((e == HttpMethodName.POST) && !z2) {
            z = false;
        }
        if (b != null && z) {
            a = a + "?" + b;
        }
        HashMap hashMap = new HashMap();
        m65964a(hashMap, request, executionContext, clientConfiguration);
        InputStream h = request.mo66316h();
        if (e == HttpMethodName.PATCH) {
            e = HttpMethodName.POST;
            hashMap.put("X-HTTP-Method-Override", HttpMethodName.PATCH.toString());
        }
        if (e == HttpMethodName.POST && request.mo66316h() == null && b != null) {
            byte[] bytes = b.getBytes(StringUtils.f9201a);
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bytes);
            hashMap.put("Content-Length", String.valueOf(bytes.length));
            h = byteArrayInputStream;
        }
        if (!clientConfiguration.m66337u() || hashMap.get("Accept-Encoding") != null) {
            hashMap.put("Accept-Encoding", "identity");
        } else {
            hashMap.put("Accept-Encoding", "gzip");
        }
        HttpRequest httpRequest = new HttpRequest(e.toString(), URI.create(a), hashMap, h);
        httpRequest.m65972a(request.mo66313k());
        return httpRequest;
    }

    /* renamed from: a */
    private void m65964a(Map<String, String> map, Request<?> request, ExecutionContext executionContext, ClientConfiguration clientConfiguration) {
        URI f = request.mo66318f();
        String host = f.getHost();
        if (HttpUtils.m61940a(f)) {
            host = host + C16737c.f52579I + f.getPort();
        }
        map.put("Host", host);
        for (Map.Entry<String, String> entry : request.mo66326b().entrySet()) {
            map.put(entry.getKey(), entry.getValue());
        }
        if (map.get("Content-Type") == null || map.get("Content-Type").isEmpty()) {
            map.put("Content-Type", "application/x-www-form-urlencoded; charset=" + StringUtils.m61888d("UTF-8"));
        }
        if (!(executionContext == null || executionContext.m65983a() == null)) {
            map.put("User-Agent", m65966a(clientConfiguration, executionContext.m65983a()));
        }
    }

    /* renamed from: a */
    private String m65966a(ClientConfiguration clientConfiguration, String str) {
        if (clientConfiguration.m66380c().contains(str)) {
            return clientConfiguration.m66380c();
        }
        return clientConfiguration.m66380c() + ConstantUtils.PLACEHOLDER_STR_ONE + str;
    }
}
