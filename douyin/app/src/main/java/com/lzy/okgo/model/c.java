package com.lzy.okgo.model;

/* compiled from: Result.java */
/* loaded from: classes2.dex */
public final class c<T> {

    /* renamed from: a  reason: collision with root package name */
    private final b<T> f8147a;

    /* renamed from: b  reason: collision with root package name */
    private final Throwable f8148b;

    private c(b<T> bVar, Throwable th) {
        this.f8147a = bVar;
        this.f8148b = th;
    }

    public static <T> c<T> a(Throwable th) {
        if (th != null) {
            return new c<>(null, th);
        }
        throw new NullPointerException("error == null");
    }

    public boolean b() {
        return this.f8148b != null;
    }

    public b<T> c() {
        return this.f8147a;
    }

    public String toString() {
        if (this.f8148b != null) {
            return "Result{isError=true, error=\"" + this.f8148b + "\"}";
        }
        return "Result{isError=false, response=" + this.f8147a + '}';
    }

    public static <T> c<T> a(b<T> bVar) {
        if (bVar != null) {
            return new c<>(bVar, null);
        }
        throw new NullPointerException("response == null");
    }

    public Throwable a() {
        return this.f8148b;
    }
}
