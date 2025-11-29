package e.j.b.s;

import com.alibaba.fastjson.asm.Opcodes;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.slzhibo.library.utils.ConstantUtils;
import com.tencent.smtt.sdk.TbsListener;
import e.j.b.j;
import e.j.b.k;
import e.j.b.o.a;
import java.util.Arrays;
import java.util.Map;

/* compiled from: Code39Reader.java */
/* loaded from: classes.dex */
public final class d extends q {

    /* renamed from: e  reason: collision with root package name */
    public static final int[] f11214e = {52, ConstantUtils.MSG_TYPE_OTHER, 97, 352, 49, TbsListener.ErrorCode.ERROR_HOST_UNAVAILABLE, 112, 37, 292, 100, 265, 73, TbsListener.ErrorCode.THROWABLE_INITTESRUNTIMEENVIRONMENT, 25, ConstantUtils.PK_TYPE_PK_PROCESSING, 88, 13, 268, 76, 28, 259, 67, TbsListener.ErrorCode.ERROR_TBSINSTALLER_ISTBSCORELEGAL_02, 19, 274, 82, 7, 262, 70, 22, 385, Opcodes.INSTANCEOF, 448, TbsListener.ErrorCode.NEEDDOWNLOAD_6, 400, TbsListener.ErrorCode.EXCEED_DEXOPT_RETRY_NUM, 133, 388, 196, TbsListener.ErrorCode.STARTDOWNLOAD_9, 162, 138, 42};

    /* renamed from: a  reason: collision with root package name */
    public final boolean f11215a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f11216b;

    /* renamed from: c  reason: collision with root package name */
    public final StringBuilder f11217c;

    /* renamed from: d  reason: collision with root package name */
    public final int[] f11218d;

    public d() {
        this(false);
    }

    @Override // e.j.b.s.q
    public j a(int i2, a aVar, Map<DecodeHintType, ?> map) throws NotFoundException, ChecksumException, FormatException {
        int[] a2;
        String str;
        int[] iArr = this.f11218d;
        Arrays.fill(iArr, 0);
        StringBuilder sb = this.f11217c;
        sb.setLength(0);
        int c2 = aVar.c(a(aVar, iArr)[1]);
        int c3 = aVar.c();
        while (true) {
            q.a(aVar, c2, iArr);
            int a3 = a(iArr);
            if (a3 >= 0) {
                char a4 = a(a3);
                sb.append(a4);
                int i3 = c2;
                for (int i4 : iArr) {
                    i3 += i4;
                }
                int c4 = aVar.c(i3);
                if (a4 == '*') {
                    sb.setLength(sb.length() - 1);
                    int i5 = 0;
                    for (int i6 : iArr) {
                        i5 += i6;
                    }
                    int i7 = (c4 - c2) - i5;
                    if (c4 == c3 || (i7 << 1) >= i5) {
                        if (this.f11215a) {
                            int length = sb.length() - 1;
                            int i8 = 0;
                            for (int i9 = 0; i9 < length; i9++) {
                                i8 += "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".indexOf(this.f11217c.charAt(i9));
                            }
                            if (sb.charAt(length) == "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".charAt(i8 % 43)) {
                                sb.setLength(length);
                            } else {
                                throw ChecksumException.getChecksumInstance();
                            }
                        }
                        if (sb.length() != 0) {
                            if (this.f11216b) {
                                str = a(sb);
                            } else {
                                str = sb.toString();
                            }
                            float f2 = i2;
                            return new j(str, null, new k[]{new k((a2[1] + a2[0]) / 2.0f, f2), new k(c2 + (i5 / 2.0f), f2)}, BarcodeFormat.CODE_39);
                        }
                        throw NotFoundException.getNotFoundInstance();
                    }
                    throw NotFoundException.getNotFoundInstance();
                }
                c2 = c4;
            } else {
                throw NotFoundException.getNotFoundInstance();
            }
        }
    }

    public d(boolean z) {
        this(z, false);
    }

