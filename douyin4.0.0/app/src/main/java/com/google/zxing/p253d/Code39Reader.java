package com.google.zxing.p253d;

import com.google.android.exoplayer2.extractor.p188ts.TsExtractor;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.Result;
import com.google.zxing.ResultPoint;
import com.google.zxing.common.BitArray;
import java.util.Arrays;
import java.util.Map;

/* renamed from: com.google.zxing.d.e */
/* loaded from: classes2.dex */
public final class Code39Reader extends OneDReader {

    /* renamed from: a */
    static final String f26109a = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%";

    /* renamed from: b */
    static final int[] f26110b = {52, 289, 97, 352, 49, 304, 112, 37, 292, 100, 265, 73, 328, 25, 280, 88, 13, 268, 76, 28, 259, 67, 322, 19, 274, 82, 7, 262, 70, 22, 385, 193, 448, 145, 400, 208, 133, 388, 196, 168, 162, TsExtractor.f16805m, 42};

    /* renamed from: c */
    static final int f26111c = 148;

    /* renamed from: d */
    private final boolean f26112d;

    /* renamed from: e */
    private final boolean f26113e;

    /* renamed from: f */
    private final StringBuilder f26114f;

    /* renamed from: g */
    private final int[] f26115g;

    public Code39Reader() {
        this(false);
    }

    public Code39Reader(boolean z) {
        this(z, false);
    }

    public Code39Reader(boolean z, boolean z2) {
        this.f26112d = z;
        this.f26113e = z2;
        this.f26114f = new StringBuilder(20);
        this.f26115g = new int[9];
    }

    @Override // com.google.zxing.p253d.OneDReader
    /* renamed from: a */
    public Result mo15429a(int i, BitArray aVar, Map<DecodeHintType, ?> map) throws NotFoundException, ChecksumException, FormatException {
        int[] a;
        String str;
        int[] iArr = this.f26115g;
        Arrays.fill(iArr, 0);
        StringBuilder sb = this.f26114f;
        sb.setLength(0);
        int d = aVar.m15707d(m15473a(aVar, iArr)[1]);
        int a2 = aVar.m15722a();
        while (true) {
            m15447a(aVar, d, iArr);
            int a3 = m15471a(iArr);
            if (a3 >= 0) {
                char a4 = m15474a(a3);
                sb.append(a4);
                int i2 = d;
                for (int i3 : iArr) {
                    i2 += i3;
                }
                int d2 = aVar.m15707d(i2);
                if (a4 == '*') {
                    sb.setLength(sb.length() - 1);
                    int i4 = 0;
                    for (int i5 : iArr) {
                        i4 += i5;
                    }
                    int i6 = (d2 - d) - i4;
                    if (d2 == a2 || (i6 << 1) >= i4) {
                        if (this.f26112d) {
                            int length = sb.length() - 1;
                            int i7 = 0;
                            for (int i8 = 0; i8 < length; i8++) {
                                i7 += f26109a.indexOf(this.f26114f.charAt(i8));
                            }
                            if (sb.charAt(length) == f26109a.charAt(i7 % 43)) {
                                sb.setLength(length);
                            } else {
                                throw ChecksumException.getChecksumInstance();
                            }
                        }
                        if (sb.length() != 0) {
                            if (this.f26113e) {
                                str = m15472a(sb);
                            } else {
                                str = sb.toString();
                            }
                            float f = i;
                            return new Result(str, null, new ResultPoint[]{new ResultPoint((a[1] + a[0]) / 2.0f, f), new ResultPoint(d + (i4 / 2.0f), f)}, BarcodeFormat.CODE_39);
                        }
                        throw NotFoundException.getNotFoundInstance();
                    }
                    throw NotFoundException.getNotFoundInstance();
                }
                d = d2;
            } else {
                throw NotFoundException.getNotFoundInstance();
            }
        }
    }

