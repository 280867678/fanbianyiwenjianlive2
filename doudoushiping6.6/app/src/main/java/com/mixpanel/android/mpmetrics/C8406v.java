package com.mixpanel.android.mpmetrics;

/* renamed from: com.mixpanel.android.mpmetrics.v */
/* loaded from: classes4.dex */
class C8406v<T> {

    /* renamed from: a */
    private T f27153a = null;

    /* renamed from: a */
    public synchronized void m42491a(T t) {
        this.f27153a = t;
    }

    /* renamed from: a */
    public synchronized T m42492a() {
        T t;
        t = this.f27153a;
        this.f27153a = null;
        return t;
    }

    /* renamed from: b */
    public synchronized T m42490b() {
        return this.f27153a;
    }
}
