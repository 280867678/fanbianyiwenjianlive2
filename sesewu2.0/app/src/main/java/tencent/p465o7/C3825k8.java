package tencent.p465o7;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Objects;
import java.util.RandomAccess;
import tencent.p583s1.outline;

/* compiled from: com.google.android.gms:play-services-measurement-base@@20.1.2 */
/* renamed from: tencent.o7.k8 */
/* loaded from: classes.dex */
public final class C3825k8 extends AbstractC3853m6 implements RandomAccess, AbstractC4033y7, AbstractC3706c9 {

    /* renamed from: d */
    public static final C3825k8 f15748d;

    /* renamed from: b */
    public long[] f15749b;

    /* renamed from: c */
    public int f15750c;

    static {
        C3825k8 k8Var = new C3825k8(new long[0], 0);
        f15748d = k8Var;
        k8Var.f15883a = false;
    }

    public C3825k8() {
        this.f15749b = new long[10];
        this.f15750c = 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        int i2;
        long longValue = ((Long) obj).longValue();
        m5855f();
        if (i < 0 || i > (i2 = this.f15750c)) {
            throw new IndexOutOfBoundsException(m6082j(i));
        }
        long[] jArr = this.f15749b;
        if (i2 < jArr.length) {
            System.arraycopy(jArr, i, jArr, i + 1, i2 - i);
        } else {
            long[] jArr2 = new long[((i2 * 3) / 2) + 1];
            System.arraycopy(jArr, 0, jArr2, 0, i);
            System.arraycopy(this.f15749b, i, jArr2, i + 1, this.f15750c - i);
            this.f15749b = jArr2;
        }
        this.f15749b[i] = longValue;
        this.f15750c++;
        ((AbstractList) this).modCount++;
    }

    @Override // tencent.p465o7.AbstractC3853m6, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        m5855f();
        Charset charset = C3675a8.f15512a;
        Objects.requireNonNull(collection);
        if (!(collection instanceof C3825k8)) {
            return super.addAll(collection);
        }
        C3825k8 k8Var = (C3825k8) collection;
        int i = k8Var.f15750c;
        if (i == 0) {
            return false;
        }
        int i2 = this.f15750c;
        if (Integer.MAX_VALUE - i2 >= i) {
            int i3 = i2 + i;
            long[] jArr = this.f15749b;
            if (i3 > jArr.length) {
                this.f15749b = Arrays.copyOf(jArr, i3);
            }
            System.arraycopy(k8Var.f15749b, 0, this.f15749b, this.f15750c, k8Var.f15750c);
            this.f15750c = i3;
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
        if (!(obj instanceof C3825k8)) {
            return super.equals(obj);
        }
        C3825k8 k8Var = (C3825k8) obj;
        if (this.f15750c != k8Var.f15750c) {
            return false;
        }
        long[] jArr = k8Var.f15749b;
        for (int i = 0; i < this.f15750c; i++) {
            if (this.f15749b[i] != jArr[i]) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: g */
    public final long m6085g(int i) {
        m6081l(i);
        return this.f15749b[i];
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        m6081l(i);
        return Long.valueOf(this.f15749b[i]);
    }

    /* renamed from: h */
    public final AbstractC4033y7 mo5463c(int i) {
        if (i >= this.f15750c) {
            return new C3825k8(Arrays.copyOf(this.f15749b, i), this.f15750c);
        }
        throw new IllegalArgumentException();
    }

    @Override // tencent.p465o7.AbstractC3853m6, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i = 1;
        for (int i2 = 0; i2 < this.f15750c; i2++) {
            i = (i * 31) + C3675a8.m6400b(this.f15749b[i2]);
        }
        return i;
    }

    /* renamed from: i */
    public final void m6083i(long j) {
        m5855f();
        int i = this.f15750c;
        long[] jArr = this.f15749b;
        if (i == jArr.length) {
            long[] jArr2 = new long[((i * 3) / 2) + 1];
            System.arraycopy(jArr, 0, jArr2, 0, i);
            this.f15749b = jArr2;
        }
        long[] jArr3 = this.f15749b;
        int i2 = this.f15750c;
        this.f15750c = i2 + 1;
        jArr3[i2] = j;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Long)) {
            return -1;
        }
        long longValue = ((Long) obj).longValue();
        int i = this.f15750c;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.f15749b[i2] == longValue) {
                return i2;
            }
        }
        return -1;
    }

    /* renamed from: j */
    public final String m6082j(int i) {
        return outline.m3590z("Index:", i, ", Size:", this.f15750c);
    }

    /* renamed from: l */
    public final void m6081l(int i) {
        if (i < 0 || i >= this.f15750c) {
            throw new IndexOutOfBoundsException(m6082j(i));
        }
    }

    @Override // tencent.p465o7.AbstractC3853m6, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i) {
        int i2;
        m5855f();
        m6081l(i);
        long[] jArr = this.f15749b;
        long j = jArr[i];
        if (i < this.f15750c - 1) {
            System.arraycopy(jArr, i + 1, jArr, i, (i2 - i) - 1);
        }
        this.f15750c--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(j);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        m5855f();
        if (i2 >= i) {
            long[] jArr = this.f15749b;
            System.arraycopy(jArr, i2, jArr, i, this.f15750c - i2);
            this.f15750c -= i2 - i;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i, Object obj) {
        long longValue = ((Long) obj).longValue();
        m5855f();
        m6081l(i);
        long[] jArr = this.f15749b;
        long j = jArr[i];
        jArr[i] = longValue;
        return Long.valueOf(j);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f15750c;
    }

    public C3825k8(long[] jArr, int i) {
        this.f15749b = jArr;
        this.f15750c = i;
    }

    @Override // tencent.p465o7.AbstractC3853m6, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        m6083i(((Long) obj).longValue());
        return true;
    }
}
