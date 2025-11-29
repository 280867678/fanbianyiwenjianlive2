package a.h.i;

/* loaded from: classes.dex */
public class c<T> {

    /* renamed from: a  reason: collision with root package name */
    public final Object[] f888a;

    /* renamed from: b  reason: collision with root package name */
    public int f889b;

    public c(int i) {
        if (i > 0) {
            this.f888a = new Object[i];
            return;
        }
        throw new IllegalArgumentException("The max pool size must be > 0");
    }

    public T a() {
        int i = this.f889b;
        if (i <= 0) {
            return null;
        }
        int i2 = i - 1;
        Object[] objArr = this.f888a;
        T t = (T) objArr[i2];
        objArr[i2] = null;
        this.f889b = i - 1;
        return t;
    }

    public boolean b(T t) {
        int i;
        boolean z;
        int i2 = 0;
        while (true) {
            i = this.f889b;
            if (i2 >= i) {
                z = false;
                break;
            } else if (this.f888a[i2] == t) {
                z = true;
                break;
            } else {
                i2++;
            }
        }
        if (!z) {
            Object[] objArr = this.f888a;
            if (i >= objArr.length) {
                return false;
            }
            objArr[i] = t;
            this.f889b = i + 1;
            return true;
        }
        throw new IllegalStateException("Already in the pool!");
    }
}
