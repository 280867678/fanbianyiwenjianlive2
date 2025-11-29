package com.google.common.cache;

import com.google.common.cache.Striped64;
import java.io.Serializable;

/* loaded from: classes.dex */
public final class LongAdder extends Striped64 implements Serializable, LongAddable {
    @Override // com.google.common.cache.LongAddable
    public void add(long j) {
        int length;
        Striped64.Cell cell;
        Striped64.Cell[] cellArr = this.f24752g;
        if (cellArr == null) {
            long j2 = this.f24753h;
            if (m18763a(j2, j2 + j)) {
                return;
            }
        }
        int[] iArr = Striped64.f24746a.get();
        boolean z = true;
        if (!(iArr == null || cellArr == null || (length = cellArr.length) < 1 || (cell = cellArr[(length - 1) & iArr[0]]) == null)) {
            long j3 = cell.f24757c;
            z = cell.m18757a(j3, j3 + j);
            if (z) {
                return;
            }
        }
        m18762a(j, iArr, z);
    }

    @Override // com.google.common.cache.Striped64
    /* renamed from: b */
    public final long mo18761b(long j, long j2) {
        return j + j2;
    }

    @Override // com.google.common.cache.LongAddable
    /* renamed from: b */
    public void mo18784b() {
        add(1L);
    }

    @Override // java.lang.Number
    public double doubleValue() {
        return m18783f();
    }

    /* renamed from: f */
    public long m18783f() {
        long j = this.f24753h;
        Striped64.Cell[] cellArr = this.f24752g;
        if (cellArr != null) {
            for (Striped64.Cell cell : cellArr) {
                if (cell != null) {
                    j += cell.f24757c;
                }
            }
        }
        return j;
    }

    @Override // java.lang.Number
    public float floatValue() {
        return (float) m18783f();
    }

    @Override // java.lang.Number
    public int intValue() {
        return (int) m18783f();
    }

    @Override // java.lang.Number
    public long longValue() {
        return m18783f();
    }

    public String toString() {
        return Long.toString(m18783f());
    }
}
