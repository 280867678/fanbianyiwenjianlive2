package com.google.zxing.qrcode.decoder;

import com.google.zxing.qrcode.decoder.C4675h;

/* compiled from: DataBlock.java */
/* renamed from: com.google.zxing.qrcode.decoder.b */
/* loaded from: classes2.dex */
final class C4663b {

    /* renamed from: a */
    private final int f26508a;

    /* renamed from: b */
    private final byte[] f26509b;

    private C4663b(int i, byte[] bArr) {
        this.f26508a = i;
        this.f26509b = bArr;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static C4663b[] m14908a(byte[] bArr, C4675h hVar, ErrorCorrectionLevel errorCorrectionLevel) {
        if (bArr.length == hVar.m14878c()) {
            C4675h.C4677b a = hVar.m14881a(errorCorrectionLevel);
            C4675h.C4676a[] d = a.m14868d();
            int i = 0;
            for (C4675h.C4676a aVar : d) {
                i += aVar.m14873a();
            }
            C4663b[] bVarArr = new C4663b[i];
            int length = d.length;
            int i2 = 0;
            int i3 = 0;
            while (i2 < length) {
                C4675h.C4676a aVar2 = d[i2];
                int i4 = i3;
                for (int i5 = 0; i5 < aVar2.m14873a(); i5++) {
                    int b = aVar2.m14872b();
                    i4++;
                    bVarArr[i4] = new C4663b(b, new byte[a.m14871a() + b]);
                }
                i2++;
                i3 = i4;
            }
            int length2 = bVarArr[0].f26509b.length;
            int length3 = bVarArr.length - 1;
            while (length3 >= 0 && bVarArr[length3].f26509b.length != length2) {
                length3--;
            }
            int i6 = length3 + 1;
            int a2 = length2 - a.m14871a();
            int i7 = 0;
            int i8 = 0;
            while (i7 < a2) {
                int i9 = i8;
                for (int i10 = 0; i10 < i3; i10++) {
                    i9++;
                    bVarArr[i10].f26509b[i7] = bArr[i9];
                }
                i7++;
                i8 = i9;
            }
            for (int i11 = i6; i11 < i3; i11++) {
                i8++;
                bVarArr[i11].f26509b[a2] = bArr[i8];
            }
            int length4 = bVarArr[0].f26509b.length;
            while (a2 < length4) {
                int i12 = 0;
                while (i12 < i3) {
                    i8++;
                    bVarArr[i12].f26509b[i12 < i6 ? a2 : a2 + 1] = bArr[i8];
                    i12++;
                }
                a2++;
                i8 = i8;
            }
            return bVarArr;
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public int m14909a() {
        return this.f26508a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public byte[] m14907b() {
        return this.f26509b;
    }
}
