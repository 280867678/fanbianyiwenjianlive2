package com.google.zxing.common;

import com.google.zxing.NotFoundException;

/* renamed from: com.google.zxing.common.e */
/* loaded from: classes4.dex */
public final class C7064e extends AbstractC7067h {
    @Override // com.google.zxing.common.AbstractC7067h
    /* renamed from: a */
    public C7061b mo46747a(C7061b bVar, int i, int i2, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14, float f15, float f16) throws NotFoundException {
        return mo46746a(bVar, i, i2, C7069j.m46735a(f, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16));
    }

    @Override // com.google.zxing.common.AbstractC7067h
    /* renamed from: a */
    public C7061b mo46746a(C7061b bVar, int i, int i2, C7069j jVar) throws NotFoundException {
        if (i <= 0 || i2 <= 0) {
            throw NotFoundException.getNotFoundInstance();
        }
        C7061b bVar2 = new C7061b(i, i2);
        float[] fArr = new float[i * 2];
        for (int i3 = 0; i3 < i2; i3++) {
            int length = fArr.length;
            float f = i3 + 0.5f;
            for (int i4 = 0; i4 < length; i4 += 2) {
                fArr[i4] = (i4 / 2) + 0.5f;
                fArr[i4 + 1] = f;
            }
            jVar.m46733a(fArr);
            m46745a(bVar, fArr);
            for (int i5 = 0; i5 < length; i5 += 2) {
                try {
                    if (bVar.m46793a((int) fArr[i5], (int) fArr[i5 + 1])) {
                        bVar2.m46785b(i5 / 2, i3);
                    }
                } catch (ArrayIndexOutOfBoundsException unused) {
                    throw NotFoundException.getNotFoundInstance();
                }
            }
        }
        return bVar2;
    }
}
