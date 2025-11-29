package com.google.zxing.qrcode.decoder;

import com.google.zxing.qrcode.decoder.h;

/* compiled from: DataBlock.java */
/* loaded from: classes2.dex */
final class b {

    /* renamed from: a  reason: collision with root package name */
    private final int f7521a;

    /* renamed from: b  reason: collision with root package name */
    private final byte[] f7522b;

    private b(int i, byte[] bArr) {
        this.f7521a = i;
        this.f7522b = bArr;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static b[] a(byte[] bArr, h hVar, ErrorCorrectionLevel errorCorrectionLevel) {
        if (bArr.length == hVar.d()) {
            h.b a2 = hVar.a(errorCorrectionLevel);
            h.a[] a3 = a2.a();
            int i = 0;
            for (h.a aVar : a3) {
                i += aVar.a();
            }
            b[] bVarArr = new b[i];
            int length = a3.length;
            int i2 = 0;
            int i3 = 0;
            while (i2 < length) {
                h.a aVar2 = a3[i2];
                int i4 = i3;
                for (int i5 = 0; i5 < aVar2.a(); i5++) {
                    int b2 = aVar2.b();
                    i4++;
                    bVarArr[i4] = new b(b2, new byte[a2.b() + b2]);
                }
                i2++;
                i3 = i4;
            }
            int length2 = bVarArr[0].f7522b.length;
            int length3 = bVarArr.length - 1;
            while (length3 >= 0 && bVarArr[length3].f7522b.length != length2) {
                length3--;
            }
            int i6 = length3 + 1;
            int b3 = length2 - a2.b();
            int i7 = 0;
            int i8 = 0;
            while (i7 < b3) {
                int i9 = i8;
                for (int i10 = 0; i10 < i3; i10++) {
                    i9++;
                    bVarArr[i10].f7522b[i7] = bArr[i9];
                }
                i7++;
                i8 = i9;
            }
            for (int i11 = i6; i11 < i3; i11++) {
                i8++;
                bVarArr[i11].f7522b[b3] = bArr[i8];
            }
            int length4 = bVarArr[0].f7522b.length;
            while (b3 < length4) {
                int i12 = 0;
                while (i12 < i3) {
                    i8++;
                    bVarArr[i12].f7522b[i12 < i6 ? b3 : b3 + 1] = bArr[i8];
                    i12++;
                }
                b3++;
                i8 = i8;
            }
            return bVarArr;
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int b() {
        return this.f7521a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public byte[] a() {
        return this.f7522b;
    }
}
