package p067e.p170j.p222b.p235s;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.NotFoundException;
import p067e.p170j.p222b.p226o.BitArray;

/* renamed from: e.j.b.s.j */
/* loaded from: classes.dex */
public final class EAN8Reader extends UPCEANReader {

    /* renamed from: i */
    public final int[] f16867i = new int[4];

    @Override // p067e.p170j.p222b.p235s.UPCEANReader
    /* renamed from: a */
    public int mo5456a(BitArray aVar, int[] iArr, StringBuilder sb) throws NotFoundException {
        int[] iArr2 = this.f16867i;
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        iArr2[3] = 0;
        int c = aVar.m5830c();
        int i = iArr[1];
        int i2 = 0;
        while (i2 < 4 && i < c) {
            sb.append((char) (UPCEANReader.m5462a(aVar, iArr2, i, UPCEANReader.f16893g) + 48));
            int i3 = i;
            for (int i4 : iArr2) {
                i3 += i4;
            }
            i2++;
            i = i3;
        }
        int i5 = UPCEANReader.m5464a(aVar, i, true, UPCEANReader.f16891e)[1];
        int i6 = 0;
        while (i6 < 4 && i5 < c) {
            sb.append((char) (UPCEANReader.m5462a(aVar, iArr2, i5, UPCEANReader.f16893g) + 48));
            int i7 = i5;
            for (int i8 : iArr2) {
                i7 += i8;
            }
            i6++;
            i5 = i7;
        }
        return i5;
    }

    @Override // p067e.p170j.p222b.p235s.UPCEANReader
    /* renamed from: a */
    public BarcodeFormat mo5458a() {
        return BarcodeFormat.EAN_8;
    }
}
