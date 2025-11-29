package com.fasterxml.jackson.databind.util;

/* renamed from: com.fasterxml.jackson.databind.util.p */
/* loaded from: classes4.dex */
public abstract class AbstractC5117p<T> {

    /* renamed from: a */
    static final int f15086a = 12;

    /* renamed from: b */
    static final int f15087b = 16384;

    /* renamed from: c */
    static final int f15088c = 262144;

    /* renamed from: d */
    protected T f15089d;

    /* renamed from: e */
    protected C5118a<T> f15090e;

    /* renamed from: f */
    protected C5118a<T> f15091f;

    /* renamed from: g */
    protected int f15092g;

    /* renamed from: b */
    protected abstract T mo52700b(int i);

    /* renamed from: a */
    public int m52703a() {
        return this.f15092g;
    }

    /* renamed from: b */
    public T m52701b() {
        m52698c();
        T t = this.f15089d;
        return t == null ? mo52700b(12) : t;
    }

    /* renamed from: a */
    public final T m52702a(T t, int i) {
        C5118a<T> aVar = new C5118a<>(t, i);
        if (this.f15090e == null) {
            this.f15091f = aVar;
            this.f15090e = aVar;
        } else {
            this.f15091f.m52696a(aVar);
            this.f15091f = aVar;
        }
        this.f15092g += i;
        return mo52700b(i < 16384 ? i + i : i + (i >> 2));
    }

    /* renamed from: b */
    public T m52699b(T t, int i) {
        int i2 = this.f15092g + i;
        T b = mo52700b(i2);
        int i3 = 0;
        for (C5118a<T> aVar = this.f15090e; aVar != null; aVar = aVar.m52694b()) {
            i3 = aVar.m52695a(b, i3);
        }
        System.arraycopy(t, 0, b, i3, i);
        int i4 = i3 + i;
        if (i4 == i2) {
            return b;
        }
        throw new IllegalStateException("Should have gotten " + i2 + " entries, got " + i4);
    }

    /* renamed from: c */
    protected void m52698c() {
        C5118a<T> aVar = this.f15091f;
        if (aVar != null) {
            this.f15089d = aVar.m52697a();
        }
        this.f15091f = null;
        this.f15090e = null;
        this.f15092g = 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.fasterxml.jackson.databind.util.p$a */
    /* loaded from: classes4.dex */
    public static final class C5118a<T> {

        /* renamed from: a */
        final T f15093a;

        /* renamed from: b */
        final int f15094b;

        /* renamed from: c */
        C5118a<T> f15095c;

        public C5118a(T t, int i) {
            this.f15093a = t;
            this.f15094b = i;
        }

        /* renamed from: a */
        public T m52697a() {
            return this.f15093a;
        }

        /* renamed from: a */
        public int m52695a(T t, int i) {
            System.arraycopy(this.f15093a, 0, t, i, this.f15094b);
            return i + this.f15094b;
        }

        /* renamed from: b */
        public C5118a<T> m52694b() {
            return this.f15095c;
        }

        /* renamed from: a */
        public void m52696a(C5118a<T> aVar) {
            if (this.f15095c == null) {
                this.f15095c = aVar;
                return;
            }
            throw new IllegalStateException();
        }
    }
}
