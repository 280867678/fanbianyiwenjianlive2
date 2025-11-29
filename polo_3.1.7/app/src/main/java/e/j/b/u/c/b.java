package e.j.b.u.c;

import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import e.j.b.u.c.g;

/* compiled from: DataBlock.java */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    public final int f11337a;

    /* renamed from: b  reason: collision with root package name */
    public final byte[] f11338b;

    public b(int i2, byte[] bArr) {
        this.f11337a = i2;
        this.f11338b = bArr;
    }

    public static b[] a(byte[] bArr, g gVar, ErrorCorrectionLevel errorCorrectionLevel) {
        if (bArr.length == gVar.d()) {
            g.b a2 = gVar.a(errorCorrectionLevel);
            g.a[] a3 = a2.a();
            int i2 = 0;
            for (g.a aVar : a3) {
                i2 += aVar.a();
            }
            b[] bVarArr = new b[i2];
            int length = a3.length;
            int i3 = 0;
            int i4 = 0;
            while (i3 < length) {
                g.a aVar2 = a3[i3];
                int i5 = i4;
                for (int i6 = 0; i6 < aVar2.a(); i6++) {
                    int b2 = aVar2.b();
                    i5++;
                    bVarArr[i5] = new b(b2, new byte[a2.b() + b2]);
                }
                i3++;
                i4 = i5;
            }
            int length2 = bVarArr[0].f11338b.length;
            int length3 = bVarArr.length - 1;
            while (length3 >= 0 && bVarArr[length3].f11338b.length != length2) {
                length3--;
            }
            int i7 = length3 + 1;
            int b3 = length2 - a2.b();
            int i8 = 0;
            int i9 = 0;
            while (i8 < b3) {
                int i10 = i9;
                for (int i11 = 0; i11 < i4; i11++) {
                    i10++;
                    bVarArr[i11].f11338b[i8] = bArr[i10];
                }
                i8++;
                i9 = i10;
            }
            for (int i12 = i7; i12 < i4; i12++) {
                i9++;
                bVarArr[i12].f11338b[b3] = bArr[i9];
            }
            int length4 = bVarArr[0].f11338b.length;
            while (b3 < length4) {
                int i13 = 0;
                while (i13 < i4) {
                    i9++;
                    bVarArr[i13].f11338b[i13 < i7 ? b3 : b3 + 1] = bArr[i9];
                    i13++;
                }
                b3++;
                i9 = i9;
            }
            return bVarArr;
        }
        throw new IllegalArgumentException();
    }

    public int b() {
        return this.f11337a;
    }

    public byte[] a() {
        return this.f11338b;
    }
}
