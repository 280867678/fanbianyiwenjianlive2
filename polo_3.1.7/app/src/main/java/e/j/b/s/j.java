package e.j.b.s;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.NotFoundException;
import e.j.b.o.a;

/* compiled from: EAN8Reader.java */
/* loaded from: classes.dex */
public final class j extends x {

    /* renamed from: i  reason: collision with root package name */
    public final int[] f11225i = new int[4];

    @Override // e.j.b.s.x
    public int a(a aVar, int[] iArr, StringBuilder sb) throws NotFoundException {
        int[] iArr2 = this.f11225i;
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        iArr2[3] = 0;
        int c2 = aVar.c();
        int i2 = iArr[1];
        int i3 = 0;
        while (i3 < 4 && i2 < c2) {
            sb.append((char) (x.a(aVar, iArr2, i2, x.f11251g) + 48));
            int i4 = i2;
            for (int i5 : iArr2) {
                i4 += i5;
            }
            i3++;
            i2 = i4;
        }
        int i6 = x.a(aVar, i2, true, x.f11249e)[1];
        int i7 = 0;
        while (i7 < 4 && i6 < c2) {
            sb.append((char) (x.a(aVar, iArr2, i6, x.f11251g) + 48));
            int i8 = i6;
            for (int i9 : iArr2) {
                i8 += i9;
            }
            i7++;
            i6 = i8;
        }
        return i6;
    }

    @Override // e.j.b.s.x
    public BarcodeFormat a() {
        return BarcodeFormat.EAN_8;
    }
}
