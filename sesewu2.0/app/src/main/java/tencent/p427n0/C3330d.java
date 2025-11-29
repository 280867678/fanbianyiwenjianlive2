package tencent.p427n0;

/* compiled from: Pools.java */
/* renamed from: tencent.n0.d */
/* loaded from: classes.dex */
public class C3330d<T> implements Pools<T> {

    /* renamed from: a */
    public final Object[] f14143a;

    /* renamed from: b */
    public int f14144b;

    public C3330d(int i) {
        if (i > 0) {
            this.f14143a = new Object[i];
            return;
        }
        throw new IllegalArgumentException("The max pool size must be > 0");
    }

    @Override // tencent.p427n0.Pools
    /* renamed from: a */
    public boolean mo6911a(T t) {
        int i;
        boolean z;
        int i2 = 0;
        while (true) {
            i = this.f14144b;
            if (i2 >= i) {
                z = false;
                break;
            } else if (this.f14143a[i2] == t) {
                z = true;
                break;
            } else {
                i2++;
            }
        }
        if (!z) {
            Object[] objArr = this.f14143a;
            if (i >= objArr.length) {
                return false;
            }
            objArr[i] = t;
            this.f14144b = i + 1;
            return true;
        }
        throw new IllegalStateException("Already in the pool!");
    }

    @Override // tencent.p427n0.Pools
    /* renamed from: b */
    public T mo6910b() {
        int i = this.f14144b;
        if (i <= 0) {
            return null;
        }
        int i2 = i - 1;
        Object[] objArr = this.f14143a;
        T t = (T) objArr[i2];
        objArr[i2] = null;
        this.f14144b = i - 1;
        return t;
    }
}
