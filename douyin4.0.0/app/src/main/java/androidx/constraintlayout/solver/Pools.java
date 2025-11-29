package androidx.constraintlayout.solver;

/* renamed from: androidx.constraintlayout.solver.g */
/* loaded from: classes.dex */
final class Pools {

    /* renamed from: a */
    private static final boolean f2831a = false;

    /* compiled from: Pools.java */
    /* renamed from: androidx.constraintlayout.solver.g$a */
    /* loaded from: classes.dex */
    interface AbstractC0383a<T> {
        /* renamed from: a */
        T mo41357a();

        /* renamed from: a */
        void mo41355a(T[] tArr, int i);

        /* renamed from: a */
        boolean mo41356a(T t);
    }

    private Pools() {
    }

    /* compiled from: Pools.java */
    /* renamed from: androidx.constraintlayout.solver.g$b */
    /* loaded from: classes.dex */
    static class C0384b<T> implements AbstractC0383a<T> {

        /* renamed from: a */
        private final Object[] f2832a;

        /* renamed from: b */
        private int f2833b;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C0384b(int i) {
            if (i > 0) {
                this.f2832a = new Object[i];
                return;
            }
            throw new IllegalArgumentException("The max pool size must be > 0");
        }

        @Override // androidx.constraintlayout.solver.Pools.AbstractC0383a
        /* renamed from: a */
        public T mo41357a() {
            int i = this.f2833b;
            if (i <= 0) {
                return null;
            }
            int i2 = i - 1;
            Object[] objArr = this.f2832a;
            T t = (T) objArr[i2];
            objArr[i2] = null;
            this.f2833b = i - 1;
            return t;
        }

        @Override // androidx.constraintlayout.solver.Pools.AbstractC0383a
        /* renamed from: a */
        public boolean mo41356a(T t) {
            int i = this.f2833b;
            Object[] objArr = this.f2832a;
            if (i >= objArr.length) {
                return false;
            }
            objArr[i] = t;
            this.f2833b = i + 1;
            return true;
        }

        @Override // androidx.constraintlayout.solver.Pools.AbstractC0383a
        /* renamed from: a */
        public void mo41355a(T[] tArr, int i) {
            if (i > tArr.length) {
                i = tArr.length;
            }
            for (int i2 = 0; i2 < i; i2++) {
                T t = tArr[i2];
                int i3 = this.f2833b;
                Object[] objArr = this.f2832a;
                if (i3 < objArr.length) {
                    objArr[i3] = t;
                    this.f2833b = i3 + 1;
                }
            }
        }

        /* renamed from: b */
        private boolean m41354b(T t) {
            for (int i = 0; i < this.f2833b; i++) {
                if (this.f2832a[i] == t) {
                    return true;
                }
            }
            return false;
        }
    }
}
