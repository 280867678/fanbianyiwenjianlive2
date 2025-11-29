package com.google.zxing.qrcode.decoder;

import com.google.zxing.qrcode.decoder.C4312h;

/* compiled from: DataBlock.java */
/* renamed from: com.google.zxing.qrcode.decoder.b */
/* loaded from: classes.dex */
final class C4300b {

    /* renamed from: a */
    private final int f24482a;

    /* renamed from: b */
    private final byte[] f24483b;

    private C4300b(int i, byte[] bArr) {
        this.f24482a = i;
        this.f24483b = bArr;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static C4300b[] m12323a(byte[] bArr, C4312h hVar, ErrorCorrectionLevel errorCorrectionLevel) {
        if (bArr.length == hVar.m12293c()) {
            C4312h.C4314b a = hVar.m12296a(errorCorrectionLevel);
            C4312h.C4313a[] d = a.m12283d();
            int i = 0;
            for (C4312h.C4313a aVar : d) {
                i += aVar.m12288a();
            }
            C4300b[] bVarArr = new C4300b[i];
            int length = d.length;
            int i2 = 0;
            int i3 = 0;
            while (i2 < length) {
                C4312h.C4313a aVar2 = d[i2];
                int i4 = i3;
                for (int i5 = 0; i5 < aVar2.m12288a(); i5++) {
                    int b = aVar2.m12287b();
                    i4++;
                    bVarArr[i4] = new C4300b(b, new byte[a.m12286a() + b]);
                }
                i2++;
                i3 = i4;
            }
            int length2 = bVarArr[0].f24483b.length;
            int length3 = bVarArr.length - 1;
            while (length3 >= 0 && bVarArr[length3].f24483b.length != length2) {
                length3--;
            }
            int i6 = length3 + 1;
            int a2 = length2 - a.m12286a();
            int i7 = 0;
            int i8 = 0;
            while (i7 < a2) {
                int i9 = i8;
                for (int i10 = 0; i10 < i3; i10++) {
                    i9++;
                    bVarArr[i10].f24483b[i7] = bArr[i9];
                }
                i7++;
                i8 = i9;
            }
            for (int i11 = i6; i11 < i3; i11++) {
                i8++;
                bVarArr[i11].f24483b[a2] = bArr[i8];
            }
            int length4 = bVarArr[0].f24483b.length;
            while (a2 < length4) {
                int i12 = 0;
                while (i12 < i3) {
                    i8++;
                    bVarArr[i12].f24483b[i12 < i6 ? a2 : a2 + 1] = bArr[i8];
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
    public int m12324a() {
        return this.f24482a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public byte[] m12322b() {
        return this.f24483b;
    }
}
