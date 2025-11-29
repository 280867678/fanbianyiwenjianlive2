package com.google.zxing.qrcode.decoder;

import com.google.zxing.FormatException;
import com.google.zxing.common.BitMatrix;

/* compiled from: BitMatrixParser.java */
/* renamed from: com.google.zxing.qrcode.decoder.a */
/* loaded from: classes.dex */
final class C4299a {

    /* renamed from: a */
    private final BitMatrix f24478a;

    /* renamed from: b */
    private C4312h f24479b;

    /* renamed from: c */
    private FormatInformation f24480c;

    /* renamed from: d */
    private boolean f24481d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C4299a(BitMatrix bVar) throws FormatException {
        int g = bVar.m13086g();
        if (g < 21 || (g & 3) != 1) {
            throw FormatException.getFormatInstance();
        }
        this.f24478a = bVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public FormatInformation m12331a() throws FormatException {
        FormatInformation fVar = this.f24480c;
        if (fVar != null) {
            return fVar;
        }
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < 6; i3++) {
            i2 = m12330a(i3, 8, i2);
        }
        int a = m12330a(8, 7, m12330a(8, 8, m12330a(7, 8, i2)));
        for (int i4 = 5; i4 >= 0; i4--) {
            a = m12330a(8, i4, a);
        }
        int g = this.f24478a.m13086g();
        int i5 = g - 7;
        for (int i6 = g - 1; i6 >= i5; i6--) {
            i = m12330a(8, i6, i);
        }
        for (int i7 = g - 8; i7 < g; i7++) {
            i = m12330a(i7, 8, i);
        }
        this.f24480c = FormatInformation.m12302b(a, i);
        FormatInformation fVar2 = this.f24480c;
        if (fVar2 != null) {
            return fVar2;
        }
        throw FormatException.getFormatInstance();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public C4312h m12328b() throws FormatException {
        C4312h hVar = this.f24479b;
        if (hVar != null) {
            return hVar;
        }
        int g = this.f24478a.m13086g();
        int i = (g - 17) / 4;
        if (i <= 6) {
            return C4312h.m12294b(i);
        }
        int i2 = g - 11;
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 5; i5 >= 0; i5--) {
            for (int i6 = g - 9; i6 >= i2; i6--) {
                i4 = m12330a(i6, i5, i4);
            }
        }
        C4312h c = C4312h.m12292c(i4);
        if (c == null || c.m12291d() != g) {
            for (int i7 = 5; i7 >= 0; i7--) {
                for (int i8 = g - 9; i8 >= i2; i8--) {
                    i3 = m12330a(i7, i8, i3);
                }
            }
            C4312h c2 = C4312h.m12292c(i3);
            if (c2 == null || c2.m12291d() != g) {
                throw FormatException.getFormatInstance();
            }
            this.f24479b = c2;
            return c2;
        }
        this.f24479b = c;
        return c;
    }

    /* renamed from: a */
    private int m12330a(int i, int i2, int i3) {
        return this.f24481d ? this.f24478a.m13104a(i2, i) : this.f24478a.m13104a(i, i2) ? (i3 << 1) | 1 : i3 << 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public byte[] m12327c() throws FormatException {
        FormatInformation a = m12331a();
        C4312h b = m12328b();
        DataMask cVar = DataMask.values()[a.m12303b()];
        int g = this.f24478a.m13086g();
        cVar.m12321a(this.f24478a, g);
        BitMatrix e = b.m12290e();
        byte[] bArr = new byte[b.m12293c()];
        int i = g - 1;
        int i2 = i;
        int i3 = 0;
        boolean z = true;
        int i4 = 0;
        int i5 = 0;
        while (i2 > 0) {
            if (i2 == 6) {
                i2--;
            }
            int i6 = i3;
            int i7 = 0;
            while (i7 < g) {
                int i8 = z ? i - i7 : i7;
                int i9 = i5;
                int i10 = i4;
                int i11 = i6;
                for (int i12 = 0; i12 < 2; i12++) {
                    int i13 = i2 - i12;
                    if (!e.m13104a(i13, i8)) {
                        i10++;
                        int i14 = i9 << 1;
                        int i15 = this.f24478a.m13104a(i13, i8) ? i14 | 1 : i14;
                        if (i10 == 8) {
                            i11++;
                            bArr[i11] = (byte) i15;
                            i10 = 0;
                            i9 = 0;
                        } else {
                            i9 = i15;
                        }
                    }
                }
                i7++;
                i6 = i11;
                i4 = i10;
                i5 = i9;
            }
            z = !z;
            i2 -= 2;
            i3 = i6;
            i4 = i4;
            i5 = i5;
        }
        if (i3 == b.m12293c()) {
            return bArr;
        }
        throw FormatException.getFormatInstance();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public void m12326d() {
        if (this.f24480c != null) {
            DataMask.values()[this.f24480c.m12303b()].m12321a(this.f24478a, this.f24478a.m13086g());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m12329a(boolean z) {
        this.f24479b = null;
        this.f24480c = null;
        this.f24481d = z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public void m12325e() {
        int i = 0;
        while (i < this.f24478a.m13087f()) {
            int i2 = i + 1;
            for (int i3 = i2; i3 < this.f24478a.m13086g(); i3++) {
                if (this.f24478a.m13104a(i, i3) != this.f24478a.m13104a(i3, i)) {
                    this.f24478a.m13089d(i3, i);
                    this.f24478a.m13089d(i, i3);
                }
            }
            i = i2;
        }
    }
}
