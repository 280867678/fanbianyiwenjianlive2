package com.lzy.okgo.model;

/* compiled from: Result.java */
/* renamed from: com.lzy.okgo.model.c */
/* loaded from: classes2.dex */
public final class C5024c<T> {

    /* renamed from: a */
    private final Response<T> f28380a;

    /* renamed from: b */
    private final Throwable f28381b;

    /* renamed from: a */
    public static <T> C5024c<T> m12507a(Throwable th) {
        if (th != null) {
            return new C5024c<>(null, th);
        }
        throw new NullPointerException("error == null");
    }

    /* renamed from: a */
    public static <T> C5024c<T> m12508a(Response<T> bVar) {
        if (bVar != null) {
            return new C5024c<>(bVar, null);
        }
        throw new NullPointerException("response == null");
    }

    private C5024c(Response<T> bVar, Throwable th) {
        this.f28380a = bVar;
        this.f28381b = th;
    }

    /* renamed from: a */
    public Response<T> m12509a() {
        return this.f28380a;
    }

    /* renamed from: b */
    public Throwable m12506b() {
        return this.f28381b;
    }

    /* renamed from: c */
    public boolean m12505c() {
        return this.f28381b != null;
    }

    public String toString() {
        if (this.f28381b != null) {
            return "Result{isError=true, error=\"" + this.f28381b + "\"}";
        }
        return "Result{isError=false, response=" + this.f28380a + '}';
    }
}
