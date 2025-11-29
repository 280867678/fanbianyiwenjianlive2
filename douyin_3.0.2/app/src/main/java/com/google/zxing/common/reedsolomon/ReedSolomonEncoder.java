package com.google.zxing.common.reedsolomon;

import java.util.ArrayList;
import java.util.List;

/* renamed from: com.google.zxing.common.reedsolomon.d */
/* loaded from: classes.dex */
public final class ReedSolomonEncoder {

    /* renamed from: a */
    private final GenericGF f23933a;

    /* renamed from: b */
    private final List<GenericGFPoly> f23934b = new ArrayList();

    public ReedSolomonEncoder(GenericGF aVar) {
        this.f23933a = aVar;
        this.f23934b.add(new GenericGFPoly(aVar, new int[]{1}));
    }

    /* renamed from: a */
    private GenericGFPoly m13016a(int i) {
        if (i >= this.f23934b.size()) {
            List<GenericGFPoly> list = this.f23934b;
            GenericGFPoly bVar = list.get(list.size() - 1);
            for (int size = this.f23934b.size(); size <= i; size++) {
                GenericGF aVar = this.f23933a;
                bVar = bVar.m13024b(new GenericGFPoly(aVar, new int[]{1, aVar.m13039a((size - 1) + aVar.m13031d())}));
                this.f23934b.add(bVar);
            }
        }
        return this.f23934b.get(i);
    }

    /* renamed from: a */
    public void m13015a(int[] iArr, int i) {
        if (i != 0) {
            int length = iArr.length - i;
            if (length > 0) {
                GenericGFPoly a = m13016a(i);
                int[] iArr2 = new int[length];
                System.arraycopy(iArr, 0, iArr2, 0, length);
                int[] a2 = new GenericGFPoly(this.f23933a, iArr2).m13028a(i, 1).m13021c(a)[1].m13030a();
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
