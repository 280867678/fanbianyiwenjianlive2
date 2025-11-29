package androidx.constraintlayout.solver;

/* renamed from: androidx.constraintlayout.solver.g */
/* loaded from: classes.dex */
final class Pools {

    /* renamed from: a */
    private static final boolean f2012a = false;

    /* compiled from: Pools.java */
    /* renamed from: androidx.constraintlayout.solver.g$a */
    /* loaded from: classes.dex */
    interface AbstractC0303a<T> {
        /* renamed from: a */
        T mo37049a();

        /* renamed from: a */
        void mo37047a(T[] tArr, int i);

        /* renamed from: a */
        boolean mo37048a(T t);
    }

    private Pools() {
    }

    /* compiled from: Pools.java */
    /* renamed from: androidx.constraintlayout.solver.g$b */
    /* loaded from: classes.dex */
    static class C0304b<T> implements AbstractC0303a<T> {

        /* renamed from: a */
        private final Object[] f2013a;

        /* renamed from: b */
        private int f2014b;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C0304b(int i) {
            if (i > 0) {
                this.f2013a = new Object[i];
                return;
            }
            throw new IllegalArgumentException("The max pool size must be > 0");
        }

        @Override // androidx.constraintlayout.solver.Pools.AbstractC0303a
        /* renamed from: a */
        public T mo37049a() {
            int i = this.f2014b;
            if (i <= 0) {
                return null;
            }
            int i2 = i - 1;
            Object[] objArr = this.f2013a;
            T t = (T) objArr[i2];
            objArr[i2] = null;
            this.f2014b = i - 1;
            return t;
        }

        @Override // androidx.constraintlayout.solver.Pools.AbstractC0303a
        /* renamed from: a */
        public boolean mo37048a(T t) {
            int i = this.f2014b;
            Object[] objArr = this.f2013a;
            if (i >= objArr.length) {
                return false;
            }
            objArr[i] = t;
            this.f2014b = i + 1;
            return true;
        }

        @Override // androidx.constraintlayout.solver.Pools.AbstractC0303a
        /* renamed from: a */
        public void mo37047a(T[] tArr, int i) {
            if (i > tArr.length) {
                i = tArr.length;
            }
            for (int i2 = 0; i2 < i; i2++) {
                T t = tArr[i2];
                int i3 = this.f2014b;
                Object[] objArr = this.f2013a;
                if (i3 < objArr.length) {
                    objArr[i3] = t;
                    this.f2014b = i3 + 1;
                }
            }
        }

        /* renamed from: b */
        private boolean m37046b(T t) {
            for (int i = 0; i < this.f2014b; i++) {
                if (this.f2013a[i] == t) {
                    return true;
                }
            }
            return false;
        }
    }
}
