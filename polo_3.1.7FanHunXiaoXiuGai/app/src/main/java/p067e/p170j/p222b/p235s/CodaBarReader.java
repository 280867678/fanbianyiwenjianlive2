package p067e.p170j.p222b.p235s;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import java.util.Arrays;
import java.util.Map;
import p067e.p170j.p222b.Result;
import p067e.p170j.p222b.ResultPoint;
import p067e.p170j.p222b.p226o.BitArray;

/* renamed from: e.j.b.s.a */
/* loaded from: classes.dex */
public final class CodaBarReader extends OneDReader {

    /* renamed from: d */
    public static final char[] f16785d = "0123456789-$:/.+ABCD".toCharArray();

    /* renamed from: e */
    public static final int[] f16786e = {3, 6, 9, 96, 18, 66, 33, 36, 48, 72, 12, 24, 69, 81, 84, 21, 26, 41, 11, 14};

    /* renamed from: f */
    public static final char[] f16787f = {'A', 'B', 'C', 'D'};

    /* renamed from: a */
    public final StringBuilder f16788a = new StringBuilder(20);

    /* renamed from: b */
    public int[] f16789b = new int[80];

    /* renamed from: c */
    public int f16790c = 0;

    @Override // p067e.p170j.p222b.p235s.OneDReader
    /* renamed from: a */
    public Result mo5467a(int i, BitArray aVar, Map<DecodeHintType, ?> map) throws NotFoundException {
        Arrays.fill(this.f16789b, 0);
        m5615a(aVar);
        int a = m5617a();
        this.f16788a.setLength(0);
        int i2 = a;
        do {
            int b = m5613b(i2);
            if (b != -1) {
                this.f16788a.append((char) b);
                i2 += 8;
                if (this.f16788a.length() > 1 && m5614a(f16787f, f16785d[b])) {
                    break;
                }
            } else {
                throw NotFoundException.getNotFoundInstance();
            }
        } while (i2 < this.f16790c);
        int i3 = i2 - 1;
        int i4 = this.f16789b[i3];
        int i5 = 0;
        for (int i6 = -8; i6 < -1; i6++) {
            i5 += this.f16789b[i2 + i6];
        }
        if (i2 >= this.f16790c || i4 >= i5 / 2) {
            m5612c(a);
            for (int i7 = 0; i7 < this.f16788a.length(); i7++) {
                StringBuilder sb = this.f16788a;
                sb.setCharAt(i7, f16785d[sb.charAt(i7)]);
            }
            if (m5614a(f16787f, this.f16788a.charAt(0))) {
                StringBuilder sb2 = this.f16788a;
                if (!m5614a(f16787f, sb2.charAt(sb2.length() - 1))) {
                    throw NotFoundException.getNotFoundInstance();
                } else if (this.f16788a.length() > 3) {
                    if (map == null || !map.containsKey(DecodeHintType.RETURN_CODABAR_START_END)) {
                        StringBuilder sb3 = this.f16788a;
                        sb3.deleteCharAt(sb3.length() - 1);
                        this.f16788a.deleteCharAt(0);
                    }
                    int i8 = 0;
                    for (int i9 = 0; i9 < a; i9++) {
                        i8 += this.f16789b[i9];
                    }
                    float f = i8;
                    while (a < i3) {
                        i8 += this.f16789b[a];
                        a++;
                    }
                    float f2 = i;
                    return new Result(this.f16788a.toString(), null, new ResultPoint[]{new ResultPoint(f, f2), new ResultPoint(i8, f2)}, BarcodeFormat.CODABAR);
                } else {
                    throw NotFoundException.getNotFoundInstance();
                }
            } else {
                throw NotFoundException.getNotFoundInstance();
            }
        } else {
            throw NotFoundException.getNotFoundInstance();
        }
    }

