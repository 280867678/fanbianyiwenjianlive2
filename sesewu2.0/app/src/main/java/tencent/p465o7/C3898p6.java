package tencent.p465o7;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Objects;
import java.util.RandomAccess;
import tencent.p583s1.outline;

/* compiled from: com.google.android.gms:play-services-measurement-base@@20.1.2 */
/* renamed from: tencent.o7.p6 */
/* loaded from: classes.dex */
public final class C3898p6 extends AbstractC3853m6 implements RandomAccess, AbstractC4047z7, AbstractC3706c9 {

    /* renamed from: d */
    public static final C3898p6 f16005d;

    /* renamed from: b */
    public boolean[] f16006b;

    /* renamed from: c */
    public int f16007c;

    static {
        C3898p6 p6Var = new C3898p6(new boolean[0], 0);
        f16005d = p6Var;
        p6Var.f15883a = false;
    }

    public C3898p6() {
        this.f16006b = new boolean[10];
        this.f16007c = 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        int i2;
        boolean booleanValue = ((Boolean) obj).booleanValue();
        m5855f();
        if (i < 0 || i > (i2 = this.f16007c)) {
            throw new IndexOutOfBoundsException(m5809h(i));
        }
        boolean[] zArr = this.f16006b;
        if (i2 < zArr.length) {
            System.arraycopy(zArr, i, zArr, i + 1, i2 - i);
        } else {
            boolean[] zArr2 = new boolean[((i2 * 3) / 2) + 1];
            System.arraycopy(zArr, 0, zArr2, 0, i);
            System.arraycopy(this.f16006b, i, zArr2, i + 1, this.f16007c - i);
            this.f16006b = zArr2;
        }
        this.f16006b[i] = booleanValue;
        this.f16007c++;
        ((AbstractList) this).modCount++;
    }

    @Override // tencent.p465o7.AbstractC3853m6, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        m5855f();
        Charset charset = C3675a8.f15512a;
        Objects.requireNonNull(collection);
        if (!(collection instanceof C3898p6)) {
            return super.addAll(collection);
        }
        C3898p6 p6Var = (C3898p6) collection;
        int i = p6Var.f16007c;
        if (i == 0) {
            return false;
        }
        int i2 = this.f16007c;
        if (Integer.MAX_VALUE - i2 >= i) {
            int i3 = i2 + i;
            boolean[] zArr = this.f16006b;
            if (i3 > zArr.length) {
                this.f16006b = Arrays.copyOf(zArr, i3);
            }
            System.arraycopy(p6Var.f16006b, 0, this.f16006b, this.f16007c, p6Var.f16007c);
            this.f16007c = i3;
            ((AbstractList) this).modCount++;
            return true;
        }
        throw new OutOfMemoryError();
    }

    @Override // tencent.p465o7.AbstractC4047z7
    /* renamed from: c */
    public final /* bridge */ /* synthetic */ AbstractC4047z7 mo5463c(int i) {
        if (i >= this.f16007c) {
            return new C3898p6(Arrays.copyOf(this.f16006b, i), this.f16007c);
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
        if (!(obj instanceof C3898p6)) {
            return super.equals(obj);
        }
        C3898p6 p6Var = (C3898p6) obj;
        if (this.f16007c != p6Var.f16007c) {
            return false;
        }
        boolean[] zArr = p6Var.f16006b;
        for (int i = 0; i < this.f16007c; i++) {
            if (this.f16006b[i] != zArr[i]) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: g */
    public final void m5810g(boolean z) {
        m5855f();
        int i = this.f16007c;
        boolean[] zArr = this.f16006b;
        if (i == zArr.length) {
            boolean[] zArr2 = new boolean[((i * 3) / 2) + 1];
            System.arraycopy(zArr, 0, zArr2, 0, i);
            this.f16006b = zArr2;
        }
        boolean[] zArr3 = this.f16006b;
        int i2 = this.f16007c;
        this.f16007c = i2 + 1;
        zArr3[i2] = z;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        m5808i(i);
        return Boolean.valueOf(this.f16006b[i]);
    }

    /* renamed from: h */
    public final String m5809h(int i) {
        return outline.m3590z("Index:", i, ", Size:", this.f16007c);
    }

    @Override // tencent.p465o7.AbstractC3853m6, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i = 1;
        for (int i2 = 0; i2 < this.f16007c; i2++) {
            i = (i * 31) + C3675a8.m6401a(this.f16006b[i2]);
        }
        return i;
    }

    /* renamed from: i */
    public final void m5808i(int i) {
        if (i < 0 || i >= this.f16007c) {
            throw new IndexOutOfBoundsException(m5809h(i));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Boolean)) {
            return -1;
        }
        boolean booleanValue = ((Boolean) obj).booleanValue();
        int i = this.f16007c;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.f16006b[i2] == booleanValue) {
                return i2;
            }
        }
        return -1;
    }

    @Override // tencent.p465o7.AbstractC3853m6, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i) {
        int i2;
        m5855f();
        m5808i(i);
        boolean[] zArr = this.f16006b;
        boolean z = zArr[i];
        if (i < this.f16007c - 1) {
            System.arraycopy(zArr, i + 1, zArr, i, (i2 - i) - 1);
        }
        this.f16007c--;
        ((AbstractList) this).modCount++;
        return Boolean.valueOf(z);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        m5855f();
        if (i2 >= i) {
            boolean[] zArr = this.f16006b;
            System.arraycopy(zArr, i2, zArr, i, this.f16007c - i2);
            this.f16007c -= i2 - i;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i, Object obj) {
        boolean booleanValue = ((Boolean) obj).booleanValue();
        m5855f();
        m5808i(i);
        boolean[] zArr = this.f16006b;
        boolean z = zArr[i];
        zArr[i] = booleanValue;
        return Boolean.valueOf(z);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f16007c;
    }

    public C3898p6(boolean[] zArr, int i) {
        this.f16006b = zArr;
        this.f16007c = i;
    }

    @Override // tencent.p465o7.AbstractC3853m6, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        m5810g(((Boolean) obj).booleanValue());
        return true;
    }
}
