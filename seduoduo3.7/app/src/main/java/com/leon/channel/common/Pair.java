package com.leon.channel.common;

/* loaded from: classes2.dex */
public final class Pair<A, B> {

    /* renamed from: a */
    public final A f32520a;

    /* renamed from: b */
    public final B f32521b;

    public Pair(A a, B b) {
        this.f32520a = a;
        this.f32521b = b;
    }

    /* renamed from: a */
    public static <A, B> Pair<A, B> m8655a(A a, B b) {
        return new Pair<>(a, b);
    }

    /* renamed from: b */
    public B m8654b() {
        return this.f32521b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Pair.class != obj.getClass()) {
            return false;
        }
        Pair pair = (Pair) obj;
        A a = this.f32520a;
        if (a == null) {
            if (pair.f32520a != null) {
                return false;
            }
        } else if (!a.equals(pair.f32520a)) {
            return false;
        }
        B b = this.f32521b;
        if (b == null) {
            if (pair.f32521b != null) {
                return false;
            }
        } else if (!b.equals(pair.f32521b)) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        A a = this.f32520a;
        int i = 0;
        int hashCode = ((a == null ? 0 : a.hashCode()) + 31) * 31;
        B b = this.f32521b;
        if (b != null) {
            i = b.hashCode();
        }
        return hashCode + i;
    }

    public String toString() {
        return "first = " + this.f32520a + " , second = " + this.f32521b;
    }

    /* renamed from: a */
    public A m8656a() {
        return this.f32520a;
    }
}
