package org1.greenrobot.greendao.p532j;

/* renamed from: h.a.b.j.c */
/* loaded from: classes2.dex */
public final class LongHashMap<T> {

    /* renamed from: a */
    public C6268a<T>[] f21041a;

    /* renamed from: b */
    public int f21042b;

    /* renamed from: c */
    public int f21043c;

    /* renamed from: d */
    public int f21044d;

    /* compiled from: LongHashMap.java */
    /* renamed from: h.a.b.j.c$a */
    /* loaded from: classes2.dex */
    public static final class C6268a<T> {

        /* renamed from: a */
        public final long f21045a;

        /* renamed from: b */
        public T f21046b;

        /* renamed from: c */
        public C6268a<T> f21047c;

        public C6268a(long j, T t, C6268a<T> aVar) {
            this.f21045a = j;
            this.f21046b = t;
            this.f21047c = aVar;
        }
    }

    public LongHashMap() {
        this(16);
    }

    /* renamed from: a */
    public T m200a(long j) {
        for (C6268a<T> aVar = this.f21041a[((((int) j) ^ ((int) (j >>> 32))) & Integer.MAX_VALUE) % this.f21042b]; aVar != null; aVar = aVar.f21047c) {
            if (aVar.f21045a == j) {
                return aVar.f21046b;
            }
        }
        return null;
    }

    /* renamed from: b */
    public T m197b(long j) {
        int i = ((((int) j) ^ ((int) (j >>> 32))) & Integer.MAX_VALUE) % this.f21042b;
        C6268a<T> aVar = this.f21041a[i];
        C6268a<T> aVar2 = null;
        while (aVar != null) {
            C6268a<T> aVar3 = aVar.f21047c;
            if (aVar.f21045a == j) {
                if (aVar2 == null) {
                    this.f21041a[i] = aVar3;
                } else {
                    aVar2.f21047c = aVar3;
                }
                this.f21044d--;
                return aVar.f21046b;
            }
            aVar2 = aVar;
            aVar = aVar3;
        }
        return null;
    }

    public LongHashMap(int i) {
        this.f21042b = i;
        this.f21043c = (i * 4) / 3;
        this.f21041a = new C6268a[i];
    }

    /* renamed from: a */
    public T m199a(long j, T t) {
        int i = ((((int) j) ^ ((int) (j >>> 32))) & Integer.MAX_VALUE) % this.f21042b;
        C6268a<T> aVar = this.f21041a[i];
        for (C6268a<T> aVar2 = aVar; aVar2 != null; aVar2 = aVar2.f21047c) {
            if (aVar2.f21045a == j) {
                T t2 = aVar2.f21046b;
                aVar2.f21046b = t;
                return t2;
            }
        }
        this.f21041a[i] = new C6268a<>(j, t, aVar);
        this.f21044d++;
        if (this.f21044d <= this.f21043c) {
            return null;
        }
        m198b(this.f21042b * 2);
        return null;
    }

    /* renamed from: b */
    public void m198b(int i) {
        C6268a<T>[] aVarArr = new C6268a[i];
        int length = this.f21041a.length;
        for (int i2 = 0; i2 < length; i2++) {
            C6268a<T> aVar = this.f21041a[i2];
            while (aVar != null) {
                long j = aVar.f21045a;
                int i3 = ((((int) (j >>> 32)) ^ ((int) j)) & Integer.MAX_VALUE) % i;
                C6268a<T> aVar2 = aVar.f21047c;
                aVar.f21047c = aVarArr[i3];
                aVarArr[i3] = aVar;
                aVar = aVar2;
            }
        }
        this.f21041a = aVarArr;
        this.f21042b = i;
        this.f21043c = (i * 4) / 3;
    }

    /* renamed from: a */
    public void m201a(int i) {
        m198b((i * 5) / 3);
    }
}
