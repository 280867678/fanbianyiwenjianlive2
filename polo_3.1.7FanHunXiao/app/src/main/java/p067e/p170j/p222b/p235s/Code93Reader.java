package p067e.p170j.p222b.p235s;

import android.support.design.widget.FloatingActionButton;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.live.vod.widget.PlayStateParams;
import com.tencent.smtt.sdk.TbsListener;
import java.util.Arrays;
import java.util.Map;
import p067e.p170j.p222b.Result;
import p067e.p170j.p222b.ResultPoint;
import p067e.p170j.p222b.p226o.BitArray;

/* renamed from: e.j.b.s.f */
/* loaded from: classes.dex */
public final class Code93Reader extends OneDReader {

    /* renamed from: c */
    public static final char[] f16860c = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".toCharArray();

    /* renamed from: d */
    public static final int[] f16861d;

    /* renamed from: e */
    public static final int f16862e;

    /* renamed from: a */
    public final StringBuilder f16863a = new StringBuilder(20);

    /* renamed from: b */
    public final int[] f16864b = new int[6];

    static {
        int[] iArr = {276, TbsListener.ErrorCode.THROWABLE_INITTESRUNTIMEENVIRONMENT, 324, TbsListener.ErrorCode.ERROR_TBSINSTALLER_ISTBSCORELEGAL_02, 296, 292, ConstantUtils.MSG_TYPE_ADDRESS, PlayStateParams.STATE_COMPLETED, 274, 266, 424, 420, TbsListener.ErrorCode.INFO_CORE_EXIST_NOT_LOAD, 404, TbsListener.ErrorCode.INFO_FORCE_SYSTEM_WEBVIEW_OUTER, 394, 360, 356, 354, 308, 282, 344, PlayStateParams.STATE_PREPARING, TbsListener.ErrorCode.TEST_THROWABLE_IS_NULL, 300, 278, 436, 434, 428, 422, TbsListener.ErrorCode.INFO_MISS_SDKEXTENSION_JAR_OLD, TbsListener.ErrorCode.INFO_CAN_NOT_USE_X5_TBS_NOTAVAILABLE, 364, 358, 310, TbsListener.ErrorCode.ERROR_CANLOADVIDEO_RETURN_NULL, TbsListener.ErrorCode.ERROR_UNMATCH_TBSCORE_VER_THIRDPARTY, 468, 466, 458, 366, 374, 430, 294, 474, FloatingActionButton.AUTO_MINI_LARGEST_SCREEN_WIDTH, TbsListener.ErrorCode.THROWABLE_QBSDK_INIT, 350};
        f16861d = iArr;
        f16862e = iArr[47];
    }

    /* renamed from: b */
    public static String m5500b(CharSequence charSequence) throws FormatException {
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
                        } else if (charAt2 < 'P' || charAt2 > 'S') {
                            if (charAt2 >= 'T' && charAt2 <= 'Z') {
                                c = 127;
                                break;
                            } else {
                                throw FormatException.getFormatInstance();
                            }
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

    @Override // p067e.p170j.p222b.p235s.OneDReader
    /* renamed from: a */
    public Result mo5467a(int i, BitArray aVar, Map<DecodeHintType, ?> map) throws NotFoundException, ChecksumException, FormatException {
        int[] a;
        int c = aVar.m5829c(m5504a(aVar)[1]);
        int c2 = aVar.m5830c();
        int[] iArr = this.f16864b;
        Arrays.fill(iArr, 0);
        StringBuilder sb = this.f16863a;
        sb.setLength(0);
        while (true) {
            OneDReader.m5485a(aVar, c, iArr);
            int a2 = m5501a(iArr);
            if (a2 >= 0) {
                char a3 = m5505a(a2);
                sb.append(a3);
                int i2 = c;
                for (int i3 : iArr) {
                    i2 += i3;
                }
                int c3 = aVar.m5829c(i2);
                if (a3 == '*') {
                    sb.deleteCharAt(sb.length() - 1);
                    int i4 = 0;
                    for (int i5 : iArr) {
                        i4 += i5;
                    }
                    if (c3 == c2 || !aVar.m5833b(c3)) {
                        throw NotFoundException.getNotFoundInstance();
                    } else if (sb.length() >= 2) {
                        m5503a(sb);
                        sb.setLength(sb.length() - 2);
                        float f = i;
                        return new Result(m5500b(sb), null, new ResultPoint[]{new ResultPoint((a[1] + a[0]) / 2.0f, f), new ResultPoint(c + (i4 / 2.0f), f)}, BarcodeFormat.CODE_93);
                    } else {
                        throw NotFoundException.getNotFoundInstance();
                    }
                } else {
                    c = c3;
                }
            } else {
                throw NotFoundException.getNotFoundInstance();
            }
        }
    }

    /* renamed from: a */
    public final int[] m5504a(BitArray aVar) throws NotFoundException {
        int c = aVar.m5830c();
        int c2 = aVar.m5829c(0);
        Arrays.fill(this.f16864b, 0);
        int[] iArr = this.f16864b;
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
                } else if (m5501a(iArr) == f16862e) {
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

    /* renamed from: a */
    public static int m5501a(int[] iArr) {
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
    public static char m5505a(int i) throws NotFoundException {
        int i2 = 0;
        while (true) {
            int[] iArr = f16861d;
            if (i2 >= iArr.length) {
                throw NotFoundException.getNotFoundInstance();
            } else if (iArr[i2] == i) {
                return f16860c[i2];
            } else {
                i2++;
            }
        }
    }

    /* renamed from: a */
    public static void m5503a(CharSequence charSequence) throws ChecksumException {
        int length = charSequence.length();
        m5502a(charSequence, length - 2, 20);
        m5502a(charSequence, length - 1, 15);
    }

    /* renamed from: a */
    public static void m5502a(CharSequence charSequence, int i, int i2) throws ChecksumException {
        int i3 = 0;
        int i4 = 1;
        for (int i5 = i - 1; i5 >= 0; i5--) {
            i3 += "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".indexOf(charSequence.charAt(i5)) * i4;
            i4++;
            if (i4 > i2) {
                i4 = 1;
            }
        }
        if (charSequence.charAt(i) != f16860c[i3 % 47]) {
            throw ChecksumException.getChecksumInstance();
        }
    }
}
