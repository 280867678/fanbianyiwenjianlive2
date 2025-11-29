package com.google.zxing.p253d;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import com.google.zxing.Result;
import com.google.zxing.ResultPoint;
import com.google.zxing.common.BitArray;
import java.util.Arrays;
import java.util.Map;

/* renamed from: com.google.zxing.d.a */
/* loaded from: classes2.dex */
public final class CodaBarReader extends OneDReader {

    /* renamed from: c */
    private static final float f25964c = 2.0f;

    /* renamed from: d */
    private static final float f25965d = 1.5f;

    /* renamed from: f */
    private static final int f25967f = 3;

    /* renamed from: h */
    private final StringBuilder f25969h = new StringBuilder(20);

    /* renamed from: i */
    private int[] f25970i = new int[80];

    /* renamed from: j */
    private int f25971j = 0;

    /* renamed from: e */
    private static final String f25966e = "0123456789-$:/.+ABCD";

    /* renamed from: a */
    static final char[] f25962a = f25966e.toCharArray();

    /* renamed from: b */
    static final int[] f25963b = {3, 6, 9, 96, 18, 66, 33, 36, 48, 72, 12, 24, 69, 81, 84, 21, 26, 41, 11, 14};

    /* renamed from: g */
    private static final char[] f25968g = {'A', 'B', 'C', 'D'};

    @Override // com.google.zxing.p253d.OneDReader
    /* renamed from: a */
    public Result mo15429a(int i, BitArray aVar, Map<DecodeHintType, ?> map) throws NotFoundException {
        Arrays.fill(this.f25970i, 0);
        m15598a(aVar);
        int b = m15596b();
        this.f25969h.setLength(0);
        int i2 = b;
        do {
            int c = m15594c(i2);
            if (c != -1) {
                this.f25969h.append((char) c);
                i2 += 8;
                if (this.f25969h.length() > 1 && m15597a(f25968g, f25962a[c])) {
                    break;
                }
            } else {
                throw NotFoundException.getNotFoundInstance();
            }
        } while (i2 < this.f25971j);
        int i3 = i2 - 1;
        int i4 = this.f25970i[i3];
        int i5 = 0;
        for (int i6 = -8; i6 < -1; i6++) {
            i5 += this.f25970i[i2 + i6];
        }
        if (i2 >= this.f25971j || i4 >= i5 / 2) {
            m15599a(b);
            for (int i7 = 0; i7 < this.f25969h.length(); i7++) {
                StringBuilder sb = this.f25969h;
                sb.setCharAt(i7, f25962a[sb.charAt(i7)]);
            }
            if (m15597a(f25968g, this.f25969h.charAt(0))) {
                StringBuilder sb2 = this.f25969h;
                if (!m15597a(f25968g, sb2.charAt(sb2.length() - 1))) {
                    throw NotFoundException.getNotFoundInstance();
                } else if (this.f25969h.length() > 3) {
                    if (map == null || !map.containsKey(DecodeHintType.RETURN_CODABAR_START_END)) {
                        StringBuilder sb3 = this.f25969h;
                        sb3.deleteCharAt(sb3.length() - 1);
                        this.f25969h.deleteCharAt(0);
                    }
                    int i8 = 0;
                    for (int i9 = 0; i9 < b; i9++) {
                        i8 += this.f25970i[i9];
                    }
                    float f = i8;
                    while (b < i3) {
                        i8 += this.f25970i[b];
                        b++;
                    }
                    float f2 = i;
                    return new Result(this.f25969h.toString(), null, new ResultPoint[]{new ResultPoint(f, f2), new ResultPoint(i8, f2)}, BarcodeFormat.CODABAR);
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

    /* renamed from: a */
    private void m15599a(int i) throws NotFoundException {
        int[] iArr = {0, 0, 0, 0};
        int[] iArr2 = {0, 0, 0, 0};
        int length = this.f25969h.length() - 1;
        int i2 = 0;
        int i3 = i;
        int i4 = 0;
        while (true) {
            int i5 = f25963b[this.f25969h.charAt(i4)];
            for (int i6 = 6; i6 >= 0; i6--) {
                int i7 = (i6 & 1) + ((i5 & 1) << 1);
                iArr[i7] = iArr[i7] + this.f25970i[i3 + i6];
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
            fArr2[i9] = ((iArr[i8] / iArr2[i8]) + (iArr[i9] / iArr2[i9])) / f25964c;
            fArr[i8] = fArr2[i9];
            fArr[i9] = ((iArr[i9] * f25964c) + f25965d) / iArr2[i9];
        }
        loop3: while (true) {
            int i10 = f25963b[this.f25969h.charAt(i2)];
            for (int i11 = 6; i11 >= 0; i11--) {
                int i12 = (i11 & 1) + ((i10 & 1) << 1);
                float f = this.f25970i[i + i11];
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
    private void m15598a(BitArray aVar) throws NotFoundException {
        int i = 0;
        this.f25971j = 0;
        int e = aVar.m15705e(0);
        int a = aVar.m15722a();
        if (e < a) {
            boolean z = true;
            while (e < a) {
                if (aVar.m15721a(e) != z) {
                    i++;
                } else {
                    m15595b(i);
                    z = !z;
                    i = 1;
                }
                e++;
            }
            m15595b(i);
            return;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* renamed from: b */
    private void m15595b(int i) {
        int[] iArr = this.f25970i;
        int i2 = this.f25971j;
        iArr[i2] = i;
        this.f25971j = i2 + 1;
        int i3 = this.f25971j;
        if (i3 >= iArr.length) {
            int[] iArr2 = new int[i3 << 1];
            System.arraycopy(iArr, 0, iArr2, 0, i3);
            this.f25970i = iArr2;
        }
    }

    /* renamed from: b */
    private int m15596b() throws NotFoundException {
        for (int i = 1; i < this.f25971j; i += 2) {
            int c = m15594c(i);
            if (c != -1 && m15597a(f25968g, f25962a[c])) {
                int i2 = 0;
                for (int i3 = i; i3 < i + 7; i3++) {
                    i2 += this.f25970i[i3];
                }
                if (i == 1 || this.f25970i[i - 1] >= i2 / 2) {
                    return i;
                }
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m15597a(char[] cArr, char c) {
        if (cArr != null) {
            for (char c2 : cArr) {
                if (c2 == c) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: c */
    private int m15594c(int i) {
        int i2 = i + 7;
        if (i2 >= this.f25971j) {
            return -1;
        }
        int[] iArr = this.f25970i;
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
            int[] iArr2 = f25963b;
            if (i4 >= iArr2.length) {
                return -1;
            }
            if (iArr2[i4] == i15) {
                return i4;
            }
            i4++;
        }
    }
}
