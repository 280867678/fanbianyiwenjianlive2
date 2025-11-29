package com.google.common.collect;

import com.google.common.annotations.GwtIncompatible;
import java.util.Arrays;
import java.util.Collection;

@GwtIncompatible
/* loaded from: classes2.dex */
public class CompactLinkedHashSet<E> extends CompactHashSet<E> {

    /* renamed from: h */
    public transient int[] f24881h;

    /* renamed from: i */
    public transient int[] f24882i;

    /* renamed from: j */
    public transient int f24883j;

    /* renamed from: k */
    public transient int f24884k;

    public CompactLinkedHashSet() {
    }

    /* renamed from: d */
    public static <E> CompactLinkedHashSet<E> m18605d(int i) {
        return new CompactLinkedHashSet<>(i);
    }

    @Override // com.google.common.collect.CompactHashSet
    /* renamed from: a */
    public void mo18609a(int i, float f) {
        super.mo18609a(i, f);
        this.f24881h = new int[i];
        this.f24882i = new int[i];
        Arrays.fill(this.f24881h, -1);
        Arrays.fill(this.f24882i, -1);
        this.f24883j = -2;
        this.f24884k = -2;
    }

    /* renamed from: b */
    public final void m18606b(int i, int i2) {
        if (i == -2) {
            this.f24883j = i2;
        } else {
            this.f24882i[i] = i2;
        }
        if (i2 == -2) {
            this.f24884k = i;
        } else {
            this.f24881h[i2] = i;
        }
    }

    @Override // com.google.common.collect.CompactHashSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        super.clear();
        this.f24883j = -2;
        this.f24884k = -2;
        Arrays.fill(this.f24881h, -1);
        Arrays.fill(this.f24882i, -1);
    }

    @Override // com.google.common.collect.CompactHashSet
    /* renamed from: e */
    public int mo18604e(int i) {
        return this.f24882i[i];
    }

    @Override // com.google.common.collect.CompactHashSet
    /* renamed from: f */
    public void mo18603f(int i) {
        int size = size() - 1;
        super.mo18603f(i);
        m18606b(this.f24881h[i], this.f24882i[i]);
        if (size != i) {
            m18606b(this.f24881h[size], i);
            m18606b(i, this.f24882i[size]);
        }
        this.f24881h[size] = -1;
        this.f24882i[size] = -1;
    }

    @Override // com.google.common.collect.CompactHashSet
    /* renamed from: h */
    public int mo18602h() {
        return this.f24883j;
    }

    @Override // com.google.common.collect.CompactHashSet
    /* renamed from: i */
    public void mo18601i(int i) {
        super.mo18601i(i);
        int[] iArr = this.f24881h;
        int length = iArr.length;
        this.f24881h = Arrays.copyOf(iArr, i);
        this.f24882i = Arrays.copyOf(this.f24882i, i);
        if (length < i) {
            Arrays.fill(this.f24881h, length, i, -1);
            Arrays.fill(this.f24882i, length, i, -1);
        }
    }

    @Override // com.google.common.collect.CompactHashSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public Object[] toArray() {
        return ObjectArrays.m17891a(this);
    }

    public CompactLinkedHashSet(int i) {
        super(i);
    }

    @Override // com.google.common.collect.CompactHashSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public <T> T[] toArray(T[] tArr) {
        return (T[]) ObjectArrays.m17890a((Collection<?>) this, (Object[]) tArr);
    }

    @Override // com.google.common.collect.CompactHashSet
    /* renamed from: a */
    public void mo18607a(int i, E e, int i2) {
        super.mo18607a(i, (int) e, i2);
        m18606b(this.f24884k, i);
        m18606b(i, -2);
    }

    @Override // com.google.common.collect.CompactHashSet
    /* renamed from: a */
    public int mo18608a(int i, int i2) {
        return i == size() ? i2 : i;
    }
}
