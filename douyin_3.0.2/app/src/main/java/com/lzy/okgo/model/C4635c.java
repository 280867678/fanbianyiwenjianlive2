package com.lzy.okgo.model;

/* compiled from: Result.java */
/* renamed from: com.lzy.okgo.model.c */
/* loaded from: classes2.dex */
public final class C4635c<T> {

    /* renamed from: a */
    private final Response<T> f26196a;

    /* renamed from: b */
    private final Throwable f26197b;

    /* renamed from: a */
    public static <T> C4635c<T> m10095a(Throwable th) {
        if (th != null) {
            return new C4635c<>(null, th);
        }
        throw new NullPointerException("error == null");
    }

    /* renamed from: a */
    public static <T> C4635c<T> m10096a(Response<T> bVar) {
        if (bVar != null) {
            return new C4635c<>(bVar, null);
        }
        throw new NullPointerException("response == null");
    }

    private C4635c(Response<T> bVar, Throwable th) {
        this.f26196a = bVar;
        this.f26197b = th;
    }

    /* renamed from: a */
    public Response<T> m10097a() {
        return this.f26196a;
    }

    /* renamed from: b */
    public Throwable m10094b() {
        return this.f26197b;
    }

    /* renamed from: c */
    public boolean m10093c() {
        return this.f26197b != null;
    }

    public String toString() {
        if (this.f26197b != null) {
            return "Result{isError=true, error=\"" + this.f26197b + "\"}";
        }
        return "Result{isError=false, response=" + this.f26196a + '}';
    }
}
