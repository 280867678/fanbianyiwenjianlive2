package p067e.p170j.p222b.p235s;

import com.alibaba.fastjson.asm.Opcodes;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.slzhibo.library.utils.ConstantUtils;
import com.tencent.smtt.sdk.TbsListener;
import java.util.Arrays;
import java.util.Map;
import p067e.p170j.p222b.Result;
import p067e.p170j.p222b.ResultPoint;
import p067e.p170j.p222b.p226o.BitArray;

/* renamed from: e.j.b.s.d */
/* loaded from: classes.dex */
public final class Code39Reader extends OneDReader {

    /* renamed from: e */
    public static final int[] f16855e = {52, ConstantUtils.MSG_TYPE_OTHER, 97, 352, 49, TbsListener.ErrorCode.ERROR_HOST_UNAVAILABLE, 112, 37, 292, 100, 265, 73, TbsListener.ErrorCode.THROWABLE_INITTESRUNTIMEENVIRONMENT, 25, ConstantUtils.PK_TYPE_PK_PROCESSING, 88, 13, 268, 76, 28, 259, 67, TbsListener.ErrorCode.ERROR_TBSINSTALLER_ISTBSCORELEGAL_02, 19, 274, 82, 7, 262, 70, 22, 385, Opcodes.INSTANCEOF, 448, TbsListener.ErrorCode.NEEDDOWNLOAD_6, 400, TbsListener.ErrorCode.EXCEED_DEXOPT_RETRY_NUM, 133, 388, 196, TbsListener.ErrorCode.STARTDOWNLOAD_9, 162, 138, 42};

    /* renamed from: a */
    public final boolean f16856a;

    /* renamed from: b */
    public final boolean f16857b;

    /* renamed from: c */
    public final StringBuilder f16858c;

    /* renamed from: d */
    public final int[] f16859d;

    public Code39Reader() {
        this(false);
    }

    @Override // p067e.p170j.p222b.p235s.OneDReader
    /* renamed from: a */
    public Result mo5467a(int i, BitArray aVar, Map<DecodeHintType, ?> map) throws NotFoundException, ChecksumException, FormatException {
        int[] a;
        String str;
        int[] iArr = this.f16859d;
        Arrays.fill(iArr, 0);
        StringBuilder sb = this.f16858c;
        sb.setLength(0);
        int c = aVar.m5829c(m5510a(aVar, iArr)[1]);
        int c2 = aVar.m5830c();
        while (true) {
            OneDReader.m5485a(aVar, c, iArr);
            int a2 = m5508a(iArr);
            if (a2 >= 0) {
                char a3 = m5511a(a2);
                sb.append(a3);
                int i2 = c;
                for (int i3 : iArr) {
                    i2 += i3;
                }
                int c3 = aVar.m5829c(i2);
                if (a3 == '*') {
                    sb.setLength(sb.length() - 1);
                    int i4 = 0;
                    for (int i5 : iArr) {
                        i4 += i5;
                    }
                    int i6 = (c3 - c) - i4;
                    if (c3 == c2 || (i6 << 1) >= i4) {
                        if (this.f16856a) {
                            int length = sb.length() - 1;
                            int i7 = 0;
                            for (int i8 = 0; i8 < length; i8++) {
                                i7 += "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".indexOf(this.f16858c.charAt(i8));
                            }
                            if (sb.charAt(length) == "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".charAt(i7 % 43)) {
                                sb.setLength(length);
                            } else {
                                throw ChecksumException.getChecksumInstance();
                            }
                        }
                        if (sb.length() != 0) {
                            if (this.f16857b) {
                                str = m5509a(sb);
                            } else {
                                str = sb.toString();
                            }
                            float f = i;
                            return new Result(str, null, new ResultPoint[]{new ResultPoint((a[1] + a[0]) / 2.0f, f), new ResultPoint(c + (i4 / 2.0f), f)}, BarcodeFormat.CODE_39);
                        }
                        throw NotFoundException.getNotFoundInstance();
                    }
                    throw NotFoundException.getNotFoundInstance();
                }
                c = c3;
            } else {
                throw NotFoundException.getNotFoundInstance();
            }
        }
    }

