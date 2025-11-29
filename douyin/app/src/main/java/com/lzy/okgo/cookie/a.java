package com.lzy.okgo.cookie;

import java.util.List;
import okhttp3.m;
import okhttp3.n;
import okhttp3.v;

/* compiled from: CookieJarImpl.java */
/* loaded from: classes2.dex */
public class a implements n {

    /* renamed from: b  reason: collision with root package name */
    private com.lzy.okgo.cookie.b.a f8127b;

    public a(com.lzy.okgo.cookie.b.a aVar) {
        if (aVar != null) {
            this.f8127b = aVar;
            return;
        }
        throw new IllegalArgumentException("cookieStore can not be null!");
    }

    @Override // okhttp3.n
    public synchronized void a(v vVar, List<m> list) {
        this.f8127b.a(vVar, list);
    }

    @Override // okhttp3.n
    public synchronized List<m> a(v vVar) {
        return this.f8127b.a(vVar);
    }

    public com.lzy.okgo.cookie.b.a a() {
        return this.f8127b;
    }
}
