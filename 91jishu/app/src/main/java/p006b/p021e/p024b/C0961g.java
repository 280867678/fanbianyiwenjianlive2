package p006b.p021e.p024b;

/* renamed from: b.e.b.g */
/* loaded from: classes.dex */
class C0961g<T> implements AbstractC0960f<T> {

    /* renamed from: a */
    private final Object[] f5057a;

    /* renamed from: b */
    private int f5058b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C0961g(int i) {
        if (i > 0) {
            this.f5057a = new Object[i];
            return;
        }
        throw new IllegalArgumentException("The max pool size must be > 0");
    }

    @Override // p006b.p021e.p024b.AbstractC0960f
    /* renamed from: a */
    public boolean mo22410a(T t) {
        int i = this.f5058b;
        Object[] objArr = this.f5057a;
        if (i < objArr.length) {
            objArr[i] = t;
            this.f5058b = i + 1;
            return true;
        }
        return false;
    }

    @Override // p006b.p021e.p024b.AbstractC0960f
    /* renamed from: b */
    public T mo22409b() {
        int i = this.f5058b;
        if (i > 0) {
            int i2 = i - 1;
            Object[] objArr = this.f5057a;
            T t = (T) objArr[i2];
            objArr[i2] = null;
            this.f5058b = i - 1;
            return t;
        }
        return null;
    }

    @Override // p006b.p021e.p024b.AbstractC0960f
    /* renamed from: c */
    public void mo22408c(T[] tArr, int i) {
        if (i > tArr.length) {
            i = tArr.length;
        }
        for (int i2 = 0; i2 < i; i2++) {
            T t = tArr[i2];
            int i3 = this.f5058b;
            Object[] objArr = this.f5057a;
            if (i3 < objArr.length) {
                objArr[i3] = t;
                this.f5058b = i3 + 1;
            }
        }
    }
}
