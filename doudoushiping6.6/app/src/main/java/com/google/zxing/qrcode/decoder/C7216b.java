package com.google.zxing.qrcode.decoder;

import com.google.zxing.qrcode.decoder.C7222g;

/* renamed from: com.google.zxing.qrcode.decoder.b */
/* loaded from: classes4.dex */
final class C7216b {

    /* renamed from: a */
    private final int f23808a;

    /* renamed from: b */
    private final byte[] f23809b;

    private C7216b(int i, byte[] bArr) {
        this.f23808a = i;
        this.f23809b = bArr;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static C7216b[] m46061a(byte[] bArr, C7222g gVar, ErrorCorrectionLevel errorCorrectionLevel) {
        if (bArr.length == gVar.m46033c()) {
            C7222g.C7224b a = gVar.m46036a(errorCorrectionLevel);
            C7222g.C7223a[] d = a.m46023d();
            int i = 0;
            for (C7222g.C7223a aVar : d) {
                i += aVar.m46028a();
            }
            C7216b[] bVarArr = new C7216b[i];
            int length = d.length;
            int i2 = 0;
            int i3 = 0;
            while (i2 < length) {
                C7222g.C7223a aVar2 = d[i2];
                int i4 = i3;
                for (int i5 = 0; i5 < aVar2.m46028a(); i5++) {
                    int b = aVar2.m46027b();
                    i4++;
                    bVarArr[i4] = new C7216b(b, new byte[a.m46026a() + b]);
                }
                i2++;
                i3 = i4;
            }
            int length2 = bVarArr[0].f23809b.length;
            int length3 = bVarArr.length - 1;
            while (length3 >= 0 && bVarArr[length3].f23809b.length != length2) {
                length3--;
            }
            int i6 = length3 + 1;
            int a2 = length2 - a.m46026a();
            int i7 = 0;
            int i8 = 0;
            while (i7 < a2) {
                int i9 = i8;
                for (int i10 = 0; i10 < i3; i10++) {
                    i9++;
                    bVarArr[i10].f23809b[i7] = bArr[i9];
                }
                i7++;
                i8 = i9;
            }
            for (int i11 = i6; i11 < i3; i11++) {
                i8++;
                bVarArr[i11].f23809b[a2] = bArr[i8];
            }
            int length4 = bVarArr[0].f23809b.length;
            while (a2 < length4) {
                int i12 = i8;
                int i13 = 0;
                while (i13 < i3) {
                    i12++;
                    bVarArr[i13].f23809b[i13 < i6 ? a2 : a2 + 1] = bArr[i12];
                    i13++;
                }
                a2++;
                i8 = i12;
            }
            return bVarArr;
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public int m46062a() {
        return this.f23808a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public byte[] m46060b() {
        return this.f23809b;
    }
}
