package com.lzy.okgo.cookie.p283a;

import java.util.List;
import okhttp3.Cookie;
import okhttp3.HttpUrl;

/* renamed from: com.lzy.okgo.cookie.a.a */
/* loaded from: classes2.dex */
public interface CookieStore {
    /* renamed from: a */
    List<Cookie> mo12727a();

    /* renamed from: a */
    List<Cookie> mo12725a(HttpUrl vVar);

    /* renamed from: a */
    void mo12724a(HttpUrl vVar, List<Cookie> list);

    /* renamed from: a */
    void mo12723a(HttpUrl vVar, Cookie mVar);

    /* renamed from: b */
    List<Cookie> mo12719b(HttpUrl vVar);

    /* renamed from: b */
    boolean mo12721b();

    /* renamed from: b */
    boolean mo12718b(HttpUrl vVar, Cookie mVar);

    /* renamed from: c */
    boolean mo12717c(HttpUrl vVar);
}
