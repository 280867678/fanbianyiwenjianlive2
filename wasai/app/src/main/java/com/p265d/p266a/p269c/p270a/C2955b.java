package com.p265d.p266a.p269c.p270a;

/* compiled from: Pair.java */
/* renamed from: com.d.a.c.a.b */
/* loaded from: classes.dex */
final class C2955b<A, B> {

    /* renamed from: a */
    private final A f14567a;

    /* renamed from: b */
    private final B f14568b;

    private C2955b(A a, B b) {
        this.f14567a = a;
        this.f14568b = b;
    }

    /* renamed from: a */
    public static <A, B> C2955b<A, B> m10244a(A a, B b) {
        return new C2955b<>(a, b);
    }

    /* renamed from: a */
    public A m10245a() {
        return this.f14567a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C2955b bVar = (C2955b) obj;
        A a = this.f14567a;
        if (a == null ? bVar.f14567a != null : !a.equals(bVar.f14567a)) {
            return false;
        }
        B b = this.f14568b;
        return b != null ? b.equals(bVar.f14568b) : bVar.f14568b == null;
    }

    public int hashCode() {
        A a = this.f14567a;
        int i = 0;
        int hashCode = (a != null ? a.hashCode() : 0) * 31;
        B b = this.f14568b;
        if (b != null) {
            i = b.hashCode();
        }
        return hashCode + i;
    }
}
