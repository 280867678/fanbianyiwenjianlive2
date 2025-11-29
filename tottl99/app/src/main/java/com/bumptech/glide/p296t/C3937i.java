package com.bumptech.glide.p296t;

/* renamed from: com.bumptech.glide.t.i */
/* loaded from: classes.dex */
public class C3937i {

    /* renamed from: a */
    private Class<?> f14966a;

    /* renamed from: b */
    private Class<?> f14967b;

    /* renamed from: c */
    private Class<?> f14968c;

    public C3937i() {
    }

    public C3937i(Class<?> cls, Class<?> cls2, Class<?> cls3) {
        mo13738a(cls, cls2, cls3);
    }

    /* renamed from: a */
    public void mo13738a(Class<?> cls, Class<?> cls2, Class<?> cls3) {
        this.f14966a = cls;
        this.f14967b = cls2;
        this.f14968c = cls3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C3937i.class != obj.getClass()) {
            return false;
        }
        C3937i c3937i = (C3937i) obj;
        return this.f14966a.equals(c3937i.f14966a) && this.f14967b.equals(c3937i.f14967b) && C3939k.m17444d(this.f14968c, c3937i.f14968c);
    }

    public int hashCode() {
        int hashCode = ((this.f14966a.hashCode() * 31) + this.f14967b.hashCode()) * 31;
        Class<?> cls = this.f14968c;
        return hashCode + (cls != null ? cls.hashCode() : 0);
    }

    public String toString() {
        return "MultiClassKey{first=" + this.f14966a + ", second=" + this.f14967b + '}';
    }
}
