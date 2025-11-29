package com.amazonaws;

import com.amazonaws.http.HttpMethodName;
import com.amazonaws.util.AWSRequestMetrics;
import com.tomatolive.library.utils.ConstantUtils;
import java.io.InputStream;
import java.net.URI;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public class DefaultRequest<T> implements Request<T> {

    /* renamed from: a */
    private String f5911a;

    /* renamed from: b */
    private boolean f5912b;

    /* renamed from: c */
    private final Map<String, String> f5913c;

    /* renamed from: d */
    private final Map<String, String> f5914d;

    /* renamed from: e */
    private URI f5915e;

    /* renamed from: f */
    private String f5916f;

    /* renamed from: g */
    private final AmazonWebServiceRequest f5917g;

    /* renamed from: h */
    private HttpMethodName f5918h;

    /* renamed from: i */
    private InputStream f5919i;

    /* renamed from: j */
    private int f5920j;

    /* renamed from: k */
    private AWSRequestMetrics f5921k;

    public DefaultRequest(AmazonWebServiceRequest amazonWebServiceRequest, String str) {
        this.f5912b = false;
        this.f5913c = new LinkedHashMap();
        this.f5914d = new HashMap();
        this.f5918h = HttpMethodName.POST;
        this.f5916f = str;
        this.f5917g = amazonWebServiceRequest;
    }

    public DefaultRequest(String str) {
        this(null, str);
    }

    @Override // com.amazonaws.Request
    /* renamed from: a */
    public AmazonWebServiceRequest mo66336a() {
        return this.f5917g;
    }

    @Override // com.amazonaws.Request
    /* renamed from: a */
    public void mo66330a(String str, String str2) {
        this.f5914d.put(str, str2);
    }

    @Override // com.amazonaws.Request
    /* renamed from: b */
    public Map<String, String> mo66326b() {
        return this.f5914d;
    }

    @Override // com.amazonaws.Request
    /* renamed from: a */
    public void mo66331a(String str) {
        this.f5911a = str;
    }

    @Override // com.amazonaws.Request
    /* renamed from: c */
    public String mo66322c() {
        return this.f5911a;
    }

    @Override // com.amazonaws.Request
    /* renamed from: b */
    public void mo66324b(String str, String str2) {
        this.f5913c.put(str, str2);
    }

    @Override // com.amazonaws.Request
    /* renamed from: d */
    public Map<String, String> mo66320d() {
        return this.f5913c;
    }

    @Override // com.amazonaws.Request
    /* renamed from: c */
    public Request<T> mo66321c(String str, String str2) {
        mo66324b(str, str2);
        return this;
    }

    @Override // com.amazonaws.Request
    /* renamed from: e */
    public HttpMethodName mo66319e() {
        return this.f5918h;
    }

    @Override // com.amazonaws.Request
    /* renamed from: a */
    public void mo66334a(HttpMethodName httpMethodName) {
        this.f5918h = httpMethodName;
    }

    @Override // com.amazonaws.Request
    /* renamed from: a */
    public void mo66329a(URI uri) {
        this.f5915e = uri;
    }

    @Override // com.amazonaws.Request
    /* renamed from: f */
    public URI mo66318f() {
        return this.f5915e;
    }

    @Override // com.amazonaws.Request
    /* renamed from: g */
    public String mo66317g() {
        return this.f5916f;
    }

    @Override // com.amazonaws.Request
    /* renamed from: h */
    public InputStream mo66316h() {
        return this.f5919i;
    }

    @Override // com.amazonaws.Request
    /* renamed from: a */
    public void mo66332a(InputStream inputStream) {
        this.f5919i = inputStream;
    }

    @Override // com.amazonaws.Request
    /* renamed from: a */
    public void mo66328a(Map<String, String> map) {
        this.f5914d.clear();
        this.f5914d.putAll(map);
    }

    @Override // com.amazonaws.Request
    /* renamed from: b */
    public void mo66323b(Map<String, String> map) {
        this.f5913c.clear();
        this.f5913c.putAll(map);
    }

    @Override // com.amazonaws.Request
    /* renamed from: i */
    public int mo66315i() {
        return this.f5920j;
    }

    @Override // com.amazonaws.Request
    /* renamed from: a */
    public void mo66335a(int i) {
        this.f5920j = i;
    }

    @Override // com.amazonaws.Request
    /* renamed from: b */
    public Request<T> mo66325b(int i) {
        mo66335a(i);
        return this;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(mo66319e());
        sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        sb.append(mo66318f());
        sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        String c = mo66322c();
        if (c == null) {
            sb.append("/");
        } else {
            if (!c.startsWith("/")) {
                sb.append("/");
            }
            sb.append(c);
        }
        sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        if (!mo66320d().isEmpty()) {
            sb.append("Parameters: (");
            for (String str : mo66320d().keySet()) {
                sb.append(str);
                sb.append(": ");
                sb.append(mo66320d().get(str));
                sb.append(", ");
            }
            sb.append(") ");
        }
        if (!mo66326b().isEmpty()) {
            sb.append("Headers: (");
            for (String str2 : mo66326b().keySet()) {
                sb.append(str2);
                sb.append(": ");
                sb.append(mo66326b().get(str2));
                sb.append(", ");
            }
            sb.append(") ");
        }
        return sb.toString();
    }

    @Override // com.amazonaws.Request
    @Deprecated
    /* renamed from: j */
    public AWSRequestMetrics mo66314j() {
        return this.f5921k;
    }

    @Override // com.amazonaws.Request
    @Deprecated
    /* renamed from: a */
    public void mo66333a(AWSRequestMetrics aWSRequestMetrics) {
        if (this.f5921k == null) {
            this.f5921k = aWSRequestMetrics;
            return;
        }
        throw new IllegalStateException("AWSRequestMetrics has already been set on this request");
    }

    @Override // com.amazonaws.Request
    /* renamed from: k */
    public boolean mo66313k() {
        return this.f5912b;
    }

    @Override // com.amazonaws.Request
    /* renamed from: a */
    public void mo66327a(boolean z) {
        this.f5912b = z;
    }
}
