package com.bumptech.glide.p295t;

/* renamed from: com.bumptech.glide.t.i */
/* loaded from: classes.dex */
public class C3955i {

    /* renamed from: a */
    private Class<?> f14972a;

    /* renamed from: b */
    private Class<?> f14973b;

    /* renamed from: c */
    private Class<?> f14974c;

    public C3955i() {
    }

    public C3955i(Class<?> cls, Class<?> cls2, Class<?> cls3) {
        m12965a(cls, cls2, cls3);
    }

    /* renamed from: a */
    public void m12965a(Class<?> cls, Class<?> cls2, Class<?> cls3) {
        this.f14972a = cls;
        this.f14973b = cls2;
        this.f14974c = cls3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C3955i.class != obj.getClass()) {
            return false;
        }
        C3955i c3955i = (C3955i) obj;
        return this.f14972a.equals(c3955i.f14972a) && this.f14973b.equals(c3955i.f14973b) && C3957k.m12956d(this.f14974c, c3955i.f14974c);
    }

    public int hashCode() {
        int hashCode = ((this.f14972a.hashCode() * 31) + this.f14973b.hashCode()) * 31;
        Class<?> cls = this.f14974c;
        return hashCode + (cls != null ? cls.hashCode() : 0);
    }

    public String toString() {
        return "MultiClassKey{first=" + this.f14972a + ", second=" + this.f14973b + '}';
    }
}