    public Code39Reader(boolean z) {
        this(z, false);
    }

    public Code39Reader(boolean z, boolean z2) {
        this.f16856a = z;
        this.f16857b = z2;
        this.f16858c = new StringBuilder(20);
        this.f16859d = new int[9];
    }

    /* renamed from: a */
    public static int[] m5510a(BitArray aVar, int[] iArr) throws NotFoundException {
        int c = aVar.m5830c();
        int c2 = aVar.m5829c(0);
        int length = iArr.length;
        int i = c2;
        boolean z = false;
        int i2 = 0;
        while (c2 < c) {
            if (aVar.m5833b(c2) != z) {
                iArr[i2] = iArr[i2] + 1;
            } else {
                if (i2 != length - 1) {
                    i2++;
                } else if (m5508a(iArr) == 148 && aVar.m5838a(Math.max(0, i - ((c2 - i) / 2)), i, false)) {
                    return new int[]{i, c2};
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
            c2++;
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
    public static int m5508a(int[] r10) {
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
        throw new UnsupportedOperationException("Method not decompiled: p067e.p170j.p222b.p235s.Code39Reader.m5508a(int[]):int");
    }

    /* renamed from: a */
    public static char m5511a(int i) throws NotFoundException {
        int i2 = 0;
        while (true) {
            int[] iArr = f16855e;
            if (i2 < iArr.length) {
                if (iArr[i2] == i) {
                    return "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".charAt(i2);
                }
                i2++;
            } else if (i == 148) {
                return '*';
            } else {
                throw NotFoundException.getNotFoundInstance();
            }
        }
    }

    /* renamed from: a */
    public static String m5509a(CharSequence charSequence) throws FormatException {
        char c;
        int i;
        int length = charSequence.length();
        StringBuilder sb = new StringBuilder(length);
        int i2 = 0;
        while (i2 < length) {
            char charAt = charSequence.charAt(i2);
            if (charAt == '+' || charAt == '$' || charAt == '%' || charAt == '/') {
                i2++;
                char charAt2 = charSequence.charAt(i2);
                if (charAt != '$') {
                    if (charAt != '%') {
                        if (charAt != '+') {
                            if (charAt == '/') {
                                if (charAt2 >= 'A' && charAt2 <= 'O') {
                                    i = charAt2 - ' ';
                                } else if (charAt2 == 'Z') {
                                    c = ':';
                                    sb.append(c);
                                } else {
                                    throw FormatException.getFormatInstance();
                                }
                            }
                            c = 0;
                            sb.append(c);
                        } else if (charAt2 < 'A' || charAt2 > 'Z') {
                            throw FormatException.getFormatInstance();
                        } else {
                            i = charAt2 + ' ';
                        }
                    } else if (charAt2 >= 'A' && charAt2 <= 'E') {
                        i = charAt2 - '&';
                    } else if (charAt2 >= 'F' && charAt2 <= 'J') {
                        i = charAt2 - 11;
                    } else if (charAt2 >= 'K' && charAt2 <= 'O') {
                        i = charAt2 + 16;
                    } else if (charAt2 < 'P' || charAt2 > 'T') {
                        if (charAt2 != 'U') {
                            if (charAt2 == 'V') {
                                c = '@';
                            } else if (charAt2 == 'W') {
                                c = '`';
                            } else if (charAt2 == 'X' || charAt2 == 'Y' || charAt2 == 'Z') {
                                c = 127;
                            } else {
                                throw FormatException.getFormatInstance();
                            }
                            sb.append(c);
                        }
                        c = 0;
                        sb.append(c);
                    } else {
                        i = charAt2 + '+';
                    }
                } else if (charAt2 < 'A' || charAt2 > 'Z') {
                    throw FormatException.getFormatInstance();
                } else {
                    i = charAt2 - '@';
                }
                c = (char) i;
                sb.append(c);
            } else {
                sb.append(charAt);
            }
            i2++;
        }
        return sb.toString();
    }
}
