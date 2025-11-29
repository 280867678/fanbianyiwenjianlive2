package com.google.common.collect;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.VisibleForTesting;
import java.util.Arrays;

@GwtIncompatible
/* loaded from: classes2.dex */
public class CompactLinkedHashMap<K, V> extends CompactHashMap<K, V> {
    @VisibleForTesting

    /* renamed from: l */
    public transient long[] f24877l;

    /* renamed from: m */
    public transient int f24878m;

    /* renamed from: n */
    public transient int f24879n;

    /* renamed from: o */
    public final boolean f24880o;

    public CompactLinkedHashMap() {
        this(3);
    }

    /* renamed from: b */
    public static <K, V> CompactLinkedHashMap<K, V> m18618b(int i) {
        return new CompactLinkedHashMap<>(i);
    }

    @Override // com.google.common.collect.CompactHashMap
    /* renamed from: a */
    public void mo18621a(int i, float f) {
        super.mo18621a(i, f);
        this.f24878m = -2;
        this.f24879n = -2;
        this.f24877l = new long[i];
        Arrays.fill(this.f24877l, -1L);
    }

    @Override // com.google.common.collect.CompactHashMap
    /* renamed from: c */
    public int mo18616c(int i) {
        return (int) this.f24877l[i];
    }

    @Override // com.google.common.collect.CompactHashMap, java.util.AbstractMap, java.util.Map
    public void clear() {
        super.clear();
        this.f24878m = -2;
        this.f24879n = -2;
    }

    /* renamed from: d */
    public final void m18613d(int i, int i2) {
        long[] jArr = this.f24877l;
        jArr[i] = (jArr[i] & (-4294967296L)) | (i2 & 4294967295L);
    }

    @Override // com.google.common.collect.CompactHashMap
    /* renamed from: g */
    public int mo18612g() {
        return this.f24878m;
    }

    @Override // com.google.common.collect.CompactHashMap
    /* renamed from: h */
    public void mo18611h(int i) {
        super.mo18611h(i);
        this.f24877l = Arrays.copyOf(this.f24877l, i);
    }

    /* renamed from: k */
    public final int m18610k(int i) {
        return (int) (this.f24877l[i] >>> 32);
    }

    public CompactLinkedHashMap(int i) {
        this(i, 1.0f, false);
    }

    /* renamed from: b */
    public final void m18617b(int i, int i2) {
        long[] jArr = this.f24877l;
        jArr[i] = (jArr[i] & 4294967295L) | (i2 << 32);
    }

    /* renamed from: c */
    public final void m18615c(int i, int i2) {
        if (i == -2) {
            this.f24878m = i2;
        } else {
            m18613d(i, i2);
        }
        if (i2 == -2) {
            this.f24879n = i;
        } else {
            m18617b(i2, i);
        }
    }

    @Override // com.google.common.collect.CompactHashMap
    /* renamed from: d */
    public void mo18614d(int i) {
        int size = size() - 1;
        m18615c(m18610k(i), mo18616c(i));
        if (i < size) {
            m18615c(m18610k(size), i);
            m18615c(i, mo18616c(size));
        }
        super.mo18614d(i);
    }

    public CompactLinkedHashMap(int i, float f, boolean z) {
        super(i, f);
        this.f24880o = z;
    }

    @Override // com.google.common.collect.CompactHashMap
    /* renamed from: a */
    public void mo18619a(int i, K k, V v, int i2) {
        super.mo18619a(i, k, v, i2);
        m18615c(this.f24879n, i);
        m18615c(i, -2);
    }

    @Override // com.google.common.collect.CompactHashMap
    /* renamed from: a */
    public void mo18622a(int i) {
        if (this.f24880o) {
            m18615c(m18610k(i), mo18616c(i));
            m18615c(this.f24879n, i);
            m18615c(i, -2);
            this.f24856f++;
        }
    }

    @Override // com.google.common.collect.CompactHashMap
    /* renamed from: a */
    public int mo18620a(int i, int i2) {
        return i >= size() ? i2 : i;
    }
}
