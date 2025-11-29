package com.google.zxing.p253d;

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
import okhttp3.internal.p349c.StatusLine;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: com.google.zxing.d.g */
/* loaded from: classes2.dex */
public final class Code93Reader extends OneDReader {

    /* renamed from: b */
    static final int[] f26117b;

    /* renamed from: d */
    private static final int f26119d;

    /* renamed from: e */
    private final StringBuilder f26120e = new StringBuilder(20);

    /* renamed from: f */
    private final int[] f26121f = new int[6];

    /* renamed from: a */
    static final String f26116a = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*";

    /* renamed from: c */
    private static final char[] f26118c = f26116a.toCharArray();

    static {
        int[] iArr = {276, 328, 324, 322, 296, 292, 290, 336, 274, 266, 424, 420, 418, 404, 402, 394, 360, 356, 354, StatusLine.f36798b, 282, 344, 332, 326, IjkMediaCodecInfo.f37905e, 278, 436, 434, 428, 422, 406, 410, 364, 358, 310, 314, 302, 468, 466, 458, 366, 374, 430, 294, 474, 470, 306, 350};
        f26117b = iArr;
        f26119d = iArr[47];
    }

    @Override // com.google.zxing.p253d.OneDReader
    /* renamed from: a */
    public Result mo15429a(int i, BitArray aVar, Map<DecodeHintType, ?> map) throws NotFoundException, ChecksumException, FormatException {
        int[] a;
        int d = aVar.m15707d(m15467a(aVar)[1]);
        int a2 = aVar.m15722a();
        int[] iArr = this.f26121f;
        Arrays.fill(iArr, 0);
        StringBuilder sb = this.f26120e;
        sb.setLength(0);
        while (true) {
            m15447a(aVar, d, iArr);
            int a3 = m15464a(iArr);
            if (a3 >= 0) {
                char a4 = m15468a(a3);
                sb.append(a4);
                int i2 = d;
                for (int i3 : iArr) {
                    i2 += i3;
                }
                int d2 = aVar.m15707d(i2);
                if (a4 == '*') {
                    sb.deleteCharAt(sb.length() - 1);
                    int i4 = 0;
                    for (int i5 : iArr) {
                        i4 += i5;
                    }
                    if (d2 == a2 || !aVar.m15721a(d2)) {
                        throw NotFoundException.getNotFoundInstance();
                    } else if (sb.length() >= 2) {
                        m15463b(sb);
                        sb.setLength(sb.length() - 2);
                        float f = i;
                        return new Result(m15466a(sb), null, new ResultPoint[]{new ResultPoint((a[1] + a[0]) / 2.0f, f), new ResultPoint(d + (i4 / 2.0f), f)}, BarcodeFormat.CODE_93);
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
    private int[] m15467a(BitArray aVar) throws NotFoundException {
        int a = aVar.m15722a();
        int d = aVar.m15707d(0);
        Arrays.fill(this.f26121f, 0);
        int[] iArr = this.f26121f;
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
                } else if (m15464a(iArr) == f26119d) {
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
    private static int m15464a(int[] iArr) {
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
    private static char m15468a(int i) throws NotFoundException {
        int i2 = 0;
        while (true) {
            int[] iArr = f26117b;
            if (i2 >= iArr.length) {
                throw NotFoundException.getNotFoundInstance();
            } else if (iArr[i2] == i) {
                return f26118c[i2];
            } else {
                i2++;
            }
        }
    }

    /* renamed from: a */
    private static String m15466a(CharSequence charSequence) throws FormatException {
        char c;
        int length = charSequence.length();
        StringBuilder sb = new StringBuilder(length);
        int i = 0;
        while (i < length) {
            char charAt = charSequence.charAt(i);
            if (charAt < 'a' || charAt > 'd') {
                sb.append(charAt);
            } else if (i < length - 1) {
                i++;
                char charAt2 = charSequence.charAt(i);
                switch (charAt) {
                    case 'a':
                        if (charAt2 >= 'A' && charAt2 <= 'Z') {
                            c = (char) (charAt2 - '@');
                            break;
                        } else {
                            throw FormatException.getFormatInstance();
                        }
                        break;
                    case 'b':
                        if (charAt2 < 'A' || charAt2 > 'E') {
                            if (charAt2 < 'F' || charAt2 > 'J') {
                                if (charAt2 < 'K' || charAt2 > 'O') {
                                    if (charAt2 < 'P' || charAt2 > 'S') {
                                        if (charAt2 >= 'T' && charAt2 <= 'Z') {
                                            c = 127;
                                            break;
                                        } else {
                                            throw FormatException.getFormatInstance();
                                        }
                                    } else {
                                        c = (char) (charAt2 + '+');
                                        break;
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
                    case 'c':
                        if (charAt2 >= 'A' && charAt2 <= 'O') {
                            c = (char) (charAt2 - ' ');
                            break;
                        } else if (charAt2 == 'Z') {
                            c = ':';
                            break;
                        } else {
                            throw FormatException.getFormatInstance();
                        }
                    case 'd':
                        if (charAt2 >= 'A' && charAt2 <= 'Z') {
                            c = (char) (charAt2 + ' ');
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
            i++;
        }
        return sb.toString();
    }

    /* renamed from: b */
    private static void m15463b(CharSequence charSequence) throws ChecksumException {
        int length = charSequence.length();
        m15465a(charSequence, length - 2, 20);
        m15465a(charSequence, length - 1, 15);
    }

    /* renamed from: a */
    private static void m15465a(CharSequence charSequence, int i, int i2) throws ChecksumException {
        int i3 = 0;
        int i4 = 1;
        for (int i5 = i - 1; i5 >= 0; i5--) {
            i3 += f26116a.indexOf(charSequence.charAt(i5)) * i4;
            i4++;
            if (i4 > i2) {
                i4 = 1;
            }
        }
        if (charSequence.charAt(i) != f26118c[i3 % 47]) {
            throw ChecksumException.getChecksumInstance();
        }
    }
}
