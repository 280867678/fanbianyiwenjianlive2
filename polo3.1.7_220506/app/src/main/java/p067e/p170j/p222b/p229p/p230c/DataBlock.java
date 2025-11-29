package p067e.p170j.p222b.p229p.p230c;

import p067e.p170j.p222b.p229p.p230c.Version;

/* renamed from: e.j.b.p.c.b */
/* loaded from: classes.dex */
public final class DataBlock {

    /* renamed from: a */
    public final int f16738a;

    /* renamed from: b */
    public final byte[] f16739b;

    public DataBlock(int i, byte[] bArr) {
        this.f16738a = i;
        this.f16739b = bArr;
    }

    /* renamed from: a */
    public static DataBlock[] m5721a(byte[] bArr, Version dVar) {
        Version.C4677c c = dVar.m5714c();
        Version.C4676b[] a = c.m5706a();
        int i = 0;
        for (Version.C4676b bVar : a) {
            i += bVar.m5708a();
        }
        DataBlock[] bVarArr = new DataBlock[i];
        int length = a.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            Version.C4676b bVar2 = a[i2];
            int i4 = i3;
            for (int i5 = 0; i5 < bVar2.m5708a(); i5++) {
                int b = bVar2.m5707b();
                i4++;
                bVarArr[i4] = new DataBlock(b, new byte[c.m5705b() + b]);
            }
            i2++;
            i3 = i4;
        }
        int length2 = bVarArr[0].f16739b.length - c.m5705b();
        int i6 = length2 - 1;
        int i7 = 0;
        int i8 = 0;
        while (i7 < i6) {
            int i9 = i8;
            for (int i10 = 0; i10 < i3; i10++) {
                i9++;
                bVarArr[i10].f16739b[i7] = bArr[i9];
            }
            i7++;
            i8 = i9;
        }
        boolean z = dVar.m5710g() == 24;
        int i11 = z ? 8 : i3;
        int i12 = i8;
        for (int i13 = 0; i13 < i11; i13++) {
            i12++;
            bVarArr[i13].f16739b[i6] = bArr[i12];
        }
        int length3 = bVarArr[0].f16739b.length;
        while (length2 < length3) {
            for (int i14 = 0; i14 < i3; i14++) {
                int i15 = z ? (i14 + 8) % i3 : i14;
                i12++;
                bVarArr[i15].f16739b[(!z || i15 <= 7) ? length2 : length2 - 1] = bArr[i12];
            }
            length2++;
        }
        if (i12 == bArr.length) {
            return bVarArr;
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: b */
    public int m5720b() {
        return this.f16738a;
    }

    /* renamed from: a */
    public byte[] m5722a() {
        return this.f16739b;
    }
}
