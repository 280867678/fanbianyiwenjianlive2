package e.a;

import com.amazonaws.http.HttpMethodName;
import com.amazonaws.util.AWSRequestMetrics;
import com.slzhibo.library.utils.ConstantUtils;
import java.io.InputStream;
import java.net.URI;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: DefaultRequest.java */
/* loaded from: classes.dex */
public class e<T> implements f<T> {

    /* renamed from: a  reason: collision with root package name */
    public String f7533a;

    /* renamed from: e  reason: collision with root package name */
    public URI f7537e;

    /* renamed from: f  reason: collision with root package name */
    public String f7538f;

    /* renamed from: g  reason: collision with root package name */
    public final b f7539g;

    /* renamed from: i  reason: collision with root package name */
    public InputStream f7541i;
    public int j;
    public AWSRequestMetrics k;

    /* renamed from: b  reason: collision with root package name */
    public boolean f7534b = false;

    /* renamed from: c  reason: collision with root package name */
    public final Map<String, String> f7535c = new LinkedHashMap();

    /* renamed from: d  reason: collision with root package name */
    public final Map<String, String> f7536d = new HashMap();

    /* renamed from: h  reason: collision with root package name */
    public HttpMethodName f7540h = HttpMethodName.POST;

    public e(b bVar, String str) {
        this.f7538f = str;
        this.f7539g = bVar;
    }

    @Override // e.a.f
    public void a(String str) {
        this.f7533a = str;
    }

    @Override // e.a.f
    public void b(String str, String str2) {
        this.f7536d.put(str, str2);
    }

    @Override // e.a.f
    public int c() {
        return this.j;
    }

    @Override // e.a.f
    public b d() {
        return this.f7539g;
    }

    @Override // e.a.f
    public Map<String, String> e() {
        return this.f7535c;
    }

    @Override // e.a.f
    public HttpMethodName f() {
        return this.f7540h;
    }

    @Override // e.a.f
    public InputStream g() {
        return this.f7541i;
    }

    @Override // e.a.f
    public Map<String, String> getHeaders() {
        return this.f7536d;
    }

    @Override // e.a.f
    public String h() {
        return this.f7533a;
    }

    @Override // e.a.f
    public URI i() {
        return this.f7537e;
    }

    @Override // e.a.f
    public boolean j() {
        return this.f7534b;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(f());
        sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        sb.append(i());
        sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        String h2 = h();
        if (h2 == null) {
            sb.append("/");
        } else {
            if (!h2.startsWith("/")) {
                sb.append("/");
            }
            sb.append(h2);
        }
        sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        if (!e().isEmpty()) {
            sb.append("Parameters: (");
            for (String str : e().keySet()) {
                sb.append(str);
                sb.append(": ");
                sb.append(e().get(str));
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

    @Override // e.a.f
    public void a(String str, String str2) {
        this.f7535c.put(str, str2);
    }

    @Override // e.a.f
    public String b() {
        return this.f7538f;
    }

    @Override // e.a.f
    public void a(HttpMethodName httpMethodName) {
        this.f7540h = httpMethodName;
    }

    @Override // e.a.f
    public void b(Map<String, String> map) {
        this.f7536d.clear();
        this.f7536d.putAll(map);
    }

    @Override // e.a.f
    public void a(URI uri) {
        this.f7537e = uri;
    }

    @Override // e.a.f
    public void a(InputStream inputStream) {
        this.f7541i = inputStream;
    }

    @Override // e.a.f
    public void a(Map<String, String> map) {
        this.f7535c.clear();
        this.f7535c.putAll(map);
    }

    @Override // e.a.f
    public void a(int i2) {
        this.j = i2;
    }

    @Override // e.a.f
    @Deprecated
    public AWSRequestMetrics a() {
        return this.k;
    }

    @Override // e.a.f
    @Deprecated
    public void a(AWSRequestMetrics aWSRequestMetrics) {
        if (this.k == null) {
            this.k = aWSRequestMetrics;
            return;
        }
        throw new IllegalStateException("AWSRequestMetrics has already been set on this request");
    }

    @Override // e.a.f
    public void a(boolean z) {
        this.f7534b = z;
    }
}
