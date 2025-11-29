package e.j.b.u.c;

import com.google.zxing.FormatException;
import com.google.zxing.qrcode.decoder.DataMask;
import e.j.b.o.b;

/* compiled from: BitMatrixParser.java */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public final b f11333a;

    /* renamed from: b  reason: collision with root package name */
    public g f11334b;

    /* renamed from: c  reason: collision with root package name */
    public e f11335c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f11336d;

    public a(b bVar) throws FormatException {
        int d2 = bVar.d();
        if (d2 < 21 || (d2 & 3) != 1) {
            throw FormatException.getFormatInstance();
        }
        this.f11333a = bVar;
    }

    public final int a(int i2, int i3, int i4) {
        return this.f11336d ? this.f11333a.b(i3, i2) : this.f11333a.b(i2, i3) ? (i4 << 1) | 1 : i4 << 1;
    }

    public byte[] b() throws FormatException {
        e c2 = c();
        g d2 = d();
        DataMask dataMask = DataMask.values()[c2.a()];
        int d3 = this.f11333a.d();
        dataMask.unmaskBitMatrix(this.f11333a, d3);
        b a2 = d2.a();
        byte[] bArr = new byte[d2.d()];
        int i2 = d3 - 1;
        int i3 = i2;
        int i4 = 0;
        boolean z = true;
        int i5 = 0;
        int i6 = 0;
        while (i3 > 0) {
            if (i3 == 6) {
                i3--;
            }
            int i7 = i4;
            int i8 = 0;
            while (i8 < d3) {
                int i9 = z ? i2 - i8 : i8;
                int i10 = i6;
                int i11 = i5;
                int i12 = i7;
                for (int i13 = 0; i13 < 2; i13++) {
                    int i14 = i3 - i13;
                    if (!a2.b(i14, i9)) {
                        i11++;
                        int i15 = i10 << 1;
                        int i16 = this.f11333a.b(i14, i9) ? i15 | 1 : i15;
                        if (i11 == 8) {
                            i12++;
                            bArr[i12] = (byte) i16;
                            i11 = 0;
                            i10 = 0;
                        } else {
                            i10 = i16;
                        }
                    }
                }
                i8++;
                i7 = i12;
                i5 = i11;
                i6 = i10;
            }
            z = !z;
            i3 -= 2;
            i4 = i7;
            i5 = i5;
            i6 = i6;
        }
        if (i4 == d2.d()) {
            return bArr;
        }
        throw FormatException.getFormatInstance();
    }

    public e c() throws FormatException {
        e eVar = this.f11335c;
        if (eVar != null) {
            return eVar;
        }
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < 6; i4++) {
            i3 = a(i4, 8, i3);
        }
        int a2 = a(8, 7, a(8, 8, a(7, 8, i3)));
        for (int i5 = 5; i5 >= 0; i5--) {
            a2 = a(8, i5, a2);
        }
        int d2 = this.f11333a.d();
        int i6 = d2 - 7;
        for (int i7 = d2 - 1; i7 >= i6; i7--) {
            i2 = a(8, i7, i2);
        }
        for (int i8 = d2 - 8; i8 < d2; i8++) {
            i2 = a(i8, 8, i2);
        }
        this.f11335c = e.a(a2, i2);
        e eVar2 = this.f11335c;
        if (eVar2 != null) {
            return eVar2;
        }
        throw FormatException.getFormatInstance();
    }

    public g d() throws FormatException {
        g gVar = this.f11334b;
        if (gVar != null) {
            return gVar;
        }
        int d2 = this.f11333a.d();
        int i2 = (d2 - 17) / 4;
        if (i2 <= 6) {
            return g.c(i2);
        }
        int i3 = d2 - 11;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 5; i6 >= 0; i6--) {
            for (int i7 = d2 - 9; i7 >= i3; i7--) {
                i5 = a(i7, i6, i5);
            }
        }
        g a2 = g.a(i5);
        if (a2 == null || a2.c() != d2) {
            for (int i8 = 5; i8 >= 0; i8--) {
                for (int i9 = d2 - 9; i9 >= i3; i9--) {
                    i4 = a(i8, i9, i4);
                }
            }
            g a3 = g.a(i4);
            if (a3 == null || a3.c() != d2) {
                throw FormatException.getFormatInstance();
            }
            this.f11334b = a3;
            return a3;
        }
        this.f11334b = a2;
        return a2;
    }

    public void e() {
        if (this.f11335c != null) {
            DataMask.values()[this.f11335c.a()].unmaskBitMatrix(this.f11333a, this.f11333a.d());
        }
    }

    public void a(boolean z) {
        this.f11334b = null;
        this.f11335c = null;
        this.f11336d = z;
    }

    public void a() {
        int i2 = 0;
        while (i2 < this.f11333a.f()) {
            int i3 = i2 + 1;
            for (int i4 = i3; i4 < this.f11333a.d(); i4++) {
                if (this.f11333a.b(i2, i4) != this.f11333a.b(i4, i2)) {
                    this.f11333a.a(i4, i2);
                    this.f11333a.a(i2, i4);
                }
            }
            i2 = i3;
        }
    }
}
