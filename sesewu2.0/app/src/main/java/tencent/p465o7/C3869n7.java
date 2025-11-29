package tencent.p465o7;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Objects;
import java.util.RandomAccess;
import tencent.p583s1.outline;

/* compiled from: com.google.android.gms:play-services-measurement-base@@20.1.2 */
/* renamed from: tencent.o7.n7 */
/* loaded from: classes.dex */
public final class C3869n7 extends AbstractC3853m6 implements RandomAccess, AbstractC4047z7, AbstractC3706c9 {

    /* renamed from: d */
    public static final C3869n7 f15949d;

    /* renamed from: b */
    public float[] f15950b;

    /* renamed from: c */
    public int f15951c;

    static {
        C3869n7 n7Var = new C3869n7(new float[0], 0);
        f15949d = n7Var;
        n7Var.f15883a = false;
    }

    public C3869n7() {
        this.f15950b = new float[10];
        this.f15951c = 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        int i2;
        float floatValue = ((Float) obj).floatValue();
        m5855f();
        if (i < 0 || i > (i2 = this.f15951c)) {
            throw new IndexOutOfBoundsException(m5831h(i));
        }
        float[] fArr = this.f15950b;
        if (i2 < fArr.length) {
            System.arraycopy(fArr, i, fArr, i + 1, i2 - i);
        } else {
            float[] fArr2 = new float[((i2 * 3) / 2) + 1];
            System.arraycopy(fArr, 0, fArr2, 0, i);
            System.arraycopy(this.f15950b, i, fArr2, i + 1, this.f15951c - i);
            this.f15950b = fArr2;
        }
        this.f15950b[i] = floatValue;
        this.f15951c++;
        ((AbstractList) this).modCount++;
    }

    @Override // tencent.p465o7.AbstractC3853m6, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        m5855f();
        Charset charset = C3675a8.f15512a;
        Objects.requireNonNull(collection);
        if (!(collection instanceof C3869n7)) {
            return super.addAll(collection);
        }
        C3869n7 n7Var = (C3869n7) collection;
        int i = n7Var.f15951c;
        if (i == 0) {
            return false;
        }
        int i2 = this.f15951c;
        if (Integer.MAX_VALUE - i2 >= i) {
            int i3 = i2 + i;
            float[] fArr = this.f15950b;
            if (i3 > fArr.length) {
                this.f15950b = Arrays.copyOf(fArr, i3);
            }
            System.arraycopy(n7Var.f15950b, 0, this.f15950b, this.f15951c, n7Var.f15951c);
            this.f15951c = i3;
            ((AbstractList) this).modCount++;
            return true;
        }
        throw new OutOfMemoryError();
    }

    @Override // tencent.p465o7.AbstractC4047z7
    /* renamed from: c */
    public final /* bridge */ /* synthetic */ AbstractC4047z7 mo5463c(int i) {
        if (i >= this.f15951c) {
            return new C3869n7(Arrays.copyOf(this.f15950b, i), this.f15951c);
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
        if (!(obj instanceof C3869n7)) {
            return super.equals(obj);
        }
        C3869n7 n7Var = (C3869n7) obj;
        if (this.f15951c != n7Var.f15951c) {
            return false;
        }
        float[] fArr = n7Var.f15950b;
        for (int i = 0; i < this.f15951c; i++) {
            if (Float.floatToIntBits(this.f15950b[i]) != Float.floatToIntBits(fArr[i])) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: g */
    public final void m5832g(float f) {
        m5855f();
        int i = this.f15951c;
        float[] fArr = this.f15950b;
        if (i == fArr.length) {
            float[] fArr2 = new float[((i * 3) / 2) + 1];
            System.arraycopy(fArr, 0, fArr2, 0, i);
            this.f15950b = fArr2;
        }
        float[] fArr3 = this.f15950b;
        int i2 = this.f15951c;
        this.f15951c = i2 + 1;
        fArr3[i2] = f;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        m5830i(i);
        return Float.valueOf(this.f15950b[i]);
    }

    /* renamed from: h */
    public final String m5831h(int i) {
        return outline.m3590z("Index:", i, ", Size:", this.f15951c);
    }

    @Override // tencent.p465o7.AbstractC3853m6, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i = 1;
        for (int i2 = 0; i2 < this.f15951c; i2++) {
            i = (i * 31) + Float.floatToIntBits(this.f15950b[i2]);
        }
        return i;
    }

    /* renamed from: i */
    public final void m5830i(int i) {
        if (i < 0 || i >= this.f15951c) {
            throw new IndexOutOfBoundsException(m5831h(i));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Float)) {
            return -1;
        }
        float floatValue = ((Float) obj).floatValue();
        int i = this.f15951c;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.f15950b[i2] == floatValue) {
                return i2;
            }
        }
        return -1;
    }

    @Override // tencent.p465o7.AbstractC3853m6, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i) {
        int i2;
        m5855f();
        m5830i(i);
        float[] fArr = this.f15950b;
        float f = fArr[i];
        if (i < this.f15951c - 1) {
            System.arraycopy(fArr, i + 1, fArr, i, (i2 - i) - 1);
        }
        this.f15951c--;
        ((AbstractList) this).modCount++;
        return Float.valueOf(f);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        m5855f();
        if (i2 >= i) {
            float[] fArr = this.f15950b;
            System.arraycopy(fArr, i2, fArr, i, this.f15951c - i2);
            this.f15951c -= i2 - i;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i, Object obj) {
        float floatValue = ((Float) obj).floatValue();
        m5855f();
        m5830i(i);
        float[] fArr = this.f15950b;
        float f = fArr[i];
        fArr[i] = floatValue;
        return Float.valueOf(f);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f15951c;
    }

    public C3869n7(float[] fArr, int i) {
        this.f15950b = fArr;
        this.f15951c = i;
    }

    @Override // tencent.p465o7.AbstractC3853m6, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        m5832g(((Float) obj).floatValue());
        return true;
    }
}
