package com.google.zxing.common.reedsolomon;

import java.util.ArrayList;
import java.util.List;

/* renamed from: com.google.zxing.common.reedsolomon.d */
/* loaded from: classes2.dex */
public final class ReedSolomonEncoder {

    /* renamed from: a */
    private final GenericGF f25959a;

    /* renamed from: b */
    private final List<GenericGFPoly> f25960b = new ArrayList();

    public ReedSolomonEncoder(GenericGF aVar) {
        this.f25959a = aVar;
        this.f25960b.add(new GenericGFPoly(aVar, new int[]{1}));
    }

    /* renamed from: a */
    private GenericGFPoly m15601a(int i) {
        if (i >= this.f25960b.size()) {
            List<GenericGFPoly> list = this.f25960b;
            GenericGFPoly bVar = list.get(list.size() - 1);
            for (int size = this.f25960b.size(); size <= i; size++) {
                GenericGF aVar = this.f25959a;
                bVar = bVar.m15609b(new GenericGFPoly(aVar, new int[]{1, aVar.m15624a((size - 1) + aVar.m15616d())}));
                this.f25960b.add(bVar);
            }
        }
        return this.f25960b.get(i);
    }

    /* renamed from: a */
    public void m15600a(int[] iArr, int i) {
        if (i != 0) {
            int length = iArr.length - i;
            if (length > 0) {
                GenericGFPoly a = m15601a(i);
                int[] iArr2 = new int[length];
                System.arraycopy(iArr, 0, iArr2, 0, length);
                int[] a2 = new GenericGFPoly(this.f25959a, iArr2).m15613a(i, 1).m15606c(a)[1].m15615a();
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
