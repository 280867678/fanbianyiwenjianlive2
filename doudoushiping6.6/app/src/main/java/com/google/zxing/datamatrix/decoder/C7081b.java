package com.google.zxing.datamatrix.decoder;

import com.google.zxing.datamatrix.decoder.C7083d;

/* renamed from: com.google.zxing.datamatrix.decoder.b */
/* loaded from: classes4.dex */
final class C7081b {

    /* renamed from: a */
    private final int f23304a;

    /* renamed from: b */
    private final byte[] f23305b;

    private C7081b(int i, byte[] bArr) {
        this.f23304a = i;
        this.f23305b = bArr;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static C7081b[] m46669a(byte[] bArr, C7083d dVar) {
        C7083d.C7086b g = dVar.m46657g();
        C7083d.C7085a[] b = g.m46652b();
        int i = 0;
        for (C7083d.C7085a aVar : b) {
            i += aVar.m46655a();
        }
        C7081b[] bVarArr = new C7081b[i];
        int length = b.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            C7083d.C7085a aVar2 = b[i2];
            int i4 = i3;
            for (int i5 = 0; i5 < aVar2.m46655a(); i5++) {
                int b2 = aVar2.m46654b();
                i4++;
                bVarArr[i4] = new C7081b(b2, new byte[g.m46653a() + b2]);
            }
            i2++;
            i3 = i4;
        }
        int length2 = bVarArr[0].f23305b.length - g.m46653a();
        int i6 = length2 - 1;
        int i7 = 0;
        int i8 = 0;
        while (i7 < i6) {
            int i9 = i8;
            for (int i10 = 0; i10 < i3; i10++) {
                i9++;
                bVarArr[i10].f23305b[i7] = bArr[i9];
            }
            i7++;
            i8 = i9;
        }
        boolean z = dVar.m46664a() == 24;
        int i11 = z ? 8 : i3;
        int i12 = i8;
        for (int i13 = 0; i13 < i11; i13++) {
            i12++;
            bVarArr[i13].f23305b[i6] = bArr[i12];
        }
        int length3 = bVarArr[0].f23305b.length;
        while (length2 < length3) {
            for (int i14 = 0; i14 < i3; i14++) {
                int i15 = z ? (i14 + 8) % i3 : i14;
                i12++;
                bVarArr[i15].f23305b[(!z || i15 <= 7) ? length2 : length2 - 1] = bArr[i12];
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
    public int m46670a() {
        return this.f23304a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public byte[] m46668b() {
        return this.f23305b;
    }
}
