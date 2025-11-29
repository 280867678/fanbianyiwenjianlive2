package com.danikula.videocache.p150c.p151a;

import java.lang.Comparable;

/* renamed from: com.danikula.videocache.c.a.f */
/* loaded from: classes2.dex */
public final class C4413f<T extends Comparable<? super T>> {

    /* renamed from: a */
    private T f12890a;

    /* renamed from: b */
    private T f12891b;

    public C4413f(T t, T t2) {
        if (t.compareTo(t2) <= 0) {
            this.f12890a = t;
            this.f12891b = t2;
            return;
        }
        throw new IllegalArgumentException("lower must be less than or equal to upper");
    }

    /* renamed from: a */
    public static <T extends Comparable<? super T>> C4413f<T> m55897a(T t, T t2) {
        return new C4413f<>(t, t2);
    }

    /* renamed from: a */
    public T m55900a() {
        return this.f12890a;
    }

    /* renamed from: b */
    public T m55896b() {
        return this.f12891b;
    }

    /* renamed from: a */
    public boolean m55898a(T t) {
        return (t.compareTo(this.f12890a) >= 0) && (t.compareTo(this.f12891b) <= 0);
    }

    /* renamed from: a */
    public boolean m55899a(C4413f<T> fVar) {
        return (fVar.f12890a.compareTo(this.f12890a) >= 0) && (fVar.f12891b.compareTo(this.f12891b) <= 0);
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4413f)) {
            return false;
        }
        C4413f fVar = (C4413f) obj;
        return this.f12890a.equals(fVar.f12890a) && this.f12891b.equals(fVar.f12891b);
    }

    /* renamed from: b */
    public T m55894b(T t) {
        if (t.compareTo(this.f12890a) < 0) {
            return this.f12890a;
        }
        return t.compareTo(this.f12891b) > 0 ? this.f12891b : t;
    }

    /* renamed from: b */
    public C4413f<T> m55895b(C4413f<T> fVar) {
        int compareTo = fVar.f12890a.compareTo(this.f12890a);
        int compareTo2 = fVar.f12891b.compareTo(this.f12891b);
        if (compareTo <= 0 && compareTo2 >= 0) {
            return this;
        }
        if (compareTo >= 0 && compareTo2 <= 0) {
            return fVar;
        }
        return m55897a(compareTo <= 0 ? this.f12890a : fVar.f12890a, compareTo2 >= 0 ? this.f12891b : fVar.f12891b);
    }

    /* renamed from: b */
    public C4413f<T> m55893b(T t, T t2) {
        int compareTo = t.compareTo(this.f12890a);
        int compareTo2 = t2.compareTo(this.f12891b);
        if (compareTo <= 0 && compareTo2 >= 0) {
            return this;
        }
        if (compareTo <= 0) {
            t = this.f12890a;
        }
        if (compareTo2 >= 0) {
            t2 = this.f12891b;
        }
        return m55897a(t, t2);
    }

    /* renamed from: c */
    public C4413f<T> m55892c(C4413f<T> fVar) {
        int compareTo = fVar.f12890a.compareTo(this.f12890a);
        int compareTo2 = fVar.f12891b.compareTo(this.f12891b);
        if (compareTo <= 0 && compareTo2 >= 0) {
            return fVar;
        }
        if (compareTo >= 0 && compareTo2 <= 0) {
            return this;
        }
        return m55897a(compareTo >= 0 ? this.f12890a : fVar.f12890a, compareTo2 <= 0 ? this.f12891b : fVar.f12891b);
    }

    /* renamed from: c */
    public C4413f<T> m55890c(T t, T t2) {
        int compareTo = t.compareTo(this.f12890a);
        int compareTo2 = t2.compareTo(this.f12891b);
        if (compareTo >= 0 && compareTo2 <= 0) {
            return this;
        }
        if (compareTo >= 0) {
            t = this.f12890a;
        }
        if (compareTo2 <= 0) {
            t2 = this.f12891b;
        }
        return m55897a(t, t2);
    }

    /* renamed from: c */
    public C4413f<T> m55891c(T t) {
        return m55890c(t, t);
    }

    public String toString() {
        return String.format("[%s, %s]", this.f12890a, this.f12891b);
    }
}
