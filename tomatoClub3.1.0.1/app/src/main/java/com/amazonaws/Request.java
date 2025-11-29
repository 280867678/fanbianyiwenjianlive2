package com.amazonaws;

import com.amazonaws.http.HttpMethodName;
import com.amazonaws.util.AWSRequestMetrics;
import java.io.InputStream;
import java.net.URI;
import java.util.Map;

/* loaded from: classes.dex */
public interface Request<T> {
    AWSRequestMetrics a();

    void a(int i);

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

    AmazonWebServiceRequest d();

    HttpMethodName e();

    InputStream f();

    String g();

    Map<String, String> getHeaders();

    Map<String, String> getParameters();

    URI h();

    boolean i();
}
