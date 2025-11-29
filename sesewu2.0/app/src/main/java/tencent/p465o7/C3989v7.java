package tencent.p465o7;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Objects;
import java.util.RandomAccess;
import tencent.p583s1.outline;

/* compiled from: com.google.android.gms:play-services-measurement-base@@20.1.2 */
/* renamed from: tencent.o7.v7 */
/* loaded from: classes.dex */
public final class C3989v7 extends AbstractC3853m6 implements RandomAccess, AbstractC4019x7, AbstractC3706c9 {

    /* renamed from: d */
    public static final C3989v7 f16106d;

    /* renamed from: b */
    public int[] f16107b;

    /* renamed from: c */
    public int f16108c;

    static {
        C3989v7 v7Var = new C3989v7(new int[0], 0);
        f16106d = v7Var;
        v7Var.f15883a = false;
    }

    public C3989v7() {
        this.f16107b = new int[10];
        this.f16108c = 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        int i2;
        int intValue = ((Integer) obj).intValue();
        m5855f();
        if (i < 0 || i > (i2 = this.f16108c)) {
            throw new IndexOutOfBoundsException(m5617j(i));
        }
        int[] iArr = this.f16107b;
        if (i2 < iArr.length) {
            System.arraycopy(iArr, i, iArr, i + 1, i2 - i);
        } else {
            int[] iArr2 = new int[((i2 * 3) / 2) + 1];
            System.arraycopy(iArr, 0, iArr2, 0, i);
            System.arraycopy(this.f16107b, i, iArr2, i + 1, this.f16108c - i);
            this.f16107b = iArr2;
        }
        this.f16107b[i] = intValue;
        this.f16108c++;
        ((AbstractList) this).modCount++;
    }

    @Override // tencent.p465o7.AbstractC3853m6, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        m5855f();
        Charset charset = C3675a8.f15512a;
        Objects.requireNonNull(collection);
        if (!(collection instanceof C3989v7)) {
            return super.addAll(collection);
        }
        C3989v7 v7Var = (C3989v7) collection;
        int i = v7Var.f16108c;
        if (i == 0) {
            return false;
        }
        int i2 = this.f16108c;
        if (Integer.MAX_VALUE - i2 >= i) {
            int i3 = i2 + i;
            int[] iArr = this.f16107b;
            if (i3 > iArr.length) {
                this.f16107b = Arrays.copyOf(iArr, i3);
            }
            System.arraycopy(v7Var.f16107b, 0, this.f16107b, this.f16108c, v7Var.f16108c);
            this.f16108c = i3;
            ((AbstractList) this).modCount++;
            return true;
        }
        throw new OutOfMemoryError();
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
        if (!(obj instanceof C3989v7)) {
            return super.equals(obj);
        }
        C3989v7 v7Var = (C3989v7) obj;
        if (this.f16108c != v7Var.f16108c) {
            return false;
        }
        int[] iArr = v7Var.f16107b;
        for (int i = 0; i < this.f16108c; i++) {
            if (this.f16107b[i] != iArr[i]) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: g */
    public final int m5620g(int i) {
        m5616l(i);
        return this.f16107b[i];
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        m5616l(i);
        return Integer.valueOf(this.f16107b[i]);
    }

    /* renamed from: h */
    public final AbstractC4019x7 mo5463c(int i) {
        if (i >= this.f16108c) {
            return new C3989v7(Arrays.copyOf(this.f16107b, i), this.f16108c);
        }
        throw new IllegalArgumentException();
    }

    @Override // tencent.p465o7.AbstractC3853m6, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i = 1;
        for (int i2 = 0; i2 < this.f16108c; i2++) {
            i = (i * 31) + this.f16107b[i2];
        }
        return i;
    }

    /* renamed from: i */
    public final void m5618i(int i) {
        m5855f();
        int i2 = this.f16108c;
        int[] iArr = this.f16107b;
        if (i2 == iArr.length) {
            int[] iArr2 = new int[((i2 * 3) / 2) + 1];
            System.arraycopy(iArr, 0, iArr2, 0, i2);
            this.f16107b = iArr2;
        }
        int[] iArr3 = this.f16107b;
        int i3 = this.f16108c;
        this.f16108c = i3 + 1;
        iArr3[i3] = i;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int intValue = ((Integer) obj).intValue();
        int i = this.f16108c;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.f16107b[i2] == intValue) {
                return i2;
            }
        }
        return -1;
    }

    /* renamed from: j */
    public final String m5617j(int i) {
        return outline.m3590z("Index:", i, ", Size:", this.f16108c);
    }

    /* renamed from: l */
    public final void m5616l(int i) {
        if (i < 0 || i >= this.f16108c) {
            throw new IndexOutOfBoundsException(m5617j(i));
        }
    }

    @Override // tencent.p465o7.AbstractC3853m6, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i) {
        int i2;
        m5855f();
        m5616l(i);
        int[] iArr = this.f16107b;
        int i3 = iArr[i];
        if (i < this.f16108c - 1) {
            System.arraycopy(iArr, i + 1, iArr, i, (i2 - i) - 1);
        }
        this.f16108c--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i3);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        m5855f();
        if (i2 >= i) {
            int[] iArr = this.f16107b;
            System.arraycopy(iArr, i2, iArr, i, this.f16108c - i2);
            this.f16108c -= i2 - i;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i, Object obj) {
        int intValue = ((Integer) obj).intValue();
        m5855f();
        m5616l(i);
        int[] iArr = this.f16107b;
        int i2 = iArr[i];
        iArr[i] = intValue;
        return Integer.valueOf(i2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f16108c;
    }

    public C3989v7(int[] iArr, int i) {
        this.f16107b = iArr;
        this.f16108c = i;
    }

    @Override // tencent.p465o7.AbstractC3853m6, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        m5618i(((Integer) obj).intValue());
        return true;
    }
}
