package p067e.p170j.p222b.p226o;

import com.flurry.android.Constants;
import com.google.zxing.NotFoundException;
import p067e.p170j.p222b.Binarizer;
import p067e.p170j.p222b.LuminanceSource;

/* renamed from: e.j.b.o.g */
/* loaded from: classes.dex */
public class GlobalHistogramBinarizer extends Binarizer {

    /* renamed from: d */
    public static final byte[] f16690d = new byte[0];

    /* renamed from: b */
    public byte[] f16691b = f16690d;

    /* renamed from: c */
    public final int[] f16692c = new int[32];

    public GlobalHistogramBinarizer(LuminanceSource dVar) {
        super(dVar);
    }

    @Override // p067e.p170j.p222b.Binarizer
    /* renamed from: a */
    public BitArray mo5788a(int i, BitArray aVar) throws NotFoundException {
        LuminanceSource c = m5936c();
        int c2 = c.m5925c();
        if (aVar == null || aVar.m5830c() < c2) {
            aVar = new BitArray(c2);
        } else {
            aVar.m5841a();
        }
        m5789a(c2);
        byte[] a = c.mo5918a(i, this.f16691b);
        int[] iArr = this.f16692c;
        for (int i2 = 0; i2 < c2; i2++) {
            int i3 = (a[i2] & Constants.UNKNOWN) >> 3;
            iArr[i3] = iArr[i3] + 1;
        }
        int a2 = m5787a(iArr);
        if (c2 < 3) {
            for (int i4 = 0; i4 < c2; i4++) {
                if ((a[i4] & Constants.UNKNOWN) < a2) {
                    aVar.m5825e(i4);
                }
            }
        } else {
            int i5 = a[0] & Constants.UNKNOWN;
            int i6 = a[1] & Constants.UNKNOWN;
            int i7 = 1;
            while (i7 < c2 - 1) {
                int i8 = i7 + 1;
                int i9 = a[i8] & Constants.UNKNOWN;
                if ((((i6 << 2) - i5) - i9) / 2 < a2) {
                    aVar.m5825e(i7);
                }
                i5 = i6;
                i7 = i8;
                i6 = i9;
            }
        }
        return aVar;
    }

    @Override // p067e.p170j.p222b.Binarizer
    /* renamed from: a */
    public BitMatrix mo5782a() throws NotFoundException {
        LuminanceSource c = m5936c();
        int c2 = c.m5925c();
        int a = c.m5926a();
        BitMatrix bVar = new BitMatrix(c2, a);
        m5789a(c2);
        int[] iArr = this.f16692c;
        for (int i = 1; i < 5; i++) {
            byte[] a2 = c.mo5918a((a * i) / 5, this.f16691b);
            int i2 = (c2 << 2) / 5;
            for (int i3 = c2 / 5; i3 < i2; i3++) {
                int i4 = (a2[i3] & Constants.UNKNOWN) >> 3;
                iArr[i4] = iArr[i4] + 1;
            }
        }
        int a3 = m5787a(iArr);
        byte[] b = c.mo5917b();
        for (int i5 = 0; i5 < a; i5++) {
            int i6 = i5 * c2;
            for (int i7 = 0; i7 < c2; i7++) {
                if ((b[i6 + i7] & Constants.UNKNOWN) < a3) {
                    bVar.m5813c(i7, i5);
                }
            }
        }
        return bVar;
    }

    /* renamed from: a */
    public final void m5789a(int i) {
        if (this.f16691b.length < i) {
            this.f16691b = new byte[i];
        }
        for (int i2 = 0; i2 < 32; i2++) {
            this.f16692c[i2] = 0;
        }
    }

    /* renamed from: a */
    public static int m5787a(int[] iArr) throws NotFoundException {
        int length = iArr.length;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4++) {
            if (iArr[i4] > i) {
                i = iArr[i4];
                i3 = i4;
            }
            if (iArr[i4] > i2) {
                i2 = iArr[i4];
            }
        }
        int i5 = 0;
        int i6 = 0;
        for (int i7 = 0; i7 < length; i7++) {
            int i8 = i7 - i3;
            int i9 = iArr[i7] * i8 * i8;
            if (i9 > i6) {
                i5 = i7;
                i6 = i9;
            }
        }
        if (i3 > i5) {
            i3 = i5;
            i5 = i3;
        }
        if (i5 - i3 > length / 16) {
            int i10 = i5 - 1;
            int i11 = i10;
            int i12 = -1;
            while (i10 > i3) {
                int i13 = i10 - i3;
                int i14 = i13 * i13 * (i5 - i10) * (i2 - iArr[i10]);
                if (i14 > i12) {
                    i11 = i10;
                    i12 = i14;
                }
                i10--;
            }
            return i11 << 3;
        }
        throw NotFoundException.getNotFoundInstance();
    }
}
