package com.p042a.p043a;

/* renamed from: com.a.a.f */
/* loaded from: classes2.dex */
public final class C2352f<T> {

    /* renamed from: a */
    private final int f4430a;

    /* renamed from: b */
    private final T f4431b;

    public C2352f(int i, T t) {
        this.f4430a = i;
        this.f4431b = t;
    }

    /* renamed from: a */
    public int m68105a() {
        return this.f4430a;
    }

    /* renamed from: b */
    public T m68104b() {
        return this.f4431b;
    }

    public int hashCode() {
        int i = (679 + this.f4430a) * 97;
        T t = this.f4431b;
        return i + (t != null ? t.hashCode() : 0);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C2352f fVar = (C2352f) obj;
        if (this.f4430a != fVar.f4430a) {
            return false;
        }
        T t = this.f4431b;
        T t2 = fVar.f4431b;
        if (t != t2) {
            return t != null && t.equals(t2);
        }
        return true;
    }

    public String toString() {
        return "IntPair[" + this.f4430a + ", " + this.f4431b + ']';
    }
}
