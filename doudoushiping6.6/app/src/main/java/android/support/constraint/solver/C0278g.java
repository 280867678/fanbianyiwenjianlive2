package android.support.constraint.solver;

/* renamed from: android.support.constraint.solver.g */
/* loaded from: classes2.dex */
final class C0278g {

    /* renamed from: a */
    private static final boolean f698a = false;

    /* renamed from: android.support.constraint.solver.g$a */
    /* loaded from: classes3.dex */
    interface AbstractC0279a<T> {
        /* renamed from: a */
        T mo71975a();

        /* renamed from: a */
        void mo71973a(T[] tArr, int i);

        /* renamed from: a */
        boolean mo71974a(T t);
    }

    private C0278g() {
    }

    /* renamed from: android.support.constraint.solver.g$b */
    /* loaded from: classes3.dex */
    static class C0280b<T> implements AbstractC0279a<T> {

        /* renamed from: a */
        private final Object[] f699a;

        /* renamed from: b */
        private int f700b;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C0280b(int i) {
            if (i > 0) {
                this.f699a = new Object[i];
                return;
            }
            throw new IllegalArgumentException("The max pool size must be > 0");
        }

        @Override // android.support.constraint.solver.C0278g.AbstractC0279a
        /* renamed from: a */
        public T mo71975a() {
            int i = this.f700b;
            if (i <= 0) {
                return null;
            }
            int i2 = i - 1;
            Object[] objArr = this.f699a;
            T t = (T) objArr[i2];
            objArr[i2] = null;
            this.f700b = i - 1;
            return t;
        }

        @Override // android.support.constraint.solver.C0278g.AbstractC0279a
        /* renamed from: a */
        public boolean mo71974a(T t) {
            int i = this.f700b;
            Object[] objArr = this.f699a;
            if (i >= objArr.length) {
                return false;
            }
            objArr[i] = t;
            this.f700b = i + 1;
            return true;
        }

        @Override // android.support.constraint.solver.C0278g.AbstractC0279a
        /* renamed from: a */
        public void mo71973a(T[] tArr, int i) {
            if (i > tArr.length) {
                i = tArr.length;
            }
            for (int i2 = 0; i2 < i; i2++) {
                T t = tArr[i2];
                int i3 = this.f700b;
                Object[] objArr = this.f699a;
                if (i3 < objArr.length) {
                    objArr[i3] = t;
                    this.f700b = i3 + 1;
                }
            }
        }

        /* renamed from: b */
        private boolean m71972b(T t) {
            for (int i = 0; i < this.f700b; i++) {
                if (this.f699a[i] == t) {
                    return true;
                }
            }
            return false;
        }
    }
}
