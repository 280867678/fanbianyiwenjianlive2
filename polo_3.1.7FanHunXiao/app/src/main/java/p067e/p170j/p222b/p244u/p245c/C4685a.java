package p067e.p170j.p222b.p244u.p245c;

import com.google.zxing.FormatException;
import com.google.zxing.qrcode.decoder.DataMask;
import p067e.p170j.p222b.p226o.BitMatrix;

/* compiled from: BitMatrixParser.java */
/* renamed from: e.j.b.u.c.a */
/* loaded from: classes.dex */
public final class C4685a {

    /* renamed from: a */
    public final BitMatrix f16977a;

    /* renamed from: b */
    public C4690g f16978b;

    /* renamed from: c */
    public FormatInformation f16979c;

    /* renamed from: d */
    public boolean f16980d;

    public C4685a(BitMatrix bVar) throws FormatException {
        int d = bVar.m5812d();
        if (d < 21 || (d & 3) != 1) {
            throw FormatException.getFormatInstance();
        }
        this.f16977a = bVar;
    }

    /* renamed from: a */
    public final int m5269a(int i, int i2, int i3) {
        return this.f16980d ? this.f16977a.m5816b(i2, i) : this.f16977a.m5816b(i, i2) ? (i3 << 1) | 1 : i3 << 1;
    }

    /* renamed from: b */
    public byte[] m5267b() throws FormatException {
        FormatInformation c = m5266c();
        C4690g d = m5265d();
        DataMask dataMask = DataMask.values()[c.m5249a()];
        int d2 = this.f16977a.m5812d();
        dataMask.unmaskBitMatrix(this.f16977a, d2);
        BitMatrix a = d.m5243a();
        byte[] bArr = new byte[d.m5236d()];
        int i = d2 - 1;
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
            while (i7 < d2) {
                int i8 = z ? i - i7 : i7;
                int i9 = i5;
                int i10 = i4;
                int i11 = i6;
                for (int i12 = 0; i12 < 2; i12++) {
                    int i13 = i2 - i12;
                    if (!a.m5816b(i13, i8)) {
                        i10++;
                        int i14 = i9 << 1;
                        int i15 = this.f16977a.m5816b(i13, i8) ? i14 | 1 : i14;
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
        if (i3 == d.m5236d()) {
            return bArr;
        }
        throw FormatException.getFormatInstance();
    }

    /* renamed from: c */
    public FormatInformation m5266c() throws FormatException {
        FormatInformation eVar = this.f16979c;
        if (eVar != null) {
            return eVar;
        }
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < 6; i3++) {
            i2 = m5269a(i3, 8, i2);
        }
        int a = m5269a(8, 7, m5269a(8, 8, m5269a(7, 8, i2)));
        for (int i4 = 5; i4 >= 0; i4--) {
            a = m5269a(8, i4, a);
        }
        int d = this.f16977a.m5812d();
        int i5 = d - 7;
        for (int i6 = d - 1; i6 >= i5; i6--) {
            i = m5269a(8, i6, i);
        }
        for (int i7 = d - 8; i7 < d; i7++) {
            i = m5269a(i7, 8, i);
        }
        this.f16979c = FormatInformation.m5248a(a, i);
        FormatInformation eVar2 = this.f16979c;
        if (eVar2 != null) {
            return eVar2;
        }
        throw FormatException.getFormatInstance();
    }

    /* renamed from: d */
    public C4690g m5265d() throws FormatException {
        C4690g gVar = this.f16978b;
        if (gVar != null) {
            return gVar;
        }
        int d = this.f16977a.m5812d();
        int i = (d - 17) / 4;
        if (i <= 6) {
            return C4690g.m5237c(i);
        }
        int i2 = d - 11;
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 5; i5 >= 0; i5--) {
            for (int i6 = d - 9; i6 >= i2; i6--) {
                i4 = m5269a(i6, i5, i4);
            }
        }
        C4690g a = C4690g.m5242a(i4);
        if (a == null || a.m5238c() != d) {
            for (int i7 = 5; i7 >= 0; i7--) {
                for (int i8 = d - 9; i8 >= i2; i8--) {
                    i3 = m5269a(i7, i8, i3);
                }
            }
            C4690g a2 = C4690g.m5242a(i3);
            if (a2 == null || a2.m5238c() != d) {
                throw FormatException.getFormatInstance();
            }
            this.f16978b = a2;
            return a2;
        }
        this.f16978b = a;
        return a;
    }

    /* renamed from: e */
    public void m5264e() {
        if (this.f16979c != null) {
            DataMask.values()[this.f16979c.m5249a()].unmaskBitMatrix(this.f16977a, this.f16977a.m5812d());
        }
    }

    /* renamed from: a */
    public void m5268a(boolean z) {
        this.f16978b = null;
        this.f16979c = null;
        this.f16980d = z;
    }

    /* renamed from: a */
    public void m5270a() {
        int i = 0;
        while (i < this.f16977a.m5810f()) {
            int i2 = i + 1;
            for (int i3 = i2; i3 < this.f16977a.m5812d(); i3++) {
                if (this.f16977a.m5816b(i, i3) != this.f16977a.m5816b(i3, i)) {
                    this.f16977a.m5822a(i3, i);
                    this.f16977a.m5822a(i, i3);
                }
            }
            i = i2;
        }
    }
}
