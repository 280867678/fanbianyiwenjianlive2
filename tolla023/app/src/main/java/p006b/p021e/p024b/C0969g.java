package p006b.p021e.p024b;

/* renamed from: b.e.b.g */
/* loaded from: classes.dex */
class C0969g<T> implements AbstractC0968f<T> {

    /* renamed from: a */
    private final Object[] f5042a;

    /* renamed from: b */
    private int f5043b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C0969g(int i) {
        if (i > 0) {
            this.f5042a = new Object[i];
            return;
        }
        throw new IllegalArgumentException("The max pool size must be > 0");
    }

    @Override // p006b.p021e.p024b.AbstractC0968f
    /* renamed from: a */
    public boolean mo23455a(T t) {
        int i = this.f5043b;
        Object[] objArr = this.f5042a;
        if (i < objArr.length) {
            objArr[i] = t;
            this.f5043b = i + 1;
            return true;
        }
        return false;
    }

    @Override // p006b.p021e.p024b.AbstractC0968f
    /* renamed from: b */
    public T mo23454b() {
        int i = this.f5043b;
        if (i > 0) {
            int i2 = i - 1;
            Object[] objArr = this.f5042a;
            T t = (T) objArr[i2];
            objArr[i2] = null;
            this.f5043b = i - 1;
            return t;
        }
        return null;
    }

    @Override // p006b.p021e.p024b.AbstractC0968f
    /* renamed from: c */
    public void mo23453c(T[] tArr, int i) {
        if (i > tArr.length) {
            i = tArr.length;
        }
        for (int i2 = 0; i2 < i; i2++) {
            T t = tArr[i2];
            int i3 = this.f5043b;
            Object[] objArr = this.f5042a;
            if (i3 < objArr.length) {
                objArr[i3] = t;
                this.f5043b = i3 + 1;
            }
        }
    }
}
