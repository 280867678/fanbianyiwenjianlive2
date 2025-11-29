package com.amazonaws;

import com.amazonaws.http.HttpMethodName;
import com.amazonaws.util.AWSRequestMetrics;
import java.io.InputStream;
import java.net.URI;
import java.util.Map;

/* loaded from: classes2.dex */
public interface Request<T> {
    /* renamed from: a */
    AmazonWebServiceRequest mo66336a();

    /* renamed from: a */
    void mo66335a(int i);

    /* renamed from: a */
    void mo66334a(HttpMethodName httpMethodName);

    /* renamed from: a */
    void mo66333a(AWSRequestMetrics aWSRequestMetrics);

    /* renamed from: a */
    void mo66332a(InputStream inputStream);

    /* renamed from: a */
    void mo66331a(String str);

    /* renamed from: a */
    void mo66330a(String str, String str2);

    /* renamed from: a */
    void mo66329a(URI uri);

    /* renamed from: a */
    void mo66328a(Map<String, String> map);

    /* renamed from: a */
    void mo66327a(boolean z);

    /* renamed from: b */
    Request<T> mo66325b(int i);

    /* renamed from: b */
    Map<String, String> mo66326b();

    /* renamed from: b */
    void mo66324b(String str, String str2);

    /* renamed from: b */
    void mo66323b(Map<String, String> map);

    /* renamed from: c */
    Request<T> mo66321c(String str, String str2);

    /* renamed from: c */
    String mo66322c();

    /* renamed from: d */
    Map<String, String> mo66320d();

    /* renamed from: e */
    HttpMethodName mo66319e();

    /* renamed from: f */
    URI mo66318f();

    /* renamed from: g */
    String mo66317g();

    /* renamed from: h */
    InputStream mo66316h();

    /* renamed from: i */
    int mo66315i();

    /* renamed from: j */
    AWSRequestMetrics mo66314j();

    /* renamed from: k */
    boolean mo66313k();
}
