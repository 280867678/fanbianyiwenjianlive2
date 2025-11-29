package com.fasterxml.jackson.core.p164c;

import com.fasterxml.jackson.core.C4781d;

/* renamed from: com.fasterxml.jackson.core.c.c */
/* loaded from: classes4.dex */
public class C4778c extends C4779d {

    /* renamed from: a */
    protected final C4781d f14052a;

    @Override // com.fasterxml.jackson.core.p164c.C4779d
    /* renamed from: a */
    public C4779d mo54710a() {
        return this;
    }

    @Override // com.fasterxml.jackson.core.p164c.C4779d
    /* renamed from: b */
    public C4779d mo54699b() {
        return this;
    }

    public C4778c(String str) {
        this(C4781d.m54665a(str));
    }

    public C4778c(C4781d dVar) {
        this.f14052a = dVar;
    }

    @Override // com.fasterxml.jackson.core.p164c.C4779d
    /* renamed from: a */
    public C4779d mo54707a(int i) {
        C4781d b = this.f14052a.m54660b(i);
        if (b == null) {
            return null;
        }
        if (b.m54671a()) {
            return C4779d.f14053b;
        }
        return new C4778c(b);
    }

    @Override // com.fasterxml.jackson.core.p164c.C4779d
    /* renamed from: a */
    public C4779d mo54703a(String str) {
        C4781d d = this.f14052a.m54655d(str);
        if (d == null) {
            return null;
        }
        if (d.m54671a()) {
            return C4779d.f14053b;
        }
        return new C4778c(d);
    }

    @Override // com.fasterxml.jackson.core.p164c.C4779d
    /* renamed from: c */
    protected boolean mo54696c() {
        return this.f14052a.m54671a();
    }

    @Override // com.fasterxml.jackson.core.p164c.C4779d
    public String toString() {
        return "[JsonPointerFilter at: " + this.f14052a + "]";
    }
}
