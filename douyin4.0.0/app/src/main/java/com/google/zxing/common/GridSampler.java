package com.google.zxing.common;

import com.google.zxing.NotFoundException;

/* renamed from: com.google.zxing.common.h */
/* loaded from: classes2.dex */
public abstract class GridSampler {

    /* renamed from: a */
    private static GridSampler f25918a = new DefaultGridSampler();

    /* renamed from: a */
    public abstract BitMatrix mo15643a(BitMatrix bVar, int i, int i2, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14, float f15, float f16) throws NotFoundException;

    /* renamed from: a */
    public abstract BitMatrix mo15642a(BitMatrix bVar, int i, int i2, PerspectiveTransform jVar) throws NotFoundException;

    /* renamed from: a */
    public static void m15640a(GridSampler hVar) {
        f25918a = hVar;
    }

    /* renamed from: a */
    public static GridSampler m15644a() {
        return f25918a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public static void m15641a(BitMatrix bVar, float[] fArr) throws NotFoundException {
        int f = bVar.m15672f();
        int g = bVar.m15671g();
        boolean z = true;
        for (int i = 0; i < fArr.length && z; i += 2) {
            int i2 = (int) fArr[i];
            int i3 = i + 1;
            int i4 = (int) fArr[i3];
            if (i2 < -1 || i2 > f || i4 < -1 || i4 > g) {
                throw NotFoundException.getNotFoundInstance();
            }
            if (i2 == -1) {
                fArr[i] = 0.0f;
                z = true;
            } else if (i2 == f) {
                fArr[i] = f - 1;
                z = true;
            } else {
                z = false;
            }
            if (i4 == -1) {
                fArr[i3] = 0.0f;
                z = true;
            } else if (i4 == g) {
                fArr[i3] = g - 1;
                z = true;
            }
        }
        boolean z2 = true;
        for (int length = fArr.length - 2; length >= 0 && z2; length -= 2) {
            int i5 = (int) fArr[length];
            int i6 = length + 1;
            int i7 = (int) fArr[i6];
            if (i5 < -1 || i5 > f || i7 < -1 || i7 > g) {
                throw NotFoundException.getNotFoundInstance();
            }
            if (i5 == -1) {
                fArr[length] = 0.0f;
                z2 = true;
            } else if (i5 == f) {
                fArr[length] = f - 1;
                z2 = true;
            } else {
                z2 = false;
            }
            if (i7 == -1) {
                fArr[i6] = 0.0f;
                z2 = true;
            } else if (i7 == g) {
                fArr[i6] = g - 1;
                z2 = true;
            }
        }
    }
}
