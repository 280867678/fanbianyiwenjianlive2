package com;

/* compiled from: ۖۢۢۢۢۢۖۖۢۢۢۢۖۖۢۖۖۢۖۖۢۢۖۖۖۖۢۖۢۢ */
/* renamed from: com.oA */
/* loaded from: classes6.dex */
public final class C8567oA implements AbstractC11202oz {

    /* renamed from: a */
    public final C8568oB f27641a;

    /* renamed from: b */
    public int f27642b;

    /* renamed from: c */
    public Class<?> f27643c;

    public C8567oA(C8568oB oBVar) {
        this.f27641a = oBVar;
    }

    @Override // com.AbstractC11202oz
    /* renamed from: a */
    public void mo33572a() {
        this.f27641a.m43622a(this);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C8567oA)) {
            return false;
        }
        C8567oA oAVar = (C8567oA) obj;
        return this.f27642b == oAVar.f27642b && this.f27643c == oAVar.f27643c;
    }

    public int hashCode() {
        int i = this.f27642b * 31;
        Class<?> cls = this.f27643c;
        return i + (cls != null ? cls.hashCode() : 0);
    }

    public String toString() {
        StringBuilder a = C7565hQ.m44562a("Key{size=");
        a.append(this.f27642b);
        a.append("array=");
        a.append(this.f27643c);
        a.append('}');
        return a.toString();
    }
}
