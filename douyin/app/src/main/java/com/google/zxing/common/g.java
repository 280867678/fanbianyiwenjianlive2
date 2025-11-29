package com.google.zxing.common;

import com.google.zxing.NotFoundException;
import com.google.zxing.a;
import com.google.zxing.e;

/* compiled from: GlobalHistogramBinarizer.java */
/* loaded from: classes.dex */
public class g extends a {

    /* renamed from: d  reason: collision with root package name */
    private static final int f7359d = 5;
    private static final int e = 3;
    private static final int f = 32;
    private static final byte[] g = new byte[0];

    /* renamed from: b  reason: collision with root package name */
    private byte[] f7360b = g;

    /* renamed from: c  reason: collision with root package name */
    private final int[] f7361c = new int[32];

    public g(e eVar) {
        super(eVar);
    }

    @Override // com.google.zxing.a
    public a a(int i, a aVar) throws NotFoundException {
        e c2 = c();
        int c3 = c2.c();
        if (aVar == null || aVar.e() < c3) {
            aVar = new a(c3);
        } else {
            aVar.c();
        }
        a(c3);
        byte[] a2 = c2.a(i, this.f7360b);
        int[] iArr = this.f7361c;
        for (int i2 = 0; i2 < c3; i2++) {
            int i3 = (a2[i2] & 255) >> 3;
            iArr[i3] = iArr[i3] + 1;
        }
        int a3 = a(iArr);
        if (c3 < 3) {
            for (int i4 = 0; i4 < c3; i4++) {
                if ((a2[i4] & 255) < a3) {
                    aVar.e(i4);
                }
            }
        } else {
            int i5 = a2[0] & 255;
            int i6 = a2[1] & 255;
            int i7 = 1;
            while (i7 < c3 - 1) {
                int i8 = i7 + 1;
                int i9 = a2[i8] & 255;
                if ((((i6 << 2) - i5) - i9) / 2 < a3) {
                    aVar.e(i7);
                }
                i5 = i6;
                i7 = i8;
                i6 = i9;
            }
        }
        return aVar;
    }

    @Override // com.google.zxing.a
    public b a() throws NotFoundException {
        e c2 = c();
        int c3 = c2.c();
        int a2 = c2.a();
        b bVar = new b(c3, a2);
        a(c3);
        int[] iArr = this.f7361c;
        for (int i = 1; i < 5; i++) {
            byte[] a3 = c2.a((a2 * i) / 5, this.f7360b);
            int i2 = (c3 << 2) / 5;
            for (int i3 = c3 / 5; i3 < i2; i3++) {
                int i4 = (a3[i3] & 255) >> 3;
                iArr[i4] = iArr[i4] + 1;
            }
        }
        int a4 = a(iArr);
        byte[] b2 = c2.b();
        for (int i5 = 0; i5 < a2; i5++) {
            int i6 = i5 * c3;
            for (int i7 = 0; i7 < c3; i7++) {
                if ((b2[i6 + i7] & 255) < a4) {
                    bVar.c(i7, i5);
                }
            }
        }
        return bVar;
    }

    @Override // com.google.zxing.a
    public a a(e eVar) {
        return new g(eVar);
    }

    private void a(int i) {
        if (this.f7360b.length < i) {
            this.f7360b = new byte[i];
        }
        for (int i2 = 0; i2 < 32; i2++) {
            this.f7361c[i2] = 0;
        }
    }

    private static int a(int[] iArr) throws NotFoundException {
        int length = iArr.length;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4++) {
            if (iArr[i4] > i) {
                i = iArr[i4];
                i3 = i4;
            }
            if (iArr[i4] > i2) {
                i2 = iArr[i4];
            }
        }
        int i5 = 0;
        int i6 = 0;
        for (int i7 = 0; i7 < length; i7++) {
            int i8 = i7 - i3;
            int i9 = iArr[i7] * i8 * i8;
            if (i9 > i6) {
                i5 = i7;
                i6 = i9;
            }
        }
        if (i3 > i5) {
            i3 = i5;
            i5 = i3;
        }
        if (i5 - i3 > length / 16) {
            int i10 = i5 - 1;
            int i11 = i10;
            int i12 = -1;
            while (i10 > i3) {
                int i13 = i10 - i3;
                int i14 = i13 * i13 * (i5 - i10) * (i2 - iArr[i10]);
                if (i14 > i12) {
                    i11 = i10;
                    i12 = i14;
                }
                i10--;
            }
            return i11 << 3;
        }
        throw NotFoundException.getNotFoundInstance();
    }
}
