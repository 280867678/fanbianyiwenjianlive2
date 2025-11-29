package com;

/* compiled from: ۢۢۖۖۢۖۖۢۖۖۢۖۢۢۖۢۖۖۖۖۖۢۢۖۖۢۖۢۖۖ */
/* renamed from: com.sV */
/* loaded from: classes6.dex */
public class C11495sV {

    /* renamed from: a */
    public Class<?> f39326a;

    /* renamed from: b */
    public Class<?> f39327b;

    /* renamed from: c */
    public Class<?> f39328c;

    public C11495sV() {
    }

    public C11495sV(Class<?> cls, Class<?> cls2, Class<?> cls3) {
        this.f39326a = cls;
        this.f39327b = cls2;
        this.f39328c = cls3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C11495sV.class != obj.getClass()) {
            return false;
        }
        C11495sV sVVar = (C11495sV) obj;
        return this.f39326a.equals(sVVar.f39326a) && this.f39327b.equals(sVVar.f39327b) && C12065tH.m31481b(this.f39328c, sVVar.f39328c);
    }

    public int hashCode() {
        int hashCode = (this.f39327b.hashCode() + (this.f39326a.hashCode() * 31)) * 31;
        Class<?> cls = this.f39328c;
        return hashCode + (cls != null ? cls.hashCode() : 0);
    }

    public String toString() {
        StringBuilder a = C7565hQ.m44562a("MultiClassKey{first=");
        a.append(this.f39326a);
        a.append(", second=");
        a.append(this.f39327b);
        a.append('}');
        return a.toString();
    }
}
