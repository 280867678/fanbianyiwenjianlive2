package com.amazonaws;

import cn.jiguang.net.HttpUtils;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.util.AWSRequestMetrics;
import java.io.InputStream;
import java.net.URI;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class DefaultRequest<T> implements Request<T> {
    private String a;
    private URI e;
    private String f;
    private final AmazonWebServiceRequest g;
    private InputStream i;
    private int j;
    private AWSRequestMetrics k;
    private boolean b = false;
    private final Map<String, String> c = new LinkedHashMap();
    private final Map<String, String> d = new HashMap();
    private HttpMethodName h = HttpMethodName.POST;

    public DefaultRequest(AmazonWebServiceRequest amazonWebServiceRequest, String str) {
        this.f = str;
        this.g = amazonWebServiceRequest;
    }

    @Override // com.amazonaws.Request
    public void a(String str) {
        this.a = str;
    }

    @Override // com.amazonaws.Request
    public void b(String str, String str2) {
        this.d.put(str, str2);
    }

    @Override // com.amazonaws.Request
    public int c() {
        return this.j;
    }

    @Override // com.amazonaws.Request
    public AmazonWebServiceRequest d() {
        return this.g;
    }

    @Override // com.amazonaws.Request
    public HttpMethodName e() {
        return this.h;
    }

    @Override // com.amazonaws.Request
    public InputStream f() {
        return this.i;
    }

    @Override // com.amazonaws.Request
    public String g() {
        return this.a;
    }

    @Override // com.amazonaws.Request
    public Map<String, String> getHeaders() {
        return this.d;
    }

    @Override // com.amazonaws.Request
    public Map<String, String> getParameters() {
        return this.c;
    }

    @Override // com.amazonaws.Request
    public URI h() {
        return this.e;
    }

    @Override // com.amazonaws.Request
    public boolean i() {
        return this.b;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(e());
        sb.append(" ");
        sb.append(h());
        sb.append(" ");
        String g = g();
        if (g == null) {
            sb.append(HttpUtils.PATHS_SEPARATOR);
        } else {
            if (!g.startsWith(HttpUtils.PATHS_SEPARATOR)) {
                sb.append(HttpUtils.PATHS_SEPARATOR);
            }
            sb.append(g);
        }
        sb.append(" ");
        if (!getParameters().isEmpty()) {
            sb.append("Parameters: (");
            for (String str : getParameters().keySet()) {
                sb.append(str);
                sb.append(": ");
                sb.append(getParameters().get(str));
                sb.append(", ");
            }
            sb.append(") ");
        }
        if (!getHeaders().isEmpty()) {
            sb.append("Headers: (");
            for (String str2 : getHeaders().keySet()) {
                sb.append(str2);
                sb.append(": ");
                sb.append(getHeaders().get(str2));
                sb.append(", ");
            }
            sb.append(") ");
        }
        return sb.toString();
    }

    @Override // com.amazonaws.Request
    public void a(String str, String str2) {
        this.c.put(str, str2);
    }

    @Override // com.amazonaws.Request
    public String b() {
        return this.f;
    }

    @Override // com.amazonaws.Request
    public void a(HttpMethodName httpMethodName) {
        this.h = httpMethodName;
    }

    @Override // com.amazonaws.Request
    public void b(Map<String, String> map) {
        this.d.clear();
        this.d.putAll(map);
    }

    @Override // com.amazonaws.Request
    public void a(URI uri) {
        this.e = uri;
    }

    @Override // com.amazonaws.Request
    public void a(InputStream inputStream) {
        this.i = inputStream;
    }

    @Override // com.amazonaws.Request
    public void a(Map<String, String> map) {
        this.c.clear();
        this.c.putAll(map);
    }

    @Override // com.amazonaws.Request
    public void a(int i) {
        this.j = i;
    }

    @Override // com.amazonaws.Request
    @Deprecated
    public AWSRequestMetrics a() {
        return this.k;
    }

    @Override // com.amazonaws.Request
    @Deprecated
    public void a(AWSRequestMetrics aWSRequestMetrics) {
        if (this.k == null) {
            this.k = aWSRequestMetrics;
            return;
        }
        throw new IllegalStateException("AWSRequestMetrics has already been set on this request");
    }

    @Override // com.amazonaws.Request
    public void a(boolean z) {
        this.b = z;
    }
}
