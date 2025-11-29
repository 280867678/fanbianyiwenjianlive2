package com.bumptech.glide.p300t;

/* renamed from: com.bumptech.glide.t.i */
/* loaded from: classes.dex */
public class C4028i {

    /* renamed from: a */
    private Class<?> f15145a;

    /* renamed from: b */
    private Class<?> f15146b;

    /* renamed from: c */
    private Class<?> f15147c;

    public C4028i() {
    }

    public C4028i(Class<?> cls, Class<?> cls2, Class<?> cls3) {
        m13876a(cls, cls2, cls3);
    }

    /* renamed from: a */
    public void m13876a(Class<?> cls, Class<?> cls2, Class<?> cls3) {
        this.f15145a = cls;
        this.f15146b = cls2;
        this.f15147c = cls3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C4028i.class != obj.getClass()) {
            return false;
        }
        C4028i c4028i = (C4028i) obj;
        return this.f15145a.equals(c4028i.f15145a) && this.f15146b.equals(c4028i.f15146b) && C4030k.m13867d(this.f15147c, c4028i.f15147c);
    }

    public int hashCode() {
        int hashCode = ((this.f15145a.hashCode() * 31) + this.f15146b.hashCode()) * 31;
        Class<?> cls = this.f15147c;
        return hashCode + (cls != null ? cls.hashCode() : 0);
    }

    public String toString() {
        return "MultiClassKey{first=" + this.f15145a + ", second=" + this.f15146b + '}';
    }
}
