package android.support.constraint.p012a;

/* renamed from: android.support.constraint.a.g */
/* loaded from: classes.dex */
final class Pools {

    /* compiled from: Pools.java */
    /* renamed from: android.support.constraint.a.g$a */
    /* loaded from: classes.dex */
    interface AbstractC0054a<T> {
        /* renamed from: a */
        T mo25853a();

        /* renamed from: a */
        void mo25851a(T[] tArr, int i);

        /* renamed from: a */
        boolean mo25852a(T t);
    }

    /* compiled from: Pools.java */
    /* renamed from: android.support.constraint.a.g$b */
    /* loaded from: classes.dex */
    static class C0055b<T> implements AbstractC0054a<T> {

        /* renamed from: a */
        private final Object[] f516a;

        /* renamed from: b */
        private int f517b;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C0055b(int i) {
            if (i > 0) {
                this.f516a = new Object[i];
                return;
            }
            throw new IllegalArgumentException("The max pool size must be > 0");
        }

        @Override // android.support.constraint.p012a.Pools.AbstractC0054a
        /* renamed from: a */
        public T mo25853a() {
            int i = this.f517b;
            if (i <= 0) {
                return null;
            }
            int i2 = i - 1;
            Object[] objArr = this.f516a;
            T t = (T) objArr[i2];
            objArr[i2] = null;
            this.f517b = i - 1;
            return t;
        }

        @Override // android.support.constraint.p012a.Pools.AbstractC0054a
        /* renamed from: a */
        public boolean mo25852a(T t) {
            int i = this.f517b;
            Object[] objArr = this.f516a;
            if (i >= objArr.length) {
                return false;
            }
            objArr[i] = t;
            this.f517b = i + 1;
            return true;
        }

        @Override // android.support.constraint.p012a.Pools.AbstractC0054a
        /* renamed from: a */
        public void mo25851a(T[] tArr, int i) {
            if (i > tArr.length) {
                i = tArr.length;
            }
            for (int i2 = 0; i2 < i; i2++) {
                T t = tArr[i2];
                int i3 = this.f517b;
                Object[] objArr = this.f516a;
                if (i3 < objArr.length) {
                    objArr[i3] = t;
                    this.f517b = i3 + 1;
                }
            }
        }
    }
}
