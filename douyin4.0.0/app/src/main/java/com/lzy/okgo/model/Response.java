package com.lzy.okgo.model;

import okhttp3.AbstractC7499e;
import okhttp3.C7483ad;
import okhttp3.C7580u;

/* renamed from: com.lzy.okgo.model.b */
/* loaded from: classes2.dex */
public final class Response<T> {

    /* renamed from: a */
    private T f28375a;

    /* renamed from: b */
    private Throwable f28376b;

    /* renamed from: c */
    private boolean f28377c;

    /* renamed from: d */
    private AbstractC7499e f28378d;

    /* renamed from: e */
    private C7483ad f28379e;

    /* renamed from: a */
    public static <T> Response<T> m12519a(boolean z, T t, AbstractC7499e eVar, C7483ad adVar) {
        Response<T> bVar = new Response<>();
        bVar.m12520a(z);
        bVar.m12524a((Response<T>) t);
        bVar.m12521a(eVar);
        bVar.m12522a(adVar);
        return bVar;
    }

    /* renamed from: a */
    public static <T> Response<T> m12518a(boolean z, AbstractC7499e eVar, C7483ad adVar, Throwable th) {
        Response<T> bVar = new Response<>();
        bVar.m12520a(z);
        bVar.m12521a(eVar);
        bVar.m12522a(adVar);
        bVar.m12523a(th);
        return bVar;
    }

    /* renamed from: a */
    public int m12525a() {
        C7483ad adVar = this.f28379e;
        if (adVar == null) {
            return -1;
        }
        return adVar.m1851c();
    }

    /* renamed from: b */
    public String m12517b() {
        C7483ad adVar = this.f28379e;
        if (adVar == null) {
            return null;
        }
        return adVar.m1849e();
    }

    /* renamed from: c */
    public C7580u m12516c() {
        C7483ad adVar = this.f28379e;
        if (adVar == null) {
            return null;
        }
        return adVar.m1847g();
    }

    /* renamed from: d */
    public boolean m12515d() {
        return this.f28376b == null;
    }

    /* renamed from: a */
    public void m12524a(T t) {
        this.f28375a = t;
    }

    /* renamed from: e */
    public T m12514e() {
        return this.f28375a;
    }

    /* renamed from: f */
    public Throwable m12513f() {
        return this.f28376b;
    }

    /* renamed from: a */
    public void m12523a(Throwable th) {
        this.f28376b = th;
    }

    /* renamed from: g */
    public AbstractC7499e m12512g() {
        return this.f28378d;
    }

    /* renamed from: a */
    public void m12521a(AbstractC7499e eVar) {
        this.f28378d = eVar;
    }

    /* renamed from: h */
    public C7483ad m12511h() {
        return this.f28379e;
    }

    /* renamed from: a */
    public void m12522a(C7483ad adVar) {
        this.f28379e = adVar;
    }

    /* renamed from: i */
    public boolean m12510i() {
        return this.f28377c;
    }

    /* renamed from: a */
    public void m12520a(boolean z) {
        this.f28377c = z;
    }
}
