package tencent.p465o7;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Objects;
import java.util.RandomAccess;
import tencent.p583s1.outline;

/* compiled from: com.google.android.gms:play-services-measurement-base@@20.1.2 */
/* renamed from: tencent.o7.e7 */
/* loaded from: classes.dex */
public final class C3734e7 extends AbstractC3853m6 implements RandomAccess, AbstractC4047z7, AbstractC3706c9 {

    /* renamed from: d */
    public static final C3734e7 f15625d;

    /* renamed from: b */
    public double[] f15626b;

    /* renamed from: c */
    public int f15627c;

    static {
        C3734e7 e7Var = new C3734e7(new double[0], 0);
        f15625d = e7Var;
        e7Var.f15883a = false;
    }

    public C3734e7() {
        this.f15626b = new double[10];
        this.f15627c = 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        int i2;
        double doubleValue = ((Double) obj).doubleValue();
        m5855f();
        if (i < 0 || i > (i2 = this.f15627c)) {
            throw new IndexOutOfBoundsException(m6275h(i));
        }
        double[] dArr = this.f15626b;
        if (i2 < dArr.length) {
            System.arraycopy(dArr, i, dArr, i + 1, i2 - i);
        } else {
            double[] dArr2 = new double[((i2 * 3) / 2) + 1];
            System.arraycopy(dArr, 0, dArr2, 0, i);
            System.arraycopy(this.f15626b, i, dArr2, i + 1, this.f15627c - i);
            this.f15626b = dArr2;
        }
        this.f15626b[i] = doubleValue;
        this.f15627c++;
        ((AbstractList) this).modCount++;
    }

    @Override // tencent.p465o7.AbstractC3853m6, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        m5855f();
        Charset charset = C3675a8.f15512a;
        Objects.requireNonNull(collection);
        if (!(collection instanceof C3734e7)) {
            return super.addAll(collection);
        }
        C3734e7 e7Var = (C3734e7) collection;
        int i = e7Var.f15627c;
        if (i == 0) {
            return false;
        }
        int i2 = this.f15627c;
        if (Integer.MAX_VALUE - i2 >= i) {
            int i3 = i2 + i;
            double[] dArr = this.f15626b;
            if (i3 > dArr.length) {
                this.f15626b = Arrays.copyOf(dArr, i3);
            }
            System.arraycopy(e7Var.f15626b, 0, this.f15626b, this.f15627c, e7Var.f15627c);
            this.f15627c = i3;
            ((AbstractList) this).modCount++;
            return true;
        }
        throw new OutOfMemoryError();
    }

    @Override // tencent.p465o7.AbstractC4047z7
    /* renamed from: c */
    public final /* bridge */ /* synthetic */ AbstractC4047z7 mo5463c(int i) {
        if (i >= this.f15627c) {
            return new C3734e7(Arrays.copyOf(this.f15626b, i), this.f15627c);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // tencent.p465o7.AbstractC3853m6, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3734e7)) {
            return super.equals(obj);
        }
        C3734e7 e7Var = (C3734e7) obj;
        if (this.f15627c != e7Var.f15627c) {
            return false;
        }
        double[] dArr = e7Var.f15626b;
        for (int i = 0; i < this.f15627c; i++) {
            if (Double.doubleToLongBits(this.f15626b[i]) != Double.doubleToLongBits(dArr[i])) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: g */
    public final void m6276g(double d) {
        m5855f();
        int i = this.f15627c;
        double[] dArr = this.f15626b;
        if (i == dArr.length) {
            double[] dArr2 = new double[((i * 3) / 2) + 1];
            System.arraycopy(dArr, 0, dArr2, 0, i);
            this.f15626b = dArr2;
        }
        double[] dArr3 = this.f15626b;
        int i2 = this.f15627c;
        this.f15627c = i2 + 1;
        dArr3[i2] = d;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        m6274i(i);
        return Double.valueOf(this.f15626b[i]);
    }

    /* renamed from: h */
    public final String m6275h(int i) {
        return outline.m3590z("Index:", i, ", Size:", this.f15627c);
    }

    @Override // tencent.p465o7.AbstractC3853m6, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i = 1;
        for (int i2 = 0; i2 < this.f15627c; i2++) {
            i = (i * 31) + C3675a8.m6400b(Double.doubleToLongBits(this.f15626b[i2]));
        }
        return i;
    }

    /* renamed from: i */
    public final void m6274i(int i) {
        if (i < 0 || i >= this.f15627c) {
            throw new IndexOutOfBoundsException(m6275h(i));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Double)) {
            return -1;
        }
        double doubleValue = ((Double) obj).doubleValue();
        int i = this.f15627c;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.f15626b[i2] == doubleValue) {
                return i2;
            }
        }
        return -1;
    }

    @Override // tencent.p465o7.AbstractC3853m6, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i) {
        int i2;
        m5855f();
        m6274i(i);
        double[] dArr = this.f15626b;
        double d = dArr[i];
        if (i < this.f15627c - 1) {
            System.arraycopy(dArr, i + 1, dArr, i, (i2 - i) - 1);
        }
        this.f15627c--;
        ((AbstractList) this).modCount++;
        return Double.valueOf(d);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        m5855f();
        if (i2 >= i) {
            double[] dArr = this.f15626b;
            System.arraycopy(dArr, i2, dArr, i, this.f15627c - i2);
            this.f15627c -= i2 - i;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i, Object obj) {
        double doubleValue = ((Double) obj).doubleValue();
        m5855f();
        m6274i(i);
        double[] dArr = this.f15626b;
        double d = dArr[i];
        dArr[i] = doubleValue;
        return Double.valueOf(d);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f15627c;
    }

    public C3734e7(double[] dArr, int i) {
        this.f15626b = dArr;
        this.f15627c = i;
    }

    @Override // tencent.p465o7.AbstractC3853m6, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        m6276g(((Double) obj).doubleValue());
        return true;
    }
}
