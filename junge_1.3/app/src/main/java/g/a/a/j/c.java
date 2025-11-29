package g.a.a.j;

/* loaded from: classes.dex */
public final class c<T> {

    /* renamed from: d  reason: collision with root package name */
    public int f3517d;

    /* renamed from: b  reason: collision with root package name */
    public int f3515b = 16;

    /* renamed from: c  reason: collision with root package name */
    public int f3516c = 21;

    /* renamed from: a  reason: collision with root package name */
    public a<T>[] f3514a = new a[16];

    /* loaded from: classes.dex */
    public static final class a<T> {

        /* renamed from: a  reason: collision with root package name */
        public final long f3518a;

        /* renamed from: b  reason: collision with root package name */
        public T f3519b;

        /* renamed from: c  reason: collision with root package name */
        public a<T> f3520c;

        public a(long j, T t, a<T> aVar) {
            this.f3518a = j;
            this.f3519b = t;
            this.f3520c = aVar;
        }
    }

    public T a(long j) {
        for (a<T> aVar = this.f3514a[((((int) j) ^ ((int) (j >>> 32))) & Integer.MAX_VALUE) % this.f3515b]; aVar != null; aVar = aVar.f3520c) {
            if (aVar.f3518a == j) {
                return aVar.f3519b;
            }
        }
        return null;
    }

    public T b(long j, T t) {
        int i = ((((int) j) ^ ((int) (j >>> 32))) & Integer.MAX_VALUE) % this.f3515b;
        a<T> aVar = this.f3514a[i];
        for (a<T> aVar2 = aVar; aVar2 != null; aVar2 = aVar2.f3520c) {
            if (aVar2.f3518a == j) {
                T t2 = aVar2.f3519b;
                aVar2.f3519b = t;
                return t2;
            }
        }
        this.f3514a[i] = new a<>(j, t, aVar);
        int i2 = this.f3517d + 1;
        this.f3517d = i2;
        if (i2 <= this.f3516c) {
            return null;
        }
        d(this.f3515b * 2);
        return null;
    }

    public T c(long j) {
        int i = ((((int) j) ^ ((int) (j >>> 32))) & Integer.MAX_VALUE) % this.f3515b;
        a<T> aVar = this.f3514a[i];
        a<T> aVar2 = null;
        while (aVar != null) {
            a<T> aVar3 = aVar.f3520c;
            if (aVar.f3518a == j) {
                if (aVar2 == null) {
                    this.f3514a[i] = aVar3;
                } else {
                    aVar2.f3520c = aVar3;
                }
                this.f3517d--;
                return aVar.f3519b;
            }
            aVar2 = aVar;
            aVar = aVar3;
        }
        return null;
    }

    public void d(int i) {
        a<T>[] aVarArr = new a[i];
        int length = this.f3514a.length;
        for (int i2 = 0; i2 < length; i2++) {
            a<T> aVar = this.f3514a[i2];
            while (aVar != null) {
                long j = aVar.f3518a;
                int i3 = ((((int) (j >>> 32)) ^ ((int) j)) & Integer.MAX_VALUE) % i;
                aVar = aVar.f3520c;
                aVar.f3520c = aVarArr[i3];
                aVarArr[i3] = aVar;
            }
        }
        this.f3514a = aVarArr;
        this.f3515b = i;
        this.f3516c = (i * 4) / 3;
    }
}
