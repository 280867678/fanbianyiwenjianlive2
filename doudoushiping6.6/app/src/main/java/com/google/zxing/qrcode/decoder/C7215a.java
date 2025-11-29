package com.google.zxing.qrcode.decoder;

import com.google.zxing.FormatException;
import com.google.zxing.common.C7061b;

/* renamed from: com.google.zxing.qrcode.decoder.a */
/* loaded from: classes4.dex */
final class C7215a {

    /* renamed from: a */
    private final C7061b f23804a;

    /* renamed from: b */
    private C7222g f23805b;

    /* renamed from: c */
    private C7220e f23806c;

    /* renamed from: d */
    private boolean f23807d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7215a(C7061b bVar) throws FormatException {
        int g = bVar.m46775g();
        if (g < 21 || (g & 3) != 1) {
            throw FormatException.getFormatInstance();
        }
        this.f23804a = bVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public C7220e m46069a() throws FormatException {
        C7220e eVar = this.f23806c;
        if (eVar != null) {
            return eVar;
        }
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < 6; i3++) {
            i2 = m46068a(i3, 8, i2);
        }
        int a = m46068a(8, 7, m46068a(8, 8, m46068a(7, 8, i2)));
        for (int i4 = 5; i4 >= 0; i4--) {
            a = m46068a(8, i4, a);
        }
        int g = this.f23804a.m46775g();
        int i5 = g - 7;
        for (int i6 = g - 1; i6 >= i5; i6--) {
            i = m46068a(8, i6, i);
        }
        for (int i7 = g - 8; i7 < g; i7++) {
            i = m46068a(i7, 8, i);
        }
        this.f23806c = C7220e.m46042b(a, i);
        C7220e eVar2 = this.f23806c;
        if (eVar2 != null) {
            return eVar2;
        }
        throw FormatException.getFormatInstance();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public C7222g m46066b() throws FormatException {
        C7222g gVar = this.f23805b;
        if (gVar != null) {
            return gVar;
        }
        int g = this.f23804a.m46775g();
        int i = (g - 17) / 4;
        if (i <= 6) {
            return C7222g.m46034b(i);
        }
        int i2 = g - 11;
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 5; i5 >= 0; i5--) {
            for (int i6 = g - 9; i6 >= i2; i6--) {
                i4 = m46068a(i6, i5, i4);
            }
        }
        C7222g c = C7222g.m46032c(i4);
        if (c == null || c.m46031d() != g) {
            for (int i7 = 5; i7 >= 0; i7--) {
                for (int i8 = g - 9; i8 >= i2; i8--) {
                    i3 = m46068a(i7, i8, i3);
                }
            }
            C7222g c2 = C7222g.m46032c(i3);
            if (c2 == null || c2.m46031d() != g) {
                throw FormatException.getFormatInstance();
            }
            this.f23805b = c2;
            return c2;
        }
        this.f23805b = c;
        return c;
    }

    /* renamed from: a */
    private int m46068a(int i, int i2, int i3) {
        return this.f23807d ? this.f23804a.m46793a(i2, i) : this.f23804a.m46793a(i, i2) ? (i3 << 1) | 1 : i3 << 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public byte[] m46065c() throws FormatException {
        C7220e a = m46069a();
        C7222g b = m46066b();
        DataMask dataMask = DataMask.values()[a.m46043b()];
        int g = this.f23804a.m46775g();
        dataMask.unmaskBitMatrix(this.f23804a, g);
        C7061b e = b.m46030e();
        byte[] bArr = new byte[b.m46033c()];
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
            int i6 = i5;
            int i7 = i4;
            int i8 = i3;
            int i9 = 0;
            while (i9 < g) {
                int i10 = z ? i - i9 : i9;
                int i11 = i6;
                int i12 = i7;
                int i13 = i8;
                for (int i14 = 0; i14 < 2; i14++) {
                    int i15 = i2 - i14;
                    if (!e.m46793a(i15, i10)) {
                        i12++;
                        int i16 = i11 << 1;
                        int i17 = this.f23804a.m46793a(i15, i10) ? i16 | 1 : i16;
                        if (i12 == 8) {
                            i13++;
                            bArr[i13] = (byte) i17;
                            i12 = 0;
                            i11 = 0;
                        } else {
                            i11 = i17;
                        }
                    }
                }
                i9++;
                i8 = i13;
                i7 = i12;
                i6 = i11;
            }
            z = !z;
            i2 -= 2;
            i3 = i8;
            i4 = i7;
            i5 = i6;
        }
        if (i3 == b.m46033c()) {
            return bArr;
        }
        throw FormatException.getFormatInstance();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public void m46064d() {
        if (this.f23806c != null) {
            DataMask.values()[this.f23806c.m46043b()].unmaskBitMatrix(this.f23804a, this.f23804a.m46775g());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m46067a(boolean z) {
        this.f23805b = null;
        this.f23806c = null;
        this.f23807d = z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public void m46063e() {
        int i = 0;
        while (i < this.f23804a.m46776f()) {
            int i2 = i + 1;
            for (int i3 = i2; i3 < this.f23804a.m46775g(); i3++) {
                if (this.f23804a.m46793a(i, i3) != this.f23804a.m46793a(i3, i)) {
                    this.f23804a.m46778d(i3, i);
                    this.f23804a.m46778d(i, i3);
                }
            }
            i = i2;
        }
    }
}
