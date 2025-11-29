package com.lzy.okgo.cookie.p259a;

import java.util.List;
import okhttp3.Cookie;
import okhttp3.HttpUrl;

/* renamed from: com.lzy.okgo.cookie.a.a */
/* loaded from: classes2.dex */
public interface CookieStore {
    /* renamed from: a */
    List<Cookie> mo10314a();

    /* renamed from: a */
    List<Cookie> mo10312a(HttpUrl vVar);

    /* renamed from: a */
    void mo10311a(HttpUrl vVar, List<Cookie> list);

    /* renamed from: a */
    void mo10310a(HttpUrl vVar, Cookie mVar);

    /* renamed from: b */
    List<Cookie> mo10306b(HttpUrl vVar);

    /* renamed from: b */
    boolean mo10308b();

    /* renamed from: b */
    boolean mo10305b(HttpUrl vVar, Cookie mVar);

    /* renamed from: c */
    boolean mo10304c(HttpUrl vVar);
}
