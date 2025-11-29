package com.tencent.liteav.p372c;

import com.tencent.liteav.p373d.C12584c;
import com.tencent.liteav.p373d.C12585d;
import com.tencent.liteav.p373d.C12589h;
import com.tencent.liteav.p373d.C12591j;

/* renamed from: com.tencent.liteav.c.j */
/* loaded from: classes5.dex */
public class C12574j {

    /* renamed from: b */
    private static C12574j f43374b;

    /* renamed from: a */
    public float f43375a;

    /* renamed from: c */
    private C12591j f43376c;

    /* renamed from: d */
    private C12589h f43377d;

    /* renamed from: e */
    private C12584c f43378e;

    /* renamed from: f */
    private C12585d f43379f;

    /* renamed from: g */
    private int f43380g;

    /* renamed from: a */
    public static C12574j m29429a() {
        if (f43374b == null) {
            f43374b = new C12574j();
        }
        return f43374b;
    }

    private C12574j() {
        m29419g();
    }

    /* renamed from: g */
    private void m29419g() {
        m29420f();
    }

    /* renamed from: a */
    public void m29425a(C12591j jVar) {
        this.f43376c = jVar;
    }

    /* renamed from: b */
    public C12591j m29424b() {
        return this.f43376c;
    }

    /* renamed from: a */
    public void m29427a(C12584c cVar) {
        this.f43378e = cVar;
    }

    /* renamed from: c */
    public C12584c m29423c() {
        return this.f43378e;
    }

    /* renamed from: d */
    public C12585d m29422d() {
        return this.f43379f;
    }

    /* renamed from: a */
    public void m29426a(C12585d dVar) {
        this.f43379f = dVar;
    }

    /* renamed from: e */
    public int m29421e() {
        return this.f43380g;
    }

    /* renamed from: a */
    public void m29428a(int i) {
        this.f43380g = i;
    }

    /* renamed from: f */
    public void m29420f() {
        this.f43375a = 1.0f;
        C12591j jVar = this.f43376c;
        if (jVar != null) {
            jVar.mo29299b();
        }
        this.f43376c = null;
        C12589h hVar = this.f43377d;
        if (hVar != null) {
            hVar.m29301a();
        }
        C12585d dVar = this.f43379f;
        if (dVar != null) {
            dVar.m29356a();
        }
        this.f43377d = null;
        this.f43378e = null;
        this.f43380g = 0;
    }
}
