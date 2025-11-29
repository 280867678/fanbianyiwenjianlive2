package tencent.p736x;

/* compiled from: Pools.java */
/* renamed from: tencent.x.e */
/* loaded from: classes.dex */
public class C6320e<T> {

    /* renamed from: a */
    public final Object[] f24048a;

    /* renamed from: b */
    public int f24049b;

    public C6320e(int i) {
        if (i > 0) {
            this.f24048a = new Object[i];
            return;
        }
        throw new IllegalArgumentException("The max pool size must be > 0");
    }

    /* renamed from: a */
    public T m1671a() {
        int i = this.f24049b;
        if (i <= 0) {
            return null;
        }
        int i2 = i - 1;
        Object[] objArr = this.f24048a;
        T t = (T) objArr[i2];
        objArr[i2] = null;
        this.f24049b = i - 1;
        return t;
    }

    /* renamed from: b */
    public boolean m1670b(T t) {
        int i = this.f24049b;
        Object[] objArr = this.f24048a;
        if (i >= objArr.length) {
            return false;
        }
        objArr[i] = t;
        this.f24049b = i + 1;
        return true;
    }
}
