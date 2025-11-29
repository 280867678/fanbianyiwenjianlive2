package com.android.p331dx.p332cf.code;

import com.android.p331dx.util.Hex;
import com.android.p331dx.util.IntList;
import com.android.p331dx.util.LabeledItem;

/* renamed from: com.android.dx.cf.code.ByteBlock */
/* loaded from: classes.dex */
public final class ByteBlock implements LabeledItem {

    /* renamed from: a */
    public final int f9326a;

    /* renamed from: b */
    public final int f9327b;

    /* renamed from: c */
    public final int f9328c;

    /* renamed from: d */
    public final IntList f9329d;

    /* renamed from: e */
    public final ByteCatchList f9330e;

    public ByteBlock(int i, int i2, int i3, IntList intList, ByteCatchList byteCatchList) {
        if (i < 0) {
            throw new IllegalArgumentException("label < 0");
        } else if (i2 < 0) {
            throw new IllegalArgumentException("start < 0");
        } else if (i3 <= i2) {
            throw new IllegalArgumentException("end <= start");
        } else if (intList != null) {
            int size = intList.size();
            for (int i4 = 0; i4 < size; i4++) {
                if (intList.get(i4) < 0) {
                    throw new IllegalArgumentException("successors[" + i4 + "] == " + intList.get(i4));
                }
            }
            if (byteCatchList != null) {
                this.f9326a = i;
                this.f9327b = i2;
                this.f9328c = i3;
                this.f9329d = intList;
                this.f9330e = byteCatchList;
                return;
            }
            throw new NullPointerException("catches == null");
        } else {
            throw new NullPointerException("targets == null");
        }
    }

    @Override // com.android.p331dx.util.LabeledItem
    /* renamed from: a */
    public int mo33287a() {
        return this.f9326a;
    }

    /* renamed from: b */
    public ByteCatchList m34991b() {
        return this.f9330e;
    }

    /* renamed from: c */
    public int m34990c() {
        return this.f9328c;
    }

    /* renamed from: d */
    public int m34989d() {
        return this.f9327b;
    }

    /* renamed from: e */
    public IntList m34988e() {
        return this.f9329d;
    }

    public String toString() {
        return '{' + Hex.m33308e(this.f9326a) + ": " + Hex.m33308e(this.f9327b) + ".." + Hex.m33308e(this.f9328c) + '}';
    }
}
