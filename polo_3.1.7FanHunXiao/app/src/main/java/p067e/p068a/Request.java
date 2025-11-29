package p067e.p068a;

import com.amazonaws.http.HttpMethodName;
import com.amazonaws.util.AWSRequestMetrics;
import java.io.InputStream;
import java.net.URI;
import java.util.Map;

/* renamed from: e.a.f */
/* loaded from: classes.dex */
public interface Request<T> {
    /* renamed from: a */
    AWSRequestMetrics mo10987a();

    /* renamed from: a */
    void mo10986a(int i);

    /* renamed from: a */
    void mo10985a(HttpMethodName httpMethodName);

    /* renamed from: a */
    void mo10984a(AWSRequestMetrics aWSRequestMetrics);

    /* renamed from: a */
    void mo10983a(InputStream inputStream);

    /* renamed from: a */
    void mo10982a(String str);

    /* renamed from: a */
    void mo10981a(String str, String str2);

    /* renamed from: a */
    void mo10980a(URI uri);

    /* renamed from: a */
    void mo10979a(Map<String, String> map);

    /* renamed from: a */
    void mo10978a(boolean z);

    /* renamed from: b */
    String mo10977b();

    /* renamed from: b */
    void mo10976b(String str, String str2);

    /* renamed from: b */
    void mo10975b(Map<String, String> map);

    /* renamed from: c */
    int mo10974c();

    /* renamed from: d */
    AmazonWebServiceRequest mo10973d();

    /* renamed from: e */
    Map<String, String> mo10972e();

    /* renamed from: f */
    HttpMethodName mo10971f();

    /* renamed from: g */
    InputStream mo10970g();

    Map<String, String> getHeaders();

    /* renamed from: h */
    String mo10969h();

    /* renamed from: i */
    URI mo10968i();

    /* renamed from: j */
    boolean mo10967j();
}