    public d(boolean z, boolean z2) {
        this.f11215a = z;
        this.f11216b = z2;
        this.f11217c = new StringBuilder(20);
        this.f11218d = new int[9];
    }

    public static int[] a(a aVar, int[] iArr) throws NotFoundException {
        int c2 = aVar.c();
        int c3 = aVar.c(0);
        int length = iArr.length;
        int i2 = c3;
        boolean z = false;
        int i3 = 0;
        while (c3 < c2) {
            if (aVar.b(c3) != z) {
                iArr[i3] = iArr[i3] + 1;
            } else {
                if (i3 != length - 1) {
                    i3++;
                } else if (a(iArr) == 148 && aVar.a(Math.max(0, i2 - ((c3 - i2) / 2)), i2, false)) {
                    return new int[]{i2, c3};
                } else {
                    i2 += iArr[0] + iArr[1];
                    int i4 = i3 - 1;
                    System.arraycopy(iArr, 2, iArr, 0, i4);
                    iArr[i4] = 0;
                    iArr[i3] = 0;
                    i3--;
                }
                iArr[i3] = 1;
                z = !z;
            }
            c3++;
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
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int a(int[] r10) {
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
        throw new UnsupportedOperationException("Method not decompiled: e.j.b.s.d.a(int[]):int");
    }

    public static char a(int i2) throws NotFoundException {
        int i3 = 0;
        while (true) {
            int[] iArr = f11214e;
            if (i3 < iArr.length) {
                if (iArr[i3] == i2) {
                    return "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".charAt(i3);
                }
                i3++;
            } else if (i2 == 148) {
                return '*';
            } else {
                throw NotFoundException.getNotFoundInstance();
            }
        }
    }

    public static String a(CharSequence charSequence) throws FormatException {
        char c2;
        int i2;
        int length = charSequence.length();
        StringBuilder sb = new StringBuilder(length);
        int i3 = 0;
        while (i3 < length) {
            char charAt = charSequence.charAt(i3);
            if (charAt == '+' || charAt == '$' || charAt == '%' || charAt == '/') {
                i3++;
                char charAt2 = charSequence.charAt(i3);
                if (charAt != '$') {
                    if (charAt != '%') {
                        if (charAt != '+') {
                            if (charAt == '/') {
                                if (charAt2 >= 'A' && charAt2 <= 'O') {
                                    i2 = charAt2 - ' ';
                                } else if (charAt2 == 'Z') {
                                    c2 = ':';
                                    sb.append(c2);
                                } else {
                                    throw FormatException.getFormatInstance();
                                }
                            }
                            c2 = 0;
                            sb.append(c2);
                        } else if (charAt2 < 'A' || charAt2 > 'Z') {
                            throw FormatException.getFormatInstance();
                        } else {
                            i2 = charAt2 + ' ';
                        }
                    } else if (charAt2 >= 'A' && charAt2 <= 'E') {
                        i2 = charAt2 - '&';
                    } else if (charAt2 >= 'F' && charAt2 <= 'J') {
                        i2 = charAt2 - 11;
                    } else if (charAt2 >= 'K' && charAt2 <= 'O') {
                        i2 = charAt2 + 16;
                    } else if (charAt2 < 'P' || charAt2 > 'T') {
                        if (charAt2 != 'U') {
                            if (charAt2 == 'V') {
                                c2 = '@';
                            } else if (charAt2 == 'W') {
                                c2 = '`';
                            } else if (charAt2 == 'X' || charAt2 == 'Y' || charAt2 == 'Z') {
                                c2 = 127;
                            } else {
                                throw FormatException.getFormatInstance();
                            }
                            sb.append(c2);
                        }
                        c2 = 0;
                        sb.append(c2);
                    } else {
                        i2 = charAt2 + '+';
                    }
                } else if (charAt2 < 'A' || charAt2 > 'Z') {
                    throw FormatException.getFormatInstance();
                } else {
                    i2 = charAt2 - '@';
                }
                c2 = (char) i2;
                sb.append(c2);
            } else {
                sb.append(charAt);
            }
            i3++;
        }
        return sb.toString();
    }
}
