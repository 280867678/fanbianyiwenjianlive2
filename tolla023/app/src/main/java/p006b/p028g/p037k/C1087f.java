package p006b.p028g.p037k;

/* renamed from: b.g.k.f */
/* loaded from: classes.dex */
public class C1087f<T> implements AbstractC1086e<T> {

    /* renamed from: a */
    private final Object[] f5627a;

    /* renamed from: b */
    private int f5628b;

    public C1087f(int i) {
        if (i > 0) {
            this.f5627a = new Object[i];
            return;
        }
        throw new IllegalArgumentException("The max pool size must be > 0");
    }

    /* renamed from: c */
    private boolean m22899c(T t) {
        for (int i = 0; i < this.f5628b; i++) {
            if (this.f5627a[i] == t) {
                return true;
            }
        }
        return false;
    }

    @Override // p006b.p028g.p037k.AbstractC1086e
    /* renamed from: a */
    public boolean mo13839a(T t) {
        if (!m22899c(t)) {
            int i = this.f5628b;
            Object[] objArr = this.f5627a;
            if (i >= objArr.length) {
                return false;
            }
            objArr[i] = t;
            this.f5628b = i + 1;
            return true;
        }
        throw new IllegalStateException("Already in the pool!");
    }

    @Override // p006b.p028g.p037k.AbstractC1086e
    /* renamed from: b */
    public T mo13838b() {
        int i = this.f5628b;
        if (i > 0) {
            int i2 = i - 1;
            Object[] objArr = this.f5627a;
            T t = (T) objArr[i2];
            objArr[i2] = null;
            this.f5628b = i - 1;
            return t;
        }
        return null;
    }
}
