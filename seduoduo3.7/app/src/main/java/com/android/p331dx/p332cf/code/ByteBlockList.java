package com.android.p331dx.p332cf.code;

import com.android.p331dx.util.Hex;
import com.android.p331dx.util.LabeledItem;
import com.android.p331dx.util.LabeledList;

/* renamed from: com.android.dx.cf.code.ByteBlockList */
/* loaded from: classes.dex */
public final class ByteBlockList extends LabeledList {
    public ByteBlockList(int i) {
        super(i);
    }

    /* renamed from: a */
    public void m34987a(int i, ByteBlock byteBlock) {
        super.m33285a(i, (LabeledItem) byteBlock);
    }

    public ByteBlock get(int i) {
        return (ByteBlock) m33318c(i);
    }

    /* renamed from: h */
    public ByteBlock m34986h(int i) {
        int f = m33284f(i);
        if (f >= 0) {
            return get(f);
        }
        throw new IllegalArgumentException("no such label: " + Hex.m33308e(i));
    }
}
