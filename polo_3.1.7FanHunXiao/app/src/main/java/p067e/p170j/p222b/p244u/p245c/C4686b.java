package p067e.p170j.p222b.p244u.p245c;

import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import p067e.p170j.p222b.p244u.p245c.C4690g;

/* compiled from: DataBlock.java */
/* renamed from: e.j.b.u.c.b */
/* loaded from: classes.dex */
public final class C4686b {

    /* renamed from: a */
    public final int f16981a;

    /* renamed from: b */
    public final byte[] f16982b;

    public C4686b(int i, byte[] bArr) {
        this.f16981a = i;
        this.f16982b = bArr;
    }

    /* renamed from: a */
    public static C4686b[] m5262a(byte[] bArr, C4690g gVar, ErrorCorrectionLevel errorCorrectionLevel) {
        if (bArr.length == gVar.m5236d()) {
            C4690g.C4692b a = gVar.m5241a(errorCorrectionLevel);
            C4690g.C4691a[] a2 = a.m5231a();
            int i = 0;
            for (C4690g.C4691a aVar : a2) {
                i += aVar.m5233a();
            }
            C4686b[] bVarArr = new C4686b[i];
            int length = a2.length;
            int i2 = 0;
            int i3 = 0;
            while (i2 < length) {
                C4690g.C4691a aVar2 = a2[i2];
                int i4 = i3;
                for (int i5 = 0; i5 < aVar2.m5233a(); i5++) {
                    int b = aVar2.m5232b();
                    i4++;
                    bVarArr[i4] = new C4686b(b, new byte[a.m5230b() + b]);
                }
                i2++;
                i3 = i4;
            }
            int length2 = bVarArr[0].f16982b.length;
            int length3 = bVarArr.length - 1;
            while (length3 >= 0 && bVarArr[length3].f16982b.length != length2) {
                length3--;
            }
            int i6 = length3 + 1;
            int b2 = length2 - a.m5230b();
            int i7 = 0;
            int i8 = 0;
            while (i7 < b2) {
                int i9 = i8;
                for (int i10 = 0; i10 < i3; i10++) {
                    i9++;
                    bVarArr[i10].f16982b[i7] = bArr[i9];
                }
                i7++;
                i8 = i9;
            }
            for (int i11 = i6; i11 < i3; i11++) {
                i8++;
                bVarArr[i11].f16982b[b2] = bArr[i8];
            }
            int length4 = bVarArr[0].f16982b.length;
            while (b2 < length4) {
                int i12 = 0;
                while (i12 < i3) {
                    i8++;
                    bVarArr[i12].f16982b[i12 < i6 ? b2 : b2 + 1] = bArr[i8];
                    i12++;
                }
                b2++;
                i8 = i8;
            }
            return bVarArr;
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: b */
    public int m5261b() {
        return this.f16981a;
    }

    /* renamed from: a */
    public byte[] m5263a() {
        return this.f16982b;
    }
}