    /* renamed from: a */
    private static int[] m15473a(BitArray aVar, int[] iArr) throws NotFoundException {
        int a = aVar.m15722a();
        int d = aVar.m15707d(0);
        int length = iArr.length;
        int i = d;
        boolean z = false;
        int i2 = 0;
        while (d < a) {
            if (aVar.m15721a(d) != z) {
                iArr[i2] = iArr[i2] + 1;
            } else {
                if (i2 != length - 1) {
                    i2++;
                } else if (m15471a(iArr) == f26111c && aVar.m15719a(Math.max(0, i - ((d - i) / 2)), i, false)) {
                    return new int[]{i, d};
                } else {
                    i += iArr[0] + iArr[1];
                    int i3 = i2 - 1;
                    System.arraycopy(iArr, 2, iArr, 0, i3);
                    iArr[i3] = 0;
                    iArr[i2] = 0;
                    i2--;
                }
                iArr[i2] = 1;
                z = !z;
            }
            d++;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0032, code lost:
        if (r1 >= r0) goto L_0x0044;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0034, code lost:
        if (r3 <= 0) goto L_0x0044;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0036, code lost:
        r2 = r10[r1];
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0038, code lost:
        if (r2 <= r5) goto L_0x0041;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x003a, code lost:
        r3 = r3 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x003e, code lost:
        if ((r2 << 1) < r6) goto L_0x0041;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0040, code lost:
        return -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0041, code lost:
        r1 = r1 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0044, code lost:
        return r4;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static int m15471a(int[] r10) {
        /*
            int r0 = r10.length
            r1 = 0
            r2 = 0
        L_0x0003:
            r3 = 2147483647(0x7fffffff, float:NaN)
            int r4 = r10.length
            r3 = 0
            r5 = 2147483647(0x7fffffff, float:NaN)
        L_0x000b:
            if (r3 >= r4) goto L_0x0017
            r6 = r10[r3]
            if (r6 >= r5) goto L_0x0014
            if (r6 <= r2) goto L_0x0014
            r5 = r6
        L_0x0014:
            int r3 = r3 + 1
            goto L_0x000b
        L_0x0017:
            r2 = 0
            r3 = 0
            r4 = 0
            r6 = 0
        L_0x001b:
            if (r2 >= r0) goto L_0x002e
            r7 = r10[r2]
            if (r7 <= r5) goto L_0x002b
            int r8 = r0 + (-1)
            int r8 = r8 - r2
            r9 = 1
            int r8 = r9 << r8
            r4 = r4 | r8
            int r3 = r3 + 1
            int r6 = r6 + r7
        L_0x002b:
            int r2 = r2 + 1
            goto L_0x001b
        L_0x002e:
            r2 = 3
            r7 = -1
            if (r3 != r2) goto L_0x0045
        L_0x0032:
            if (r1 >= r0) goto L_0x0044
            if (r3 <= 0) goto L_0x0044
            r2 = r10[r1]
            if (r2 <= r5) goto L_0x0041
            int r3 = r3 + (-1)
            int r2 = r2 << 1
            if (r2 < r6) goto L_0x0041
            return r7
        L_0x0041:
            int r1 = r1 + 1
            goto L_0x0032
        L_0x0044:
            return r4
        L_0x0045:
            if (r3 > r2) goto L_0x0048
            return r7
        L_0x0048:
            r2 = r5
            goto L_0x0003
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.p253d.Code39Reader.m15471a(int[]):int");
    }

    /* renamed from: a */
    private static char m15474a(int i) throws NotFoundException {
        int i2 = 0;
        while (true) {
            int[] iArr = f26110b;
            if (i2 < iArr.length) {
                if (iArr[i2] == i) {
                    return f26109a.charAt(i2);
                }
                i2++;
            } else if (i == f26111c) {
                return '*';
            } else {
                throw NotFoundException.getNotFoundInstance();
            }
        }
    }

    /* renamed from: a */
    private static String m15472a(CharSequence charSequence) throws FormatException {
        char c;
        int length = charSequence.length();
        StringBuilder sb = new StringBuilder(length);
        int i = 0;
        while (i < length) {
            char charAt = charSequence.charAt(i);
            if (charAt == '+' || charAt == '$' || charAt == '%' || charAt == '/') {
                i++;
                char charAt2 = charSequence.charAt(i);
                if (charAt != '+') {
                    if (charAt != '/') {
                        switch (charAt) {
                            case '$':
                                if (charAt2 >= 'A' && charAt2 <= 'Z') {
                                    c = (char) (charAt2 - '@');
                                    break;
                                } else {
                                    throw FormatException.getFormatInstance();
                                }
                                break;
                            case '%':
                                if (charAt2 < 'A' || charAt2 > 'E') {
                                    if (charAt2 < 'F' || charAt2 > 'J') {
                                        if (charAt2 < 'K' || charAt2 > 'O') {
                                            if (charAt2 >= 'P' && charAt2 <= 'T') {
                                                c = (char) (charAt2 + '+');
                                                break;
                                            } else if (charAt2 == 'U') {
                                                c = 0;
                                                break;
                                            } else if (charAt2 == 'V') {
                                                c = '@';
                                                break;
                                            } else if (charAt2 == 'W') {
                                                c = '`';
                                                break;
                                            } else if (charAt2 == 'X' || charAt2 == 'Y' || charAt2 == 'Z') {
                                                c = 127;
                                                break;
                                            } else {
                                                throw FormatException.getFormatInstance();
                                            }
                                        } else {
                                            c = (char) (charAt2 + 16);
                                            break;
                                        }
                                    } else {
                                        c = (char) (charAt2 - 11);
                                        break;
                                    }
                                } else {
                                    c = (char) (charAt2 - '&');
                                    break;
                                }
                                break;
                            default:
                                c = 0;
                                break;
                        }
                    } else if (charAt2 >= 'A' && charAt2 <= 'O') {
                        c = (char) (charAt2 - ' ');
                    } else if (charAt2 == 'Z') {
                        c = ':';
                    } else {
                        throw FormatException.getFormatInstance();
                    }
                } else if (charAt2 < 'A' || charAt2 > 'Z') {
                    throw FormatException.getFormatInstance();
                } else {
                    c = (char) (charAt2 + ' ');
                }
                sb.append(c);
            } else {
                sb.append(charAt);
            }
            i++;
        }
        return sb.toString();
    }
}
