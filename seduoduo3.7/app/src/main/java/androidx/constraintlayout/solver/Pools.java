package androidx.constraintlayout.solver;

/* loaded from: classes.dex */
public final class Pools {

    /* loaded from: classes.dex */
    interface Pool<T> {
        /* renamed from: a */
        T mo40889a();

        /* renamed from: a */
        void mo40887a(T[] tArr, int i);

        /* renamed from: a */
        boolean mo40888a(T t);
    }

    /* loaded from: classes.dex */
    static class SimplePool<T> implements Pool<T> {

        /* renamed from: a */
        public final Object[] f2142a;

        /* renamed from: b */
        public int f2143b;

        public SimplePool(int i) {
            if (i > 0) {
                this.f2142a = new Object[i];
                return;
            }
            throw new IllegalArgumentException("The max pool size must be > 0");
        }

        @Override // androidx.constraintlayout.solver.Pools.Pool
        /* renamed from: a */
        public T mo40889a() {
            int i = this.f2143b;
            if (i <= 0) {
                return null;
            }
            int i2 = i - 1;
            Object[] objArr = this.f2142a;
            T t = (T) objArr[i2];
            objArr[i2] = null;
            this.f2143b = i - 1;
            return t;
        }

        @Override // androidx.constraintlayout.solver.Pools.Pool
        /* renamed from: a */
        public boolean mo40888a(T t) {
            int i = this.f2143b;
            Object[] objArr = this.f2142a;
            if (i >= objArr.length) {
                return false;
            }
            objArr[i] = t;
            this.f2143b = i + 1;
            return true;
        }

        @Override // androidx.constraintlayout.solver.Pools.Pool
        /* renamed from: a */
        public void mo40887a(T[] tArr, int i) {
            if (i > tArr.length) {
                i = tArr.length;
            }
            for (int i2 = 0; i2 < i; i2++) {
                T t = tArr[i2];
                int i3 = this.f2143b;
                Object[] objArr = this.f2142a;
                if (i3 < objArr.length) {
                    objArr[i3] = t;
                    this.f2143b = i3 + 1;
                }
            }
        }
    }
}
