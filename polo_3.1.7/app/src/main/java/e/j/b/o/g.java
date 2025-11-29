package e.j.b.o;

import com.flurry.android.Constants;
import com.google.zxing.NotFoundException;
import e.j.b.a;
import e.j.b.d;

/* compiled from: GlobalHistogramBinarizer.java */
/* loaded from: classes.dex */
public class g extends a {

    /* renamed from: d  reason: collision with root package name */
    public static final byte[] f11068d = new byte[0];

    /* renamed from: b  reason: collision with root package name */
    public byte[] f11069b = f11068d;

    /* renamed from: c  reason: collision with root package name */
    public final int[] f11070c = new int[32];

    public g(d dVar) {
        super(dVar);
    }

    @Override // e.j.b.a
    public a a(int i2, a aVar) throws NotFoundException {
        d c2 = c();
        int c3 = c2.c();
        if (aVar == null || aVar.c() < c3) {
            aVar = new a(c3);
        } else {
            aVar.a();
        }
        a(c3);
        byte[] a2 = c2.a(i2, this.f11069b);
        int[] iArr = this.f11070c;
        for (int i3 = 0; i3 < c3; i3++) {
            int i4 = (a2[i3] & Constants.UNKNOWN) >> 3;
            iArr[i4] = iArr[i4] + 1;
        }
        int a3 = a(iArr);
        if (c3 < 3) {
            for (int i5 = 0; i5 < c3; i5++) {
                if ((a2[i5] & Constants.UNKNOWN) < a3) {
                    aVar.e(i5);
                }
            }
        } else {
            int i6 = a2[0] & Constants.UNKNOWN;
            int i7 = a2[1] & Constants.UNKNOWN;
            int i8 = 1;
            while (i8 < c3 - 1) {
                int i9 = i8 + 1;
                int i10 = a2[i9] & Constants.UNKNOWN;
                if ((((i7 << 2) - i6) - i10) / 2 < a3) {
                    aVar.e(i8);
                }
                i6 = i7;
                i8 = i9;
                i7 = i10;
            }
        }
        return aVar;
    }

    @Override // e.j.b.a
    public b a() throws NotFoundException {
        d c2 = c();
        int c3 = c2.c();
        int a2 = c2.a();
        b bVar = new b(c3, a2);
        a(c3);
        int[] iArr = this.f11070c;
        for (int i2 = 1; i2 < 5; i2++) {
            byte[] a3 = c2.a((a2 * i2) / 5, this.f11069b);
            int i3 = (c3 << 2) / 5;
            for (int i4 = c3 / 5; i4 < i3; i4++) {
                int i5 = (a3[i4] & Constants.UNKNOWN) >> 3;
                iArr[i5] = iArr[i5] + 1;
            }
        }
        int a4 = a(iArr);
        byte[] b2 = c2.b();
        for (int i6 = 0; i6 < a2; i6++) {
            int i7 = i6 * c3;
            for (int i8 = 0; i8 < c3; i8++) {
                if ((b2[i7 + i8] & Constants.UNKNOWN) < a4) {
                    bVar.c(i8, i6);
                }
            }
        }
        return bVar;
    }

    public final void a(int i2) {
        if (this.f11069b.length < i2) {
            this.f11069b = new byte[i2];
        }
        for (int i3 = 0; i3 < 32; i3++) {
            this.f11070c[i3] = 0;
        }
    }

    public static int a(int[] iArr) throws NotFoundException {
        int length = iArr.length;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < length; i5++) {
            if (iArr[i5] > i2) {
                i2 = iArr[i5];
                i4 = i5;
            }
            if (iArr[i5] > i3) {
                i3 = iArr[i5];
            }
        }
        int i6 = 0;
        int i7 = 0;
        for (int i8 = 0; i8 < length; i8++) {
            int i9 = i8 - i4;
            int i10 = iArr[i8] * i9 * i9;
            if (i10 > i7) {
                i6 = i8;
                i7 = i10;
            }
        }
        if (i4 > i6) {
            i4 = i6;
            i6 = i4;
        }
        if (i6 - i4 > length / 16) {
            int i11 = i6 - 1;
            int i12 = i11;
            int i13 = -1;
            while (i11 > i4) {
                int i14 = i11 - i4;
                int i15 = i14 * i14 * (i6 - i11) * (i3 - iArr[i11]);
                if (i15 > i13) {
                    i12 = i11;
                    i13 = i15;
                }
                i11--;
            }
            return i12 << 3;
        }
        throw NotFoundException.getNotFoundInstance();
    }
}
