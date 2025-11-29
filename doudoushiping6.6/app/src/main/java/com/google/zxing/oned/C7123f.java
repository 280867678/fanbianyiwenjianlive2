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
import com.tomatolive.library.utils.ConstantUtils;
import java.util.Arrays;
import java.util.Map;
import org.eclipse.jetty.http.HttpStatus;

/* renamed from: com.google.zxing.oned.f */
/* loaded from: classes4.dex */
public final class C7123f extends AbstractC7134q {

    /* renamed from: b */
    static final int[] f23465b;

    /* renamed from: c */
    static final int f23466c;

    /* renamed from: e */
    private final StringBuilder f23468e = new StringBuilder(20);

    /* renamed from: f */
    private final int[] f23469f = new int[6];

    /* renamed from: a */
    static final String f23464a = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*";

    /* renamed from: d */
    private static final char[] f23467d = f23464a.toCharArray();

    static {
        int[] iArr = {276, TbsListener.ErrorCode.THROWABLE_INITTESRUNTIMEENVIRONMENT, 324, 322, 296, 292, ConstantUtils.MSG_TYPE_ADDRESS, 336, 274, 266, HttpStatus.f63246N, 420, TbsListener.ErrorCode.INFO_CORE_EXIST_NOT_LOAD, 404, 402, 394, 360, 356, 354, 308, 282, 344, 332, TbsListener.ErrorCode.TEST_THROWABLE_IS_NULL, 300, ConstantUtils.PK_TYPE_INVITE, 436, 434, 428, HttpStatus.f63244L, 406, 410, 364, 358, 310, TbsListener.ErrorCode.ERROR_CANLOADVIDEO_RETURN_NULL, 302, 468, 466, 458, 366, 374, 430, 294, 474, 470, TbsListener.ErrorCode.THROWABLE_QBSDK_INIT, 350};
        f23465b = iArr;
        f23466c = iArr[47];
    }

    @Override // com.google.zxing.oned.AbstractC7134q
    /* renamed from: a */
    public C7107k mo46369a(int i, C7057a aVar, Map<DecodeHintType, ?> map) throws NotFoundException, ChecksumException, FormatException {
        int[] a;
        int d = aVar.m46811d(m46516a(aVar)[1]);
        int a2 = aVar.m46826a();
        int[] iArr = this.f23469f;
        Arrays.fill(iArr, 0);
        StringBuilder sb = this.f23468e;
        sb.setLength(0);
        while (true) {
            m46496a(aVar, d, iArr);
            int a3 = m46513a(iArr);
            if (a3 >= 0) {
                char a4 = m46517a(a3);
                sb.append(a4);
                int i2 = d;
                for (int i3 : iArr) {
                    i2 += i3;
                }
                int d2 = aVar.m46811d(i2);
                if (a4 == '*') {
                    sb.deleteCharAt(sb.length() - 1);
                    int i4 = 0;
                    for (int i5 : iArr) {
                        i4 += i5;
                    }
                    if (d2 == a2 || !aVar.m46825a(d2)) {
                        throw NotFoundException.getNotFoundInstance();
                    } else if (sb.length() >= 2) {
                        m46512b(sb);
                        sb.setLength(sb.length() - 2);
                        float f = i;
                        return new C7107k(m46515a(sb), null, new C7108l[]{new C7108l((a[1] + a[0]) / 2.0f, f), new C7108l(d + (i4 / 2.0f), f)}, BarcodeFormat.CODE_93);
                    } else {
                        throw NotFoundException.getNotFoundInstance();
                    }
                } else {
                    d = d2;
                }
            } else {
                throw NotFoundException.getNotFoundInstance();
            }
        }
    }

    /* renamed from: a */
    private int[] m46516a(C7057a aVar) throws NotFoundException {
        int a = aVar.m46826a();
        int d = aVar.m46811d(0);
        Arrays.fill(this.f23469f, 0);
        int[] iArr = this.f23469f;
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
                } else if (m46513a(iArr) == f23466c) {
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

    /* renamed from: a */
    private static int m46513a(int[] iArr) {
        int i = 0;
        for (int i2 : iArr) {
            i += i2;
        }
        int length = iArr.length;
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4++) {
            int round = Math.round((iArr[i4] * 9.0f) / i);
            if (round <= 0 || round > 4) {
                return -1;
            }
            if ((i4 & 1) == 0) {
                int i5 = i3;
                for (int i6 = 0; i6 < round; i6++) {
                    i5 = (i5 << 1) | 1;
                }
                i3 = i5;
            } else {
                i3 <<= round;
            }
        }
        return i3;
    }

