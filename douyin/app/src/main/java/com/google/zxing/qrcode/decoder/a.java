package com.google.zxing.qrcode.decoder;

import com.google.zxing.FormatException;
import com.google.zxing.common.b;

/* compiled from: BitMatrixParser.java */
/* loaded from: classes2.dex */
final class a {

    /* renamed from: a  reason: collision with root package name */
    private final b f7517a;

    /* renamed from: b  reason: collision with root package name */
    private h f7518b;

    /* renamed from: c  reason: collision with root package name */
    private f f7519c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f7520d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(b bVar) throws FormatException {
        int f = bVar.f();
        if (f < 21 || (f & 3) != 1) {
            throw FormatException.getFormatInstance();
        }
        this.f7517a = bVar;
    }

    private int a(int i, int i2, int i3) {
        return this.f7520d ? this.f7517a.b(i2, i) : this.f7517a.b(i, i2) ? (i3 << 1) | 1 : i3 << 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public byte[] b() throws FormatException {
        f c2 = c();
        h d2 = d();
        c cVar = c.values()[c2.a()];
        int f = this.f7517a.f();
        cVar.a(this.f7517a, f);
        b a2 = d2.a();
        byte[] bArr = new byte[d2.d()];
        int i = f - 1;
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
            while (i7 < f) {
                int i8 = z ? i - i7 : i7;
                int i9 = i5;
                int i10 = i4;
                int i11 = i6;
                for (int i12 = 0; i12 < 2; i12++) {
                    int i13 = i2 - i12;
                    if (!a2.b(i13, i8)) {
                        i10++;
                        int i14 = i9 << 1;
                        int i15 = this.f7517a.b(i13, i8) ? i14 | 1 : i14;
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
        if (i3 == d2.d()) {
            return bArr;
        }
        throw FormatException.getFormatInstance();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public f c() throws FormatException {
        f fVar = this.f7519c;
        if (fVar != null) {
            return fVar;
        }
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < 6; i3++) {
            i2 = a(i3, 8, i2);
        }
        int a2 = a(8, 7, a(8, 8, a(7, 8, i2)));
        for (int i4 = 5; i4 >= 0; i4--) {
            a2 = a(8, i4, a2);
        }
        int f = this.f7517a.f();
        int i5 = f - 7;
        for (int i6 = f - 1; i6 >= i5; i6--) {
            i = a(8, i6, i);
        }
        for (int i7 = f - 8; i7 < f; i7++) {
            i = a(i7, 8, i);
        }
        this.f7519c = f.a(a2, i);
        f fVar2 = this.f7519c;
        if (fVar2 != null) {
            return fVar2;
        }
        throw FormatException.getFormatInstance();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public h d() throws FormatException {
        h hVar = this.f7518b;
        if (hVar != null) {
            return hVar;
        }
        int f = this.f7517a.f();
        int i = (f - 17) / 4;
        if (i <= 6) {
            return h.c(i);
        }
        int i2 = f - 11;
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 5; i5 >= 0; i5--) {
            for (int i6 = f - 9; i6 >= i2; i6--) {
                i4 = a(i6, i5, i4);
            }
        }
        h a2 = h.a(i4);
        if (a2 == null || a2.c() != f) {
            for (int i7 = 5; i7 >= 0; i7--) {
                for (int i8 = f - 9; i8 >= i2; i8--) {
                    i3 = a(i7, i8, i3);
                }
            }
            h a3 = h.a(i3);
            if (a3 == null || a3.c() != f) {
                throw FormatException.getFormatInstance();
            }
            this.f7518b = a3;
            return a3;
        }
        this.f7518b = a2;
        return a2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void e() {
        if (this.f7519c != null) {
            c.values()[this.f7519c.a()].a(this.f7517a, this.f7517a.f());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(boolean z) {
        this.f7518b = null;
        this.f7519c = null;
        this.f7520d = z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a() {
        int i = 0;
        while (i < this.f7517a.i()) {
            int i2 = i + 1;
            for (int i3 = i2; i3 < this.f7517a.f(); i3++) {
                if (this.f7517a.b(i, i3) != this.f7517a.b(i3, i)) {
                    this.f7517a.a(i3, i);
                    this.f7517a.a(i, i3);
                }
            }
            i = i2;
        }
    }
}
