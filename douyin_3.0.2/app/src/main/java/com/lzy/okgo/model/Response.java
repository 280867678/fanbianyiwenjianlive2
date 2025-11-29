package com.lzy.okgo.model;

import okhttp3.AbstractC6431e;
import okhttp3.C6415ad;
import okhttp3.C6512u;

/* renamed from: com.lzy.okgo.model.b */
/* loaded from: classes2.dex */
public final class Response<T> {

    /* renamed from: a */
    private T f26191a;

    /* renamed from: b */
    private Throwable f26192b;

    /* renamed from: c */
    private boolean f26193c;

    /* renamed from: d */
    private AbstractC6431e f26194d;

    /* renamed from: e */
    private C6415ad f26195e;

    /* renamed from: a */
    public static <T> Response<T> m10107a(boolean z, T t, AbstractC6431e eVar, C6415ad adVar) {
        Response<T> bVar = new Response<>();
        bVar.m10108a(z);
        bVar.m10112a((Response<T>) t);
        bVar.m10109a(eVar);
        bVar.m10110a(adVar);
        return bVar;
    }

    /* renamed from: a */
    public static <T> Response<T> m10106a(boolean z, AbstractC6431e eVar, C6415ad adVar, Throwable th) {
        Response<T> bVar = new Response<>();
        bVar.m10108a(z);
        bVar.m10109a(eVar);
        bVar.m10110a(adVar);
        bVar.m10111a(th);
        return bVar;
    }

    /* renamed from: a */
    public int m10113a() {
        C6415ad adVar = this.f26195e;
        if (adVar == null) {
            return -1;
        }
        return adVar.m1851c();
    }

    /* renamed from: b */
    public String m10105b() {
        C6415ad adVar = this.f26195e;
        if (adVar == null) {
            return null;
        }
        return adVar.m1849e();
    }

    /* renamed from: c */
    public C6512u m10104c() {
        C6415ad adVar = this.f26195e;
        if (adVar == null) {
            return null;
        }
        return adVar.m1847g();
    }

    /* renamed from: d */
    public boolean m10103d() {
        return this.f26192b == null;
    }

    /* renamed from: a */
    public void m10112a(T t) {
        this.f26191a = t;
    }

    /* renamed from: e */
    public T m10102e() {
        return this.f26191a;
    }

    /* renamed from: f */
    public Throwable m10101f() {
        return this.f26192b;
    }

    /* renamed from: a */
    public void m10111a(Throwable th) {
        this.f26192b = th;
    }

    /* renamed from: g */
    public AbstractC6431e m10100g() {
        return this.f26194d;
    }

    /* renamed from: a */
    public void m10109a(AbstractC6431e eVar) {
        this.f26194d = eVar;
    }

    /* renamed from: h */
    public C6415ad m10099h() {
        return this.f26195e;
    }

    /* renamed from: a */
    public void m10110a(C6415ad adVar) {
        this.f26195e = adVar;
    }

    /* renamed from: i */
    public boolean m10098i() {
        return this.f26193c;
    }

    /* renamed from: a */
    public void m10108a(boolean z) {
        this.f26193c = z;
    }
}
