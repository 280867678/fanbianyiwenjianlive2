package com.google.common.collect;

import com.google.common.annotations.VisibleForTesting;
import java.util.Arrays;

/* loaded from: classes2.dex */
public class ObjectCountLinkedHashMap<K> extends ObjectCountHashMap<K> {
    @VisibleForTesting

    /* renamed from: i */
    public transient long[] f25436i;

    /* renamed from: j */
    public transient int f25437j;

    /* renamed from: k */
    public transient int f25438k;

    public ObjectCountLinkedHashMap() {
        this(3);
    }

    @Override // com.google.common.collect.ObjectCountHashMap
    /* renamed from: a */
    public void mo17860a(int i, float f) {
        super.mo17860a(i, f);
        this.f25437j = -2;
        this.f25438k = -2;
        this.f25436i = new long[i];
        Arrays.fill(this.f25436i, -1L);
    }

    @Override // com.google.common.collect.ObjectCountHashMap
    /* renamed from: c */
    public int mo17857c() {
        int i = this.f25437j;
        if (i == -2) {
            return -1;
        }
        return i;
    }

    /* renamed from: d */
    public final void m17855d(int i, int i2) {
        if (i == -2) {
            this.f25437j = i2;
        } else {
            m17854e(i, i2);
        }
        if (i2 == -2) {
            this.f25438k = i;
        } else {
            m17856c(i2, i);
        }
    }

    /* renamed from: e */
    public final void m17854e(int i, int i2) {
        long[] jArr = this.f25436i;
        jArr[i] = (jArr[i] & (-4294967296L)) | (i2 & 4294967295L);
    }

    @Override // com.google.common.collect.ObjectCountHashMap
    /* renamed from: f */
    public void mo17853f(int i) {
        int e = m17869e() - 1;
        m17855d(m17850n(i), m17849o(i));
        if (i < e) {
            m17855d(m17850n(e), i);
            m17855d(i, m17849o(e));
        }
        super.mo17853f(i);
    }

    @Override // com.google.common.collect.ObjectCountHashMap
    /* renamed from: i */
    public int mo17852i(int i) {
        int o = m17849o(i);
        if (o == -2) {
            return -1;
        }
        return o;
    }

    @Override // com.google.common.collect.ObjectCountHashMap
    /* renamed from: k */
    public void mo17851k(int i) {
        super.mo17851k(i);
        long[] jArr = this.f25436i;
        int length = jArr.length;
        this.f25436i = Arrays.copyOf(jArr, i);
        Arrays.fill(this.f25436i, length, i, -1L);
    }

    /* renamed from: n */
    public final int m17850n(int i) {
        return (int) (this.f25436i[i] >>> 32);
    }

    /* renamed from: o */
    public final int m17849o(int i) {
        return (int) this.f25436i[i];
    }

    public ObjectCountLinkedHashMap(int i) {
        this(i, 1.0f);
    }

    /* renamed from: c */
    public final void m17856c(int i, int i2) {
        long[] jArr = this.f25436i;
        jArr[i] = (jArr[i] & 4294967295L) | (i2 << 32);
    }

    public ObjectCountLinkedHashMap(int i, float f) {
        super(i, f);
    }

    @Override // com.google.common.collect.ObjectCountHashMap
    /* renamed from: a */
    public int mo17859a(int i, int i2) {
        return i == m17869e() ? i2 : i;
    }

    @Override // com.google.common.collect.ObjectCountHashMap
    /* renamed from: a */
    public void mo17858a(int i, K k, int i2, int i3) {
        super.mo17858a(i, k, i2, i3);
        m17855d(this.f25438k, i);
        m17855d(i, -2);
    }

    @Override // com.google.common.collect.ObjectCountHashMap
    /* renamed from: a */
    public void mo17861a() {
        super.mo17861a();
        this.f25437j = -2;
        this.f25438k = -2;
    }
}