    /* renamed from: b */
    public final int m5613b(int i) {
        int i2 = i + 7;
        if (i2 >= this.f16790c) {
            return -1;
        }
        int[] iArr = this.f16789b;
        int i3 = Integer.MAX_VALUE;
        int i4 = 0;
        int i5 = Integer.MAX_VALUE;
        int i6 = 0;
        for (int i7 = i; i7 < i2; i7 += 2) {
            int i8 = iArr[i7];
            if (i8 < i5) {
                i5 = i8;
            }
            if (i8 > i6) {
                i6 = i8;
            }
        }
        int i9 = (i5 + i6) / 2;
        int i10 = 0;
        for (int i11 = i + 1; i11 < i2; i11 += 2) {
            int i12 = iArr[i11];
            if (i12 < i3) {
                i3 = i12;
            }
            if (i12 > i10) {
                i10 = i12;
            }
        }
        int i13 = (i3 + i10) / 2;
        int i14 = 128;
        int i15 = 0;
        for (int i16 = 0; i16 < 7; i16++) {
            i14 >>= 1;
            if (iArr[i + i16] > ((i16 & 1) == 0 ? i9 : i13)) {
                i15 |= i14;
            }
        }
        while (true) {
            int[] iArr2 = f16786e;
            if (i4 >= iArr2.length) {
                return -1;
            }
            if (iArr2[i4] == i15) {
                return i4;
            }
            i4++;
        }
    }

    /* renamed from: c */
    public final void m5612c(int i) throws NotFoundException {
        int[] iArr = {0, 0, 0, 0};
        int[] iArr2 = {0, 0, 0, 0};
        int length = this.f16788a.length() - 1;
        int i2 = 0;
        int i3 = i;
        int i4 = 0;
        while (true) {
            int i5 = f16786e[this.f16788a.charAt(i4)];
            for (int i6 = 6; i6 >= 0; i6--) {
                int i7 = (i6 & 1) + ((i5 & 1) << 1);
                iArr[i7] = iArr[i7] + this.f16789b[i3 + i6];
                iArr2[i7] = iArr2[i7] + 1;
                i5 >>= 1;
            }
            if (i4 >= length) {
                break;
            }
            i3 += 8;
            i4++;
        }
        float[] fArr = new float[4];
        float[] fArr2 = new float[4];
        for (int i8 = 0; i8 < 2; i8++) {
            fArr2[i8] = 0.0f;
            int i9 = i8 + 2;
            fArr2[i9] = ((iArr[i8] / iArr2[i8]) + (iArr[i9] / iArr2[i9])) / 2.0f;
            fArr[i8] = fArr2[i9];
            fArr[i9] = ((iArr[i9] * 2.0f) + 1.5f) / iArr2[i9];
        }
        loop3: while (true) {
            int i10 = f16786e[this.f16788a.charAt(i2)];
            for (int i11 = 6; i11 >= 0; i11--) {
                int i12 = (i11 & 1) + ((i10 & 1) << 1);
                float f = this.f16789b[i + i11];
                if (f < fArr2[i12] || f > fArr[i12]) {
                    break loop3;
                }
                i10 >>= 1;
            }
            if (i2 < length) {
                i += 8;
                i2++;
            } else {
                return;
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* renamed from: a */
    public final void m5615a(BitArray aVar) throws NotFoundException {
        int i = 0;
        this.f16790c = 0;
        int d = aVar.m5827d(0);
        int c = aVar.m5830c();
        if (d < c) {
            boolean z = true;
            while (d < c) {
                if (aVar.m5833b(d) != z) {
                    i++;
                } else {
                    m5616a(i);
                    z = !z;
                    i = 1;
                }
                d++;
            }
            m5616a(i);
            return;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* renamed from: a */
    public final void m5616a(int i) {
        int[] iArr = this.f16789b;
        int i2 = this.f16790c;
        iArr[i2] = i;
        this.f16790c = i2 + 1;
        int i3 = this.f16790c;
        if (i3 >= iArr.length) {
            int[] iArr2 = new int[i3 << 1];
            System.arraycopy(iArr, 0, iArr2, 0, i3);
            this.f16789b = iArr2;
        }
    }

    /* renamed from: a */
    public final int m5617a() throws NotFoundException {
        for (int i = 1; i < this.f16790c; i += 2) {
            int b = m5613b(i);
            if (b != -1 && m5614a(f16787f, f16785d[b])) {
                int i2 = 0;
                for (int i3 = i; i3 < i + 7; i3++) {
                    i2 += this.f16789b[i3];
                }
                if (i == 1 || this.f16789b[i - 1] >= i2 / 2) {
                    return i;
                }
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* renamed from: a */
    public static boolean m5614a(char[] cArr, char c) {
        if (cArr != null) {
            for (char c2 : cArr) {
                if (c2 == c) {
                    return true;
                }
            }
        }
        return false;
    }
}
