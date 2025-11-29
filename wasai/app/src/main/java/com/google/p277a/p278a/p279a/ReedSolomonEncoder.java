package com.google.p277a.p278a.p279a;

import java.util.ArrayList;
import java.util.List;

/* renamed from: com.google.a.a.a.c */
/* loaded from: classes.dex */
public final class ReedSolomonEncoder {

    /* renamed from: a */
    private final GenericGF f14974a;

    /* renamed from: b */
    private final List<GenericGFPoly> f14975b = new ArrayList();

    public ReedSolomonEncoder(GenericGF aVar) {
        this.f14974a = aVar;
        this.f14975b.add(new GenericGFPoly(aVar, new int[]{1}));
    }

    /* renamed from: a */
    private GenericGFPoly m9803a(int i) {
        if (i >= this.f14975b.size()) {
            List<GenericGFPoly> list = this.f14975b;
            GenericGFPoly bVar = list.get(list.size() - 1);
            for (int size = this.f14975b.size(); size <= i; size++) {
                GenericGF aVar = this.f14974a;
                bVar = bVar.m9806b(new GenericGFPoly(aVar, new int[]{1, aVar.m9818a((size - 1) + aVar.m9816b())}));
                this.f14975b.add(bVar);
            }
        }
        return this.f14975b.get(i);
    }

    /* renamed from: a */
    public void m9802a(int[] iArr, int i) {
        if (i != 0) {
            int length = iArr.length - i;
            if (length > 0) {
                GenericGFPoly a = m9803a(i);
                int[] iArr2 = new int[length];
                System.arraycopy(iArr, 0, iArr2, 0, length);
                int[] a2 = new GenericGFPoly(this.f14974a, iArr2).m9809a(i, 1).m9804c(a)[1].m9811a();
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
