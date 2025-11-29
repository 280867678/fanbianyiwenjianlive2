package com.google.zxing.common.reedsolomon;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public final class ReedSolomonEncoder {

    /* renamed from: a */
    public final GenericGF f28232a;

    /* renamed from: b */
    public final List<GenericGFPoly> f28233b = new ArrayList();

    public ReedSolomonEncoder(GenericGF genericGF) {
        this.f28232a = genericGF;
        this.f28233b.add(new GenericGFPoly(genericGF, new int[]{1}));
    }

    /* renamed from: a */
    public final GenericGFPoly m15098a(int i) {
        if (i >= this.f28233b.size()) {
            List<GenericGFPoly> list = this.f28233b;
            GenericGFPoly genericGFPoly = list.get(list.size() - 1);
            for (int size = this.f28233b.size(); size <= i; size++) {
                GenericGF genericGF = this.f28232a;
                genericGFPoly = genericGFPoly.m15099c(new GenericGFPoly(genericGF, new int[]{1, genericGF.m15113a((size - 1) + genericGF.m15114a())}));
                this.f28233b.add(genericGFPoly);
            }
        }
        return this.f28233b.get(i);
    }

    /* renamed from: a */
    public void m15097a(int[] iArr, int i) {
        if (i != 0) {
            int length = iArr.length - i;
            if (length > 0) {
                GenericGFPoly a = m15098a(i);
                int[] iArr2 = new int[length];
                System.arraycopy(iArr, 0, iArr2, 0, length);
                int[] a2 = new GenericGFPoly(this.f28232a, iArr2).m15104a(i, 1).m15101b(a)[1].m15106a();
                int length2 = i - a2.length;
                for (int i2 = 0; i2 < length2; i2++) {
                    iArr[length + i2] = 0;
                }
                System.arraycopy(a2, 0, iArr, length + length2, a2.length);
                return;
            }
            throw new IllegalArgumentException("No data bytes provided");
        }
        throw new IllegalArgumentException("No error correction bytes");
    }
}
