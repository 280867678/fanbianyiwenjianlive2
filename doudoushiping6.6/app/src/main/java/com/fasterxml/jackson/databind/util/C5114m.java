package com.fasterxml.jackson.databind.util;

/* renamed from: com.fasterxml.jackson.databind.util.m */
/* loaded from: classes3.dex */
public final class C5114m<T> {

    /* renamed from: a */
    private final T f15078a;

    /* renamed from: b */
    private C5114m<T> f15079b;

    public C5114m(T t, C5114m<T> mVar) {
        this.f15078a = t;
        this.f15079b = mVar;
    }

    /* renamed from: a */
    public void m52716a(C5114m<T> mVar) {
        if (this.f15079b == null) {
            this.f15079b = mVar;
            return;
        }
        throw new IllegalStateException();
    }

    /* renamed from: a */
    public C5114m<T> m52717a() {
        return this.f15079b;
    }

    /* renamed from: b */
    public T m52714b() {
        return this.f15078a;
    }

    /* renamed from: a */
    public static <ST> boolean m52715a(C5114m<ST> mVar, ST st) {
        while (mVar != null) {
            if (mVar.m52714b() == st) {
                return true;
            }
            mVar = mVar.m52717a();
        }
        return false;
    }
}
