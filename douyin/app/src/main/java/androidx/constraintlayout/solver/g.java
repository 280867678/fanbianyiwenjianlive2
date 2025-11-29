package androidx.constraintlayout.solver;

/* compiled from: Pools.java */
/* loaded from: classes.dex */
final class g {

    /* renamed from: a  reason: collision with root package name */
    private static final boolean f449a = false;

    /* compiled from: Pools.java */
    /* loaded from: classes.dex */
    interface a<T> {
        T a();

        void a(T[] tArr, int i);

        boolean a(T t);
    }

    private g() {
    }

    /* compiled from: Pools.java */
    /* loaded from: classes.dex */
    static class b<T> implements a<T> {

        /* renamed from: a  reason: collision with root package name */
        private final Object[] f450a;

        /* renamed from: b  reason: collision with root package name */
        private int f451b;

        /* JADX INFO: Access modifiers changed from: package-private */
        public b(int i) {
            if (i > 0) {
                this.f450a = new Object[i];
                return;
            }
            throw new IllegalArgumentException("The max pool size must be > 0");
        }

        private boolean b(T t) {
            for (int i = 0; i < this.f451b; i++) {
                if (this.f450a[i] == t) {
                    return true;
                }
            }
            return false;
        }

        @Override // androidx.constraintlayout.solver.g.a
        public T a() {
            int i = this.f451b;
            if (i <= 0) {
                return null;
            }
            int i2 = i - 1;
            Object[] objArr = this.f450a;
            T t = (T) objArr[i2];
            objArr[i2] = null;
            this.f451b = i - 1;
            return t;
        }

        @Override // androidx.constraintlayout.solver.g.a
        public boolean a(T t) {
            int i = this.f451b;
            Object[] objArr = this.f450a;
            if (i >= objArr.length) {
                return false;
            }
            objArr[i] = t;
            this.f451b = i + 1;
            return true;
        }

        @Override // androidx.constraintlayout.solver.g.a
        public void a(T[] tArr, int i) {
            if (i > tArr.length) {
                i = tArr.length;
            }
            for (int i2 = 0; i2 < i; i2++) {
                T t = tArr[i2];
                int i3 = this.f451b;
                Object[] objArr = this.f450a;
                if (i3 < objArr.length) {
                    objArr[i3] = t;
                    this.f451b = i3 + 1;
                }
            }
        }
    }
}
