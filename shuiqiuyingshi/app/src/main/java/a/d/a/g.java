package a.d.a;

/* compiled from: Pools.java */
/* loaded from: classes.dex */
public class g<T> {

    /* renamed from: a  reason: collision with root package name */
    public final Object[] f799a;

    /* renamed from: b  reason: collision with root package name */
    public int f800b;

    public g(int i) {
        if (i > 0) {
            this.f799a = new Object[i];
            return;
        }
        throw new IllegalArgumentException("The max pool size must be > 0");
    }

    public T a() {
        int i = this.f800b;
        if (i > 0) {
            int i2 = i - 1;
            Object[] objArr = this.f799a;
            T t = (T) objArr[i2];
            objArr[i2] = null;
            this.f800b = i - 1;
            return t;
        }
        return null;
    }

    public boolean a(T t) {
        int i = this.f800b;
        Object[] objArr = this.f799a;
        if (i < objArr.length) {
            objArr[i] = t;
            this.f800b = i + 1;
            return true;
        }
        return false;
    }

    public void a(T[] tArr, int i) {
        if (i > tArr.length) {
            i = tArr.length;
        }
        for (int i2 = 0; i2 < i; i2++) {
            T t = tArr[i2];
            int i3 = this.f800b;
            Object[] objArr = this.f799a;
            if (i3 < objArr.length) {
                objArr[i3] = t;
                this.f800b = i3 + 1;
            }
        }
    }
}
