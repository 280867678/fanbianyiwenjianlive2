package p067e.p170j.p222b.p235s;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.NotFoundException;
import p067e.p170j.p222b.p226o.BitArray;

/* renamed from: e.j.b.s.h */
/* loaded from: classes.dex */
public final class EAN13Reader extends UPCEANReader {

    /* renamed from: j */
    public static final int[] f16865j = {0, 11, 13, 14, 19, 25, 28, 21, 22, 26};

    /* renamed from: i */
    public final int[] f16866i = new int[4];

    @Override // p067e.p170j.p222b.p235s.UPCEANReader
    /* renamed from: a */
    public int mo5456a(BitArray aVar, int[] iArr, StringBuilder sb) throws NotFoundException {
        int[] iArr2 = this.f16866i;
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        iArr2[3] = 0;
        int c = aVar.m5830c();
        int i = iArr[1];
        int i2 = 0;
        int i3 = 0;
        while (i2 < 6 && i < c) {
            int a = UPCEANReader.m5462a(aVar, iArr2, i, UPCEANReader.f16894h);
            sb.append((char) ((a % 10) + 48));
            int i4 = i;
            for (int i5 : iArr2) {
                i4 += i5;
            }
            if (a >= 10) {
                i3 = (1 << (5 - i2)) | i3;
            }
            i2++;
            i = i4;
        }
        m5496a(sb, i3);
        int i6 = UPCEANReader.m5464a(aVar, i, true, UPCEANReader.f16891e)[1];
        int i7 = 0;
        while (i7 < 6 && i6 < c) {
            sb.append((char) (UPCEANReader.m5462a(aVar, iArr2, i6, UPCEANReader.f16893g) + 48));
            int i8 = i6;
            for (int i9 : iArr2) {
                i8 += i9;
            }
            i7++;
            i6 = i8;
        }
        return i6;
    }

    @Override // p067e.p170j.p222b.p235s.UPCEANReader
    /* renamed from: a */
    public BarcodeFormat mo5458a() {
        return BarcodeFormat.EAN_13;
    }

    /* renamed from: a */
    public static void m5496a(StringBuilder sb, int i) throws NotFoundException {
        for (int i2 = 0; i2 < 10; i2++) {
            if (i == f16865j[i2]) {
                sb.insert(0, (char) (i2 + 48));
                return;
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }
}
