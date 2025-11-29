package e.a;

import com.amazonaws.http.HttpMethodName;
import com.amazonaws.util.AWSRequestMetrics;
import java.io.InputStream;
import java.net.URI;
import java.util.Map;

/* compiled from: Request.java */
/* loaded from: classes.dex */
public interface f<T> {
    AWSRequestMetrics a();

    void a(int i2);

    void a(HttpMethodName httpMethodName);

    void a(AWSRequestMetrics aWSRequestMetrics);

    void a(InputStream inputStream);

    void a(String str);

    void a(String str, String str2);

    void a(URI uri);

    void a(Map<String, String> map);

    void a(boolean z);

    String b();

    void b(String str, String str2);

    void b(Map<String, String> map);

    int c();

    b d();

    Map<String, String> e();

    HttpMethodName f();

    InputStream g();

    Map<String, String> getHeaders();

    String h();

    URI i();

    boolean j();
}
