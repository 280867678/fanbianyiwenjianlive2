package com.lzy.okgo.model;

import okhttp3.d0;
import okhttp3.e;
import okhttp3.u;

/* compiled from: Response.java */
/* loaded from: classes2.dex */
public final class b<T> {

    /* renamed from: a  reason: collision with root package name */
    private T f8143a;

    /* renamed from: b  reason: collision with root package name */
    private Throwable f8144b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f8145c;

    /* renamed from: d  reason: collision with root package name */
    private e f8146d;
    private d0 e;

    public static <T> b<T> a(boolean z, T t, e eVar, d0 d0Var) {
        b<T> bVar = new b<>();
        bVar.a(z);
        bVar.a((b<T>) t);
        bVar.a(eVar);
        bVar.a(d0Var);
        return bVar;
    }

    public int b() {
        d0 d0Var = this.e;
        if (d0Var == null) {
            return -1;
        }
        return d0Var.U();
    }

    public Throwable c() {
        return this.f8144b;
    }

    public e d() {
        return this.f8146d;
    }

    public d0 e() {
        return this.e;
    }

    public u f() {
        d0 d0Var = this.e;
        if (d0Var == null) {
            return null;
        }
        return d0Var.W();
    }

    public boolean g() {
        return this.f8145c;
    }

    public boolean h() {
        return this.f8144b == null;
    }

    public String i() {
        d0 d0Var = this.e;
        if (d0Var == null) {
            return null;
        }
        return d0Var.Z();
    }

    public static <T> b<T> a(boolean z, e eVar, d0 d0Var, Throwable th) {
        b<T> bVar = new b<>();
        bVar.a(z);
        bVar.a(eVar);
        bVar.a(d0Var);
        bVar.a(th);
        return bVar;
    }

    public void a(T t) {
        this.f8143a = t;
    }

    public T a() {
        return this.f8143a;
    }

    public void a(Throwable th) {
        this.f8144b = th;
    }

    public void a(e eVar) {
        this.f8146d = eVar;
    }

    public void a(d0 d0Var) {
        this.e = d0Var;
    }

    public void a(boolean z) {
        this.f8145c = z;
    }
}
