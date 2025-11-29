package e.j.b.s;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.NotFoundException;
import e.j.b.o.a;

/* compiled from: EAN13Reader.java */
/* loaded from: classes.dex */
public final class h extends x {
    public static final int[] j = {0, 11, 13, 14, 19, 25, 28, 21, 22, 26};

    /* renamed from: i  reason: collision with root package name */
    public final int[] f11224i = new int[4];

    @Override // e.j.b.s.x
    public int a(a aVar, int[] iArr, StringBuilder sb) throws NotFoundException {
        int[] iArr2 = this.f11224i;
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        iArr2[3] = 0;
        int c2 = aVar.c();
        int i2 = iArr[1];
        int i3 = 0;
        int i4 = 0;
        while (i3 < 6 && i2 < c2) {
            int a2 = x.a(aVar, iArr2, i2, x.f11252h);
            sb.append((char) ((a2 % 10) + 48));
            int i5 = i2;
            for (int i6 : iArr2) {
                i5 += i6;
            }
            if (a2 >= 10) {
                i4 = (1 << (5 - i3)) | i4;
            }
            i3++;
            i2 = i5;
        }
        a(sb, i4);
        int i7 = x.a(aVar, i2, true, x.f11249e)[1];
        int i8 = 0;
        while (i8 < 6 && i7 < c2) {
            sb.append((char) (x.a(aVar, iArr2, i7, x.f11251g) + 48));
            int i9 = i7;
            for (int i10 : iArr2) {
                i9 += i10;
            }
            i8++;
            i7 = i9;
        }
        return i7;
    }

    @Override // e.j.b.s.x
    public BarcodeFormat a() {
        return BarcodeFormat.EAN_13;
    }

    public static void a(StringBuilder sb, int i2) throws NotFoundException {
        for (int i3 = 0; i3 < 10; i3++) {
            if (i2 == j[i3]) {
                sb.insert(0, (char) (i3 + 48));
                return;
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }
}
