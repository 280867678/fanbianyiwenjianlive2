package com.google.common.hash;

import com.google.common.hash.Striped64;
import java.io.Serializable;

/* loaded from: classes2.dex */
public final class LongAdder extends Striped64 implements Serializable, LongAddable {
    /* renamed from: d */
    public long m17346d() {
        long j = this.f25932h;
        Striped64.Cell[] cellArr = this.f25931g;
        if (cellArr != null) {
            for (Striped64.Cell cell : cellArr) {
                if (cell != null) {
                    j += cell.f25936c;
                }
            }
        }
        return j;
    }

    @Override // java.lang.Number
    public double doubleValue() {
        return m17346d();
    }

    @Override // java.lang.Number
    public float floatValue() {
        return (float) m17346d();
    }

    @Override // java.lang.Number
    public int intValue() {
        return (int) m17346d();
    }

    @Override // java.lang.Number
    public long longValue() {
        return m17346d();
    }

    public String toString() {
        return Long.toString(m17346d());
    }
}
