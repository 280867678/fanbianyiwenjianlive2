package com.google.zxing.qrcode.decoder;

import com.google.zxing.FormatException;
import com.google.zxing.common.BitMatrix;

/* compiled from: BitMatrixParser.java */
/* renamed from: com.google.zxing.qrcode.decoder.a */
/* loaded from: classes2.dex */
final class C4662a {

    /* renamed from: a */
    private final BitMatrix f26504a;

    /* renamed from: b */
    private C4675h f26505b;

    /* renamed from: c */
    private FormatInformation f26506c;

    /* renamed from: d */
    private boolean f26507d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C4662a(BitMatrix bVar) throws FormatException {
        int g = bVar.m15671g();
        if (g < 21 || (g & 3) != 1) {
            throw FormatException.getFormatInstance();
        }
        this.f26504a = bVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public FormatInformation m14916a() throws FormatException {
        FormatInformation fVar = this.f26506c;
        if (fVar != null) {
            return fVar;
        }
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < 6; i3++) {
            i2 = m14915a(i3, 8, i2);
        }
        int a = m14915a(8, 7, m14915a(8, 8, m14915a(7, 8, i2)));
        for (int i4 = 5; i4 >= 0; i4--) {
            a = m14915a(8, i4, a);
        }
        int g = this.f26504a.m15671g();
        int i5 = g - 7;
        for (int i6 = g - 1; i6 >= i5; i6--) {
            i = m14915a(8, i6, i);
        }
        for (int i7 = g - 8; i7 < g; i7++) {
            i = m14915a(i7, 8, i);
        }
        this.f26506c = FormatInformation.m14887b(a, i);
        FormatInformation fVar2 = this.f26506c;
        if (fVar2 != null) {
            return fVar2;
        }
        throw FormatException.getFormatInstance();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public C4675h m14913b() throws FormatException {
        C4675h hVar = this.f26505b;
        if (hVar != null) {
            return hVar;
        }
        int g = this.f26504a.m15671g();
        int i = (g - 17) / 4;
        if (i <= 6) {
            return C4675h.m14879b(i);
        }
        int i2 = g - 11;
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 5; i5 >= 0; i5--) {
            for (int i6 = g - 9; i6 >= i2; i6--) {
                i4 = m14915a(i6, i5, i4);
            }
        }
        C4675h c = C4675h.m14877c(i4);
        if (c == null || c.m14876d() != g) {
            for (int i7 = 5; i7 >= 0; i7--) {
                for (int i8 = g - 9; i8 >= i2; i8--) {
                    i3 = m14915a(i7, i8, i3);
                }
            }
            C4675h c2 = C4675h.m14877c(i3);
            if (c2 == null || c2.m14876d() != g) {
                throw FormatException.getFormatInstance();
            }
            this.f26505b = c2;
            return c2;
        }
        this.f26505b = c;
        return c;
    }

    /* renamed from: a */
    private int m14915a(int i, int i2, int i3) {
        return this.f26507d ? this.f26504a.m15689a(i2, i) : this.f26504a.m15689a(i, i2) ? (i3 << 1) | 1 : i3 << 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public byte[] m14912c() throws FormatException {
        FormatInformation a = m14916a();
        C4675h b = m14913b();
        DataMask cVar = DataMask.values()[a.m14888b()];
        int g = this.f26504a.m15671g();
        cVar.m14906a(this.f26504a, g);
        BitMatrix e = b.m14875e();
        byte[] bArr = new byte[b.m14878c()];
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
                    if (!e.m15689a(i13, i8)) {
                        i10++;
                        int i14 = i9 << 1;
                        int i15 = this.f26504a.m15689a(i13, i8) ? i14 | 1 : i14;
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
        if (i3 == b.m14878c()) {
            return bArr;
        }
        throw FormatException.getFormatInstance();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public void m14911d() {
        if (this.f26506c != null) {
            DataMask.values()[this.f26506c.m14888b()].m14906a(this.f26504a, this.f26504a.m15671g());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m14914a(boolean z) {
        this.f26505b = null;
        this.f26506c = null;
        this.f26507d = z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public void m14910e() {
        int i = 0;
        while (i < this.f26504a.m15672f()) {
            int i2 = i + 1;
            for (int i3 = i2; i3 < this.f26504a.m15671g(); i3++) {
                if (this.f26504a.m15689a(i, i3) != this.f26504a.m15689a(i3, i)) {
                    this.f26504a.m15674d(i3, i);
                    this.f26504a.m15674d(i, i3);
                }
            }
            i = i2;
        }
    }
}