    /* renamed from: a */
    private static char m46517a(int i) throws NotFoundException {
        int i2 = 0;
        while (true) {
            int[] iArr = f23465b;
            if (i2 >= iArr.length) {
                throw NotFoundException.getNotFoundInstance();
            } else if (iArr[i2] == i) {
                return f23467d[i2];
            } else {
                i2++;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: a */
    private static String m46515a(CharSequence charSequence) throws FormatException {
        char c;
        int i;
        int length = charSequence.length();
        StringBuilder sb = new StringBuilder(length);
        int i2 = 0;
        while (i2 < length) {
            char charAt = charSequence.charAt(i2);
            if (charAt < 'a' || charAt > 'd') {
                sb.append(charAt);
            } else if (i2 < length - 1) {
                i2++;
                char charAt2 = charSequence.charAt(i2);
                switch (charAt) {
                    case 'a':
                        if (charAt2 >= 'A' && charAt2 <= 'Z') {
                            i = charAt2 - '@';
                            c = (char) i;
                            break;
                        } else {
                            throw FormatException.getFormatInstance();
                        }
                        break;
                    case 'b':
                        if (charAt2 >= 'A' && charAt2 <= 'E') {
                            i = charAt2 - '&';
                        } else if (charAt2 >= 'F' && charAt2 <= 'J') {
                            i = charAt2 - 11;
                        } else if (charAt2 >= 'K' && charAt2 <= 'O') {
                            i = charAt2 + 16;
                        } else if (charAt2 < 'P' || charAt2 > 'T') {
                            if (charAt2 != 'U') {
                                if (charAt2 != 'V') {
                                    if (charAt2 != 'W') {
                                        if (charAt2 >= 'X' && charAt2 <= 'Z') {
                                            c = 127;
                                            break;
                                        } else {
                                            throw FormatException.getFormatInstance();
                                        }
                                    } else {
                                        c = '`';
                                        break;
                                    }
                                } else {
                                    c = '@';
                                    break;
                                }
                            }
                            c = 0;
                            break;
                        } else {
                            i = charAt2 + '+';
                        }
                        c = (char) i;
                        break;
                    case 'c':
                        if (charAt2 >= 'A' && charAt2 <= 'O') {
                            i = charAt2 - ' ';
                            c = (char) i;
                            break;
                        } else if (charAt2 == 'Z') {
                            c = ':';
                            break;
                        } else {
                            throw FormatException.getFormatInstance();
                        }
                    case 'd':
                        if (charAt2 >= 'A' && charAt2 <= 'Z') {
                            i = charAt2 + ' ';
                            c = (char) i;
                            break;
                        } else {
                            throw FormatException.getFormatInstance();
                        }
                    default:
                        c = 0;
                        break;
                }
                sb.append(c);
            } else {
                throw FormatException.getFormatInstance();
            }
            i2++;
        }
        return sb.toString();
    }

    /* renamed from: b */
    private static void m46512b(CharSequence charSequence) throws ChecksumException {
        int length = charSequence.length();
        m46514a(charSequence, length - 2, 20);
        m46514a(charSequence, length - 1, 15);
    }

    /* renamed from: a */
    private static void m46514a(CharSequence charSequence, int i, int i2) throws ChecksumException {
        int i3 = 0;
        int i4 = 1;
        for (int i5 = i - 1; i5 >= 0; i5--) {
            i3 += f23464a.indexOf(charSequence.charAt(i5)) * i4;
            i4++;
            if (i4 > i2) {
                i4 = 1;
            }
        }
        if (charSequence.charAt(i) != f23467d[i3 % 47]) {
            throw ChecksumException.getChecksumInstance();
        }
    }
}
