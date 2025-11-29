package p067e.p068a;

import com.amazonaws.http.HttpMethodName;
import com.amazonaws.util.AWSRequestMetrics;
import com.slzhibo.library.utils.ConstantUtils;
import java.io.InputStream;
import java.net.URI;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: e.a.e */
/* loaded from: classes.dex */
public class DefaultRequest<T> implements Request<T> {

    /* renamed from: a */
    public String f11745a;

    /* renamed from: e */
    public URI f11749e;

    /* renamed from: f */
    public String f11750f;

    /* renamed from: g */
    public final AmazonWebServiceRequest f11751g;

    /* renamed from: i */
    public InputStream f11753i;

    /* renamed from: j */
    public int f11754j;

    /* renamed from: k */
    public AWSRequestMetrics f11755k;

    /* renamed from: b */
    public boolean f11746b = false;

    /* renamed from: c */
    public final Map<String, String> f11747c = new LinkedHashMap();

    /* renamed from: d */
    public final Map<String, String> f11748d = new HashMap();

    /* renamed from: h */
    public HttpMethodName f11752h = HttpMethodName.POST;

    public DefaultRequest(AmazonWebServiceRequest bVar, String str) {
        this.f11750f = str;
        this.f11751g = bVar;
    }

    @Override // p067e.p068a.Request
    /* renamed from: a */
    public void mo10982a(String str) {
        this.f11745a = str;
    }

    @Override // p067e.p068a.Request
    /* renamed from: b */
    public void mo10976b(String str, String str2) {
        this.f11748d.put(str, str2);
    }

    @Override // p067e.p068a.Request
    /* renamed from: c */
    public int mo10974c() {
        return this.f11754j;
    }

    @Override // p067e.p068a.Request
    /* renamed from: d */
    public AmazonWebServiceRequest mo10973d() {
        return this.f11751g;
    }

    @Override // p067e.p068a.Request
    /* renamed from: e */
    public Map<String, String> mo10972e() {
        return this.f11747c;
    }

    @Override // p067e.p068a.Request
    /* renamed from: f */
    public HttpMethodName mo10971f() {
        return this.f11752h;
    }

    @Override // p067e.p068a.Request
    /* renamed from: g */
    public InputStream mo10970g() {
        return this.f11753i;
    }

    @Override // p067e.p068a.Request
    public Map<String, String> getHeaders() {
        return this.f11748d;
    }

    @Override // p067e.p068a.Request
    /* renamed from: h */
    public String mo10969h() {
        return this.f11745a;
    }

    @Override // p067e.p068a.Request
    /* renamed from: i */
    public URI mo10968i() {
        return this.f11749e;
    }

    @Override // p067e.p068a.Request
    /* renamed from: j */
    public boolean mo10967j() {
        return this.f11746b;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(mo10971f());
        sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        sb.append(mo10968i());
        sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        String h = mo10969h();
        if (h == null) {
            sb.append("/");
        } else {
            if (!h.startsWith("/")) {
                sb.append("/");
            }
            sb.append(h);
        }
        sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        if (!mo10972e().isEmpty()) {
            sb.append("Parameters: (");
            for (String str : mo10972e().keySet()) {
                sb.append(str);
                sb.append(": ");
                sb.append(mo10972e().get(str));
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

    @Override // p067e.p068a.Request
    /* renamed from: a */
    public void mo10981a(String str, String str2) {
        this.f11747c.put(str, str2);
    }

    @Override // p067e.p068a.Request
    /* renamed from: b */
    public String mo10977b() {
        return this.f11750f;
    }

    @Override // p067e.p068a.Request
    /* renamed from: a */
    public void mo10985a(HttpMethodName httpMethodName) {
        this.f11752h = httpMethodName;
    }

    @Override // p067e.p068a.Request
    /* renamed from: b */
    public void mo10975b(Map<String, String> map) {
        this.f11748d.clear();
        this.f11748d.putAll(map);
    }

    @Override // p067e.p068a.Request
    /* renamed from: a */
    public void mo10980a(URI uri) {
        this.f11749e = uri;
    }

    @Override // p067e.p068a.Request
    /* renamed from: a */
    public void mo10983a(InputStream inputStream) {
        this.f11753i = inputStream;
    }

    @Override // p067e.p068a.Request
    /* renamed from: a */
    public void mo10979a(Map<String, String> map) {
        this.f11747c.clear();
        this.f11747c.putAll(map);
    }

    @Override // p067e.p068a.Request
    /* renamed from: a */
    public void mo10986a(int i) {
        this.f11754j = i;
    }

    @Override // p067e.p068a.Request
    @Deprecated
    /* renamed from: a */
    public AWSRequestMetrics mo10987a() {
        return this.f11755k;
    }

    @Override // p067e.p068a.Request
    @Deprecated
    /* renamed from: a */
    public void mo10984a(AWSRequestMetrics aWSRequestMetrics) {
        if (this.f11755k == null) {
            this.f11755k = aWSRequestMetrics;
            return;
        }
        throw new IllegalStateException("AWSRequestMetrics has already been set on this request");
    }

    @Override // p067e.p068a.Request
    /* renamed from: a */
    public void mo10978a(boolean z) {
        this.f11746b = z;
    }
}
