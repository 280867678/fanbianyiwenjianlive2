package com.google.zxing.common.reedsolomon;

import java.util.ArrayList;
import java.util.List;

/* renamed from: com.google.zxing.common.reedsolomon.d */
/* loaded from: classes4.dex */
public final class C7074d {

    /* renamed from: a */
    private final C7071a f23287a;

    /* renamed from: b */
    private final List<C7072b> f23288b = new ArrayList();

    public C7074d(C7071a aVar) {
        this.f23287a = aVar;
        this.f23288b.add(new C7072b(aVar, new int[]{1}));
    }

    /* renamed from: a */
    private C7072b m46705a(int i) {
        if (i >= this.f23288b.size()) {
            List<C7072b> list = this.f23288b;
            C7072b bVar = list.get(list.size() - 1);
            for (int size = this.f23288b.size(); size <= i; size++) {
                C7071a aVar = this.f23287a;
                bVar = bVar.m46713b(new C7072b(aVar, new int[]{1, aVar.m46728a((size - 1) + aVar.m46720d())}));
                this.f23288b.add(bVar);
            }
        }
        return this.f23288b.get(i);
    }

    /* renamed from: a */
    public void m46704a(int[] iArr, int i) {
        if (i != 0) {
            int length = iArr.length - i;
            if (length > 0) {
                C7072b a = m46705a(i);
                int[] iArr2 = new int[length];
                System.arraycopy(iArr, 0, iArr2, 0, length);
                int[] a2 = new C7072b(this.f23287a, iArr2).m46717a(i, 1).m46710c(a)[1].m46719a();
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
