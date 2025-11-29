package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.C7107k;
import com.google.zxing.C7108l;
import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.common.C7057a;
import com.tencent.smtt.sdk.TbsListener;
import com.tencent.tinker.android.p396dx.instruction.Opcodes;
import com.tomatolive.library.utils.ConstantUtils;
import java.util.Arrays;
import java.util.Map;
import p477jc.cameralibrary.JCameraView;

/* renamed from: com.google.zxing.oned.d */
/* loaded from: classes4.dex */
public final class C7121d extends AbstractC7134q {

    /* renamed from: a */
    static final String f23457a = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%";

    /* renamed from: b */
    static final int[] f23458b = {52, ConstantUtils.MSG_TYPE_OTHER, 97, 352, 49, 304, 112, 37, 292, 100, 265, 73, TbsListener.ErrorCode.THROWABLE_INITTESRUNTIMEENVIRONMENT, 25, ConstantUtils.PK_TYPE_PK_PROCESSING, 88, 13, 268, 76, 28, JCameraView.BUTTON_STATE_BOTH, 67, 322, 19, 274, 82, 7, 262, 70, 22, 385, Opcodes.OR_LONG_2ADDR, 448, 145, 400, 208, Opcodes.LONG_TO_FLOAT, 388, Opcodes.SHR_LONG_2ADDR, 168, 162, 138, 42};

    /* renamed from: c */
    static final int f23459c = 148;

    /* renamed from: d */
    private final boolean f23460d;

    /* renamed from: e */
    private final boolean f23461e;

    /* renamed from: f */
    private final StringBuilder f23462f;

    /* renamed from: g */
    private final int[] f23463g;

    public C7121d() {
        this(false);
    }

    public C7121d(boolean z) {
        this(z, false);
    }

    public C7121d(boolean z, boolean z2) {
        this.f23460d = z;
        this.f23461e = z2;
        this.f23462f = new StringBuilder(20);
        this.f23463g = new int[9];
    }

    @Override // com.google.zxing.oned.AbstractC7134q
    /* renamed from: a */
    public C7107k mo46369a(int i, C7057a aVar, Map<DecodeHintType, ?> map) throws NotFoundException, ChecksumException, FormatException {
        int[] a;
        String str;
        int[] iArr = this.f23463g;
        Arrays.fill(iArr, 0);
        StringBuilder sb = this.f23462f;
        sb.setLength(0);
        int d = aVar.m46811d(m46522a(aVar, iArr)[1]);
        int a2 = aVar.m46826a();
        while (true) {
            m46496a(aVar, d, iArr);
            int a3 = m46520a(iArr);
            if (a3 >= 0) {
                char a4 = m46523a(a3);
                sb.append(a4);
                int i2 = d;
                for (int i3 : iArr) {
                    i2 += i3;
                }
                int d2 = aVar.m46811d(i2);
                if (a4 == '*') {
                    sb.setLength(sb.length() - 1);
                    int i4 = 0;
                    for (int i5 : iArr) {
                        i4 += i5;
                    }
                    int i6 = (d2 - d) - i4;
                    if (d2 == a2 || (i6 << 1) >= i4) {
                        if (this.f23460d) {
                            int length = sb.length() - 1;
                            int i7 = 0;
                            for (int i8 = 0; i8 < length; i8++) {
                                i7 += f23457a.indexOf(this.f23462f.charAt(i8));
                            }
                            if (sb.charAt(length) == f23457a.charAt(i7 % 43)) {
                                sb.setLength(length);
                            } else {
                                throw ChecksumException.getChecksumInstance();
                            }
                        }
                        if (sb.length() != 0) {
                            if (this.f23461e) {
                                str = m46521a(sb);
                            } else {
                                str = sb.toString();
                            }
                            float f = i;
                            return new C7107k(str, null, new C7108l[]{new C7108l((a[1] + a[0]) / 2.0f, f), new C7108l(d + (i4 / 2.0f), f)}, BarcodeFormat.CODE_39);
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
    private static int[] m46522a(C7057a aVar, int[] iArr) throws NotFoundException {
        int a = aVar.m46826a();
        int d = aVar.m46811d(0);
        int length = iArr.length;
        int i = d;
        boolean z = false;
        int i2 = 0;
        while (d < a) {
            if (aVar.m46825a(d) != z) {
                iArr[i2] = iArr[i2] + 1;
            } else {
                if (i2 != length - 1) {
                    i2++;
                } else if (m46520a(iArr) == 148 && aVar.m46823a(Math.max(0, i - ((d - i) / 2)), i, false)) {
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
        if (r1 >= r0) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0034, code lost:
        if (r3 <= 0) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0036, code lost:
        r2 = r10[r1];
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0038, code lost:
        if (r2 <= r5) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x003a, code lost:
        r3 = r3 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x003e, code lost:
        if ((r2 << 1) < r6) goto L43;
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
    private static int m46520a(int[] r10) {
        /*
            int r0 = r10.length
            r1 = 0
            r2 = 0
        L3:
            r3 = 2147483647(0x7fffffff, float:NaN)
            int r4 = r10.length
            r3 = 0
            r5 = 2147483647(0x7fffffff, float:NaN)
        Lb:
            if (r3 >= r4) goto L17
            r6 = r10[r3]
            if (r6 >= r5) goto L14
            if (r6 <= r2) goto L14
            r5 = r6
        L14:
            int r3 = r3 + 1
            goto Lb
        L17:
            r2 = 0
            r3 = 0
            r4 = 0
            r6 = 0
        L1b:
            if (r2 >= r0) goto L2e
            r7 = r10[r2]
            if (r7 <= r5) goto L2b
            int r8 = r0 + (-1)
            int r8 = r8 - r2
            r9 = 1
            int r8 = r9 << r8
            r4 = r4 | r8
            int r3 = r3 + 1
            int r6 = r6 + r7
        L2b:
            int r2 = r2 + 1
            goto L1b
        L2e:
            r2 = 3
            r7 = -1
            if (r3 != r2) goto L45
        L32:
            if (r1 >= r0) goto L44
            if (r3 <= 0) goto L44
            r2 = r10[r1]
            if (r2 <= r5) goto L41
            int r3 = r3 + (-1)
            int r2 = r2 << 1
            if (r2 < r6) goto L41
            return r7
        L41:
            int r1 = r1 + 1
            goto L32
        L44:
            return r4
        L45:
            if (r3 > r2) goto L48
            return r7
        L48:
            r2 = r5
            goto L3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.C7121d.m46520a(int[]):int");
    }

    /* renamed from: a */
    private static char m46523a(int i) throws NotFoundException {
        int i2 = 0;
        while (true) {
            int[] iArr = f23458b;
            if (i2 < iArr.length) {
                if (iArr[i2] == i) {
                    return f23457a.charAt(i2);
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
    private static String m46521a(CharSequence charSequence) throws FormatException {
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
