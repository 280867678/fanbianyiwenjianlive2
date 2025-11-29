package com.lzy.okgo.cookie;

import com.lzy.okgo.cookie.p283a.CookieStore;
import java.util.List;
import okhttp3.Cookie;
import okhttp3.CookieJar;
import okhttp3.HttpUrl;

/* renamed from: com.lzy.okgo.cookie.a */
/* loaded from: classes2.dex */
public class CookieJarImpl implements CookieJar {

    /* renamed from: b */
    private CookieStore f28314b;

    public CookieJarImpl(CookieStore aVar) {
        if (aVar != null) {
            this.f28314b = aVar;
            return;
        }
        throw new IllegalArgumentException("cookieStore can not be null!");
    }

    @Override // okhttp3.CookieJar
    /* renamed from: a */
    public synchronized void mo1126a(HttpUrl vVar, List<Cookie> list) {
        this.f28314b.mo12724a(vVar, list);
    }

    @Override // okhttp3.CookieJar
    /* renamed from: a */
    public synchronized List<Cookie> mo1127a(HttpUrl vVar) {
        return this.f28314b.mo12725a(vVar);
    }

    /* renamed from: a */
    public CookieStore m12730a() {
        return this.f28314b;
    }
}
