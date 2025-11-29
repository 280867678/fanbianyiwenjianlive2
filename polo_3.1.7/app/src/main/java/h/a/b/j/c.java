package h.a.b.j;

/* compiled from: LongHashMap.java */
/* loaded from: classes2.dex */
public final class c<T> {

    /* renamed from: a  reason: collision with root package name */
    public a<T>[] f14743a;

    /* renamed from: b  reason: collision with root package name */
    public int f14744b;

    /* renamed from: c  reason: collision with root package name */
    public int f14745c;

    /* renamed from: d  reason: collision with root package name */
    public int f14746d;

    /* compiled from: LongHashMap.java */
    /* loaded from: classes2.dex */
    public static final class a<T> {

        /* renamed from: a  reason: collision with root package name */
        public final long f14747a;

        /* renamed from: b  reason: collision with root package name */
        public T f14748b;

        /* renamed from: c  reason: collision with root package name */
        public a<T> f14749c;

        public a(long j, T t, a<T> aVar) {
            this.f14747a = j;
            this.f14748b = t;
            this.f14749c = aVar;
        }
    }

    public c() {
        this(16);
    }

    public T a(long j) {
        for (a<T> aVar = this.f14743a[((((int) j) ^ ((int) (j >>> 32))) & Integer.MAX_VALUE) % this.f14744b]; aVar != null; aVar = aVar.f14749c) {
            if (aVar.f14747a == j) {
                return aVar.f14748b;
            }
        }
        return null;
    }

    public T b(long j) {
        int i2 = ((((int) j) ^ ((int) (j >>> 32))) & Integer.MAX_VALUE) % this.f14744b;
        a<T> aVar = this.f14743a[i2];
        a<T> aVar2 = null;
        while (aVar != null) {
            a<T> aVar3 = aVar.f14749c;
            if (aVar.f14747a == j) {
                if (aVar2 == null) {
                    this.f14743a[i2] = aVar3;
                } else {
                    aVar2.f14749c = aVar3;
                }
                this.f14746d--;
                return aVar.f14748b;
            }
            aVar2 = aVar;
            aVar = aVar3;
        }
        return null;
    }

    public c(int i2) {
        this.f14744b = i2;
        this.f14745c = (i2 * 4) / 3;
        this.f14743a = new a[i2];
    }

    public T a(long j, T t) {
        int i2 = ((((int) j) ^ ((int) (j >>> 32))) & Integer.MAX_VALUE) % this.f14744b;
        a<T> aVar = this.f14743a[i2];
        for (a<T> aVar2 = aVar; aVar2 != null; aVar2 = aVar2.f14749c) {
            if (aVar2.f14747a == j) {
                T t2 = aVar2.f14748b;
                aVar2.f14748b = t;
                return t2;
            }
        }
        this.f14743a[i2] = new a<>(j, t, aVar);
        this.f14746d++;
        if (this.f14746d <= this.f14745c) {
            return null;
        }
        b(this.f14744b * 2);
        return null;
    }

    public void b(int i2) {
        a<T>[] aVarArr = new a[i2];
        int length = this.f14743a.length;
        for (int i3 = 0; i3 < length; i3++) {
            a<T> aVar = this.f14743a[i3];
            while (aVar != null) {
                long j = aVar.f14747a;
                int i4 = ((((int) (j >>> 32)) ^ ((int) j)) & Integer.MAX_VALUE) % i2;
                a<T> aVar2 = aVar.f14749c;
                aVar.f14749c = aVarArr[i4];
                aVarArr[i4] = aVar;
                aVar = aVar2;
            }
        }
        this.f14743a = aVarArr;
        this.f14744b = i2;
        this.f14745c = (i2 * 4) / 3;
    }

    public void a(int i2) {
        b((i2 * 5) / 3);
    }
}
