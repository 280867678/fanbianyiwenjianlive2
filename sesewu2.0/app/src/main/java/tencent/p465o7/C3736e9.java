package tencent.p465o7;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;
import tencent.p583s1.outline;

/* compiled from: com.google.android.gms:play-services-measurement-base@@20.1.2 */
/* renamed from: tencent.o7.e9 */
/* loaded from: classes.dex */
public final class C3736e9 extends AbstractC3853m6 implements RandomAccess {

    /* renamed from: d */
    public static final C3736e9 f15630d;

    /* renamed from: b */
    public Object[] f15631b;

    /* renamed from: c */
    public int f15632c;

    static {
        C3736e9 e9Var = new C3736e9(new Object[0], 0);
        f15630d = e9Var;
        e9Var.f15883a = false;
    }

    public C3736e9(Object[] objArr, int i) {
        this.f15631b = objArr;
        this.f15632c = i;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        int i2;
        m5855f();
        if (i < 0 || i > (i2 = this.f15632c)) {
            throw new IndexOutOfBoundsException(m6270g(i));
        }
        Object[] objArr = this.f15631b;
        if (i2 < objArr.length) {
            System.arraycopy(objArr, i, objArr, i + 1, i2 - i);
        } else {
            Object[] objArr2 = new Object[((i2 * 3) / 2) + 1];
            System.arraycopy(objArr, 0, objArr2, 0, i);
            System.arraycopy(this.f15631b, i, objArr2, i + 1, this.f15632c - i);
            this.f15631b = objArr2;
        }
        this.f15631b[i] = obj;
        this.f15632c++;
        ((AbstractList) this).modCount++;
    }

    @Override // tencent.p465o7.AbstractC4047z7
    /* renamed from: c */
    public final /* bridge */ /* synthetic */ AbstractC4047z7 mo5463c(int i) {
        if (i >= this.f15632c) {
            return new C3736e9(Arrays.copyOf(this.f15631b, i), this.f15632c);
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: g */
    public final String m6270g(int i) {
        return outline.m3590z("Index:", i, ", Size:", this.f15632c);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        m6269h(i);
        return this.f15631b[i];
    }

    /* renamed from: h */
    public final void m6269h(int i) {
        if (i < 0 || i >= this.f15632c) {
            throw new IndexOutOfBoundsException(m6270g(i));
        }
    }

    @Override // tencent.p465o7.AbstractC3853m6, java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        int i2;
        m5855f();
        m6269h(i);
        Object[] objArr = this.f15631b;
        Object obj = objArr[i];
        if (i < this.f15632c - 1) {
            System.arraycopy(objArr, i + 1, objArr, i, (i2 - i) - 1);
        }
        this.f15632c--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        m5855f();
        m6269h(i);
        Object[] objArr = this.f15631b;
        Object obj2 = objArr[i];
        objArr[i] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f15632c;
    }

    @Override // tencent.p465o7.AbstractC3853m6, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        m5855f();
        int i = this.f15632c;
        Object[] objArr = this.f15631b;
        if (i == objArr.length) {
            this.f15631b = Arrays.copyOf(objArr, ((i * 3) / 2) + 1);
        }
        Object[] objArr2 = this.f15631b;
        int i2 = this.f15632c;
        this.f15632c = i2 + 1;
        objArr2[i2] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }
}
