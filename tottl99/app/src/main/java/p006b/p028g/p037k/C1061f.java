package p006b.p028g.p037k;

/* renamed from: b.g.k.f */
/* loaded from: classes.dex */
public class C1061f<T> implements AbstractC1060e<T> {

    /* renamed from: a */
    private final Object[] f5636a;

    /* renamed from: b */
    private int f5637b;

    public C1061f(int i) {
        if (i > 0) {
            this.f5636a = new Object[i];
            return;
        }
        throw new IllegalArgumentException("The max pool size must be > 0");
    }

    /* renamed from: c */
    private boolean m5958c(T t) {
        for (int i = 0; i < this.f5637b; i++) {
            if (this.f5636a[i] == t) {
                return true;
            }
        }
        return false;
    }

    @Override // p006b.p028g.p037k.AbstractC1060e
    /* renamed from: a */
    public boolean mo5914a(T t) {
        if (!m5958c(t)) {
            int i = this.f5637b;
            Object[] objArr = this.f5636a;
            if (i >= objArr.length) {
                return false;
            }
            objArr[i] = t;
            this.f5637b = i + 1;
            return true;
        }
        throw new IllegalStateException("Already in the pool!");
    }

    @Override // p006b.p028g.p037k.AbstractC1060e
    /* renamed from: b */
    public T mo5915b() {
        int i = this.f5637b;
        if (i > 0) {
            int i2 = i - 1;
            Object[] objArr = this.f5636a;
            T t = (T) objArr[i2];
            objArr[i2] = null;
            this.f5637b = i - 1;
            return t;
        }
        return null;
    }
}
