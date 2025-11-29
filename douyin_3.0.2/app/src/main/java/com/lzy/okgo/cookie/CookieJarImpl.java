package com.lzy.okgo.cookie;

import com.lzy.okgo.cookie.p259a.CookieStore;
import java.util.List;
import okhttp3.Cookie;
import okhttp3.CookieJar;
import okhttp3.HttpUrl;

/* renamed from: com.lzy.okgo.cookie.a */
/* loaded from: classes2.dex */
public class CookieJarImpl implements CookieJar {

    /* renamed from: b */
    private CookieStore f26130b;

    public CookieJarImpl(CookieStore aVar) {
        if (aVar != null) {
            this.f26130b = aVar;
            return;
        }
        throw new IllegalArgumentException("cookieStore can not be null!");
    }

    @Override // okhttp3.CookieJar
    /* renamed from: a */
    public synchronized void mo1126a(HttpUrl vVar, List<Cookie> list) {
        this.f26130b.mo10311a(vVar, list);
    }

    @Override // okhttp3.CookieJar
    /* renamed from: a */
    public synchronized List<Cookie> mo1127a(HttpUrl vVar) {
        return this.f26130b.mo10312a(vVar);
    }

    /* renamed from: a */
    public CookieStore m10317a() {
        return this.f26130b;
    }
}
