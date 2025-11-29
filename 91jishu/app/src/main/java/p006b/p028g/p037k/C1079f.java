package p006b.p028g.p037k;

/* renamed from: b.g.k.f */
/* loaded from: classes.dex */
public class C1079f<T> implements AbstractC1078e<T> {

    /* renamed from: a */
    private final Object[] f5642a;

    /* renamed from: b */
    private int f5643b;

    public C1079f(int i) {
        if (i > 0) {
            this.f5642a = new Object[i];
            return;
        }
        throw new IllegalArgumentException("The max pool size must be > 0");
    }

    /* renamed from: c */
    private boolean m21854c(T t) {
        for (int i = 0; i < this.f5643b; i++) {
            if (this.f5642a[i] == t) {
                return true;
            }
        }
        return false;
    }

    @Override // p006b.p028g.p037k.AbstractC1078e
    /* renamed from: a */
    public boolean mo12928a(T t) {
        if (!m21854c(t)) {
            int i = this.f5643b;
            Object[] objArr = this.f5642a;
            if (i >= objArr.length) {
                return false;
            }
            objArr[i] = t;
            this.f5643b = i + 1;
            return true;
        }
        throw new IllegalStateException("Already in the pool!");
    }

    @Override // p006b.p028g.p037k.AbstractC1078e
    /* renamed from: b */
    public T mo12927b() {
        int i = this.f5643b;
        if (i > 0) {
            int i2 = i - 1;
            Object[] objArr = this.f5642a;
            T t = (T) objArr[i2];
            objArr[i2] = null;
            this.f5643b = i - 1;
            return t;
        }
        return null;
    }
}
