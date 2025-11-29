package com.bumptech.glide.p241g;

/* renamed from: com.bumptech.glide.g.i */
/* loaded from: classes.dex */
public class MultiClassKey {

    /* renamed from: a */
    private Class<?> f13658a;

    /* renamed from: b */
    private Class<?> f13659b;

    /* renamed from: c */
    private Class<?> f13660c;

    public MultiClassKey() {
    }

    public MultiClassKey(Class<?> cls, Class<?> cls2, Class<?> cls3) {
        m11215a(cls, cls2, cls3);
    }

    /* renamed from: a */
    public void m11215a(Class<?> cls, Class<?> cls2, Class<?> cls3) {
        this.f13658a = cls;
        this.f13659b = cls2;
        this.f13660c = cls3;
    }

    public String toString() {
        return "MultiClassKey{first=" + this.f13658a + ", second=" + this.f13659b + '}';
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        MultiClassKey iVar = (MultiClassKey) obj;
        return this.f13658a.equals(iVar.f13658a) && this.f13659b.equals(iVar.f13659b) && C2726k.m11200a(this.f13660c, iVar.f13660c);
    }

    public int hashCode() {
        int hashCode = ((this.f13658a.hashCode() * 31) + this.f13659b.hashCode()) * 31;
        Class<?> cls = this.f13660c;
        return hashCode + (cls != null ? cls.hashCode() : 0);
    }
}
