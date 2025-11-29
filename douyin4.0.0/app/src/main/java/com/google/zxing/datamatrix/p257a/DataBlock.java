package com.google.zxing.datamatrix.p257a;

import com.google.zxing.datamatrix.p257a.Version;

/* renamed from: com.google.zxing.datamatrix.a.b */
/* loaded from: classes2.dex */
final class DataBlock {

    /* renamed from: a */
    private final int f26171a;

    /* renamed from: b */
    private final byte[] f26172b;

    private DataBlock(int i, byte[] bArr) {
        this.f26171a = i;
        this.f26172b = bArr;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static DataBlock[] m15403a(byte[] bArr, Version eVar) {
        Version.C4641b g = eVar.m15382g();
        Version.C4640a[] b = g.m15377b();
        int i = 0;
        for (Version.C4640a aVar : b) {
            i += aVar.m15380a();
        }
        DataBlock[] bVarArr = new DataBlock[i];
        int length = b.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            Version.C4640a aVar2 = b[i2];
            int i4 = i3;
            for (int i5 = 0; i5 < aVar2.m15380a(); i5++) {
                int b2 = aVar2.m15379b();
                i4++;
                bVarArr[i4] = new DataBlock(b2, new byte[g.m15378a() + b2]);
            }
            i2++;
            i3 = i4;
        }
        int length2 = bVarArr[0].f26172b.length - g.m15378a();
        int i6 = length2 - 1;
        int i7 = 0;
        int i8 = 0;
        while (i7 < i6) {
            int i9 = i8;
            for (int i10 = 0; i10 < i3; i10++) {
                i9++;
                bVarArr[i10].f26172b[i7] = bArr[i9];
            }
            i7++;
            i8 = i9;
        }
        boolean z = eVar.m15389a() == 24;
        int i11 = z ? 8 : i3;
        int i12 = i8;
        for (int i13 = 0; i13 < i11; i13++) {
            i12++;
            bVarArr[i13].f26172b[i6] = bArr[i12];
        }
        int length3 = bVarArr[0].f26172b.length;
        while (length2 < length3) {
            for (int i14 = 0; i14 < i3; i14++) {
                int i15 = z ? (i14 + 8) % i3 : i14;
                i12++;
                bVarArr[i15].f26172b[(!z || i15 <= 7) ? length2 : length2 - 1] = bArr[i12];
            }
            length2++;
        }
        if (i12 == bArr.length) {
            return bVarArr;
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public int m15404a() {
        return this.f26171a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public byte[] m15402b() {
        return this.f26172b;
    }
}
