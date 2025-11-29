package com.google.zxing.datamatrix.p237a;

import com.google.zxing.datamatrix.p237a.Version;

/* renamed from: com.google.zxing.datamatrix.a.b */
/* loaded from: classes.dex */
final class DataBlock {

    /* renamed from: a */
    private final int f24145a;

    /* renamed from: b */
    private final byte[] f24146b;

    private DataBlock(int i, byte[] bArr) {
        this.f24145a = i;
        this.f24146b = bArr;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static DataBlock[] m12818a(byte[] bArr, Version eVar) {
        Version.C4278b g = eVar.m12797g();
        Version.C4277a[] b = g.m12792b();
        int i = 0;
        for (Version.C4277a aVar : b) {
            i += aVar.m12795a();
        }
        DataBlock[] bVarArr = new DataBlock[i];
        int length = b.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            Version.C4277a aVar2 = b[i2];
            int i4 = i3;
            for (int i5 = 0; i5 < aVar2.m12795a(); i5++) {
                int b2 = aVar2.m12794b();
                i4++;
                bVarArr[i4] = new DataBlock(b2, new byte[g.m12793a() + b2]);
            }
            i2++;
            i3 = i4;
        }
        int length2 = bVarArr[0].f24146b.length - g.m12793a();
        int i6 = length2 - 1;
        int i7 = 0;
        int i8 = 0;
        while (i7 < i6) {
            int i9 = i8;
            for (int i10 = 0; i10 < i3; i10++) {
                i9++;
                bVarArr[i10].f24146b[i7] = bArr[i9];
            }
            i7++;
            i8 = i9;
        }
        boolean z = eVar.m12804a() == 24;
        int i11 = z ? 8 : i3;
        int i12 = i8;
        for (int i13 = 0; i13 < i11; i13++) {
            i12++;
            bVarArr[i13].f24146b[i6] = bArr[i12];
        }
        int length3 = bVarArr[0].f24146b.length;
        while (length2 < length3) {
            for (int i14 = 0; i14 < i3; i14++) {
                int i15 = z ? (i14 + 8) % i3 : i14;
                i12++;
                bVarArr[i15].f24146b[(!z || i15 <= 7) ? length2 : length2 - 1] = bArr[i12];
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
    public int m12819a() {
        return this.f24145a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public byte[] m12817b() {
        return this.f24146b;
    }
}
