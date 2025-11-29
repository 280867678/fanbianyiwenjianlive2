package e.j.b.s;

import android.support.design.widget.FloatingActionButton;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.live.vod.widget.PlayStateParams;
import com.tencent.smtt.sdk.TbsListener;
import e.j.b.j;
import e.j.b.k;
import e.j.b.o.a;
import java.util.Arrays;
import java.util.Map;

/* compiled from: Code93Reader.java */
/* loaded from: classes.dex */
public final class f extends q {

    /* renamed from: c  reason: collision with root package name */
    public static final char[] f11219c = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".toCharArray();

    /* renamed from: d  reason: collision with root package name */
    public static final int[] f11220d;

    /* renamed from: e  reason: collision with root package name */
    public static final int f11221e;

    /* renamed from: a  reason: collision with root package name */
    public final StringBuilder f11222a = new StringBuilder(20);

    /* renamed from: b  reason: collision with root package name */
    public final int[] f11223b = new int[6];

    static {
        int[] iArr = {276, TbsListener.ErrorCode.THROWABLE_INITTESRUNTIMEENVIRONMENT, 324, TbsListener.ErrorCode.ERROR_TBSINSTALLER_ISTBSCORELEGAL_02, 296, 292, ConstantUtils.MSG_TYPE_ADDRESS, PlayStateParams.STATE_COMPLETED, 274, 266, 424, 420, TbsListener.ErrorCode.INFO_CORE_EXIST_NOT_LOAD, 404, TbsListener.ErrorCode.INFO_FORCE_SYSTEM_WEBVIEW_OUTER, 394, 360, 356, 354, 308, 282, 344, PlayStateParams.STATE_PREPARING, TbsListener.ErrorCode.TEST_THROWABLE_IS_NULL, 300, 278, 436, 434, 428, 422, TbsListener.ErrorCode.INFO_MISS_SDKEXTENSION_JAR_OLD, TbsListener.ErrorCode.INFO_CAN_NOT_USE_X5_TBS_NOTAVAILABLE, 364, 358, 310, TbsListener.ErrorCode.ERROR_CANLOADVIDEO_RETURN_NULL, TbsListener.ErrorCode.ERROR_UNMATCH_TBSCORE_VER_THIRDPARTY, 468, 466, 458, 366, 374, 430, 294, 474, FloatingActionButton.AUTO_MINI_LARGEST_SCREEN_WIDTH, TbsListener.ErrorCode.THROWABLE_QBSDK_INIT, 350};
        f11220d = iArr;
        f11221e = iArr[47];
    }

    public static String b(CharSequence charSequence) throws FormatException {
        char c2;
        int i2;
        int length = charSequence.length();
        StringBuilder sb = new StringBuilder(length);
        int i3 = 0;
        while (i3 < length) {
            char charAt = charSequence.charAt(i3);
            if (charAt < 'a' || charAt > 'd') {
                sb.append(charAt);
            } else if (i3 < length - 1) {
                i3++;
                char charAt2 = charSequence.charAt(i3);
                switch (charAt) {
                    case 'a':
                        if (charAt2 >= 'A' && charAt2 <= 'Z') {
                            i2 = charAt2 - '@';
                            c2 = (char) i2;
                            break;
                        } else {
                            throw FormatException.getFormatInstance();
                        }
                        break;
                    case 'b':
                        if (charAt2 >= 'A' && charAt2 <= 'E') {
                            i2 = charAt2 - '&';
                        } else if (charAt2 >= 'F' && charAt2 <= 'J') {
                            i2 = charAt2 - 11;
                        } else if (charAt2 >= 'K' && charAt2 <= 'O') {
                            i2 = charAt2 + 16;
                        } else if (charAt2 < 'P' || charAt2 > 'S') {
                            if (charAt2 >= 'T' && charAt2 <= 'Z') {
                                c2 = 127;
                                break;
                            } else {
                                throw FormatException.getFormatInstance();
                            }
                        } else {
                            i2 = charAt2 + '+';
                        }
                        c2 = (char) i2;
                        break;
                    case 'c':
                        if (charAt2 >= 'A' && charAt2 <= 'O') {
                            i2 = charAt2 - ' ';
                            c2 = (char) i2;
                            break;
                        } else if (charAt2 == 'Z') {
                            c2 = ':';
                            break;
                        } else {
                            throw FormatException.getFormatInstance();
                        }
                    case 'd':
                        if (charAt2 >= 'A' && charAt2 <= 'Z') {
                            i2 = charAt2 + ' ';
                            c2 = (char) i2;
                            break;
                        } else {
                            throw FormatException.getFormatInstance();
                        }
                    default:
                        c2 = 0;
                        break;
                }
                sb.append(c2);
            } else {
                throw FormatException.getFormatInstance();
            }
            i3++;
        }
        return sb.toString();
    }

    @Override // e.j.b.s.q
    public j a(int i2, a aVar, Map<DecodeHintType, ?> map) throws NotFoundException, ChecksumException, FormatException {
        int[] a2;
        int c2 = aVar.c(a(aVar)[1]);
        int c3 = aVar.c();
        int[] iArr = this.f11223b;
        Arrays.fill(iArr, 0);
        StringBuilder sb = this.f11222a;
        sb.setLength(0);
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
                    sb.deleteCharAt(sb.length() - 1);
                    int i5 = 0;
                    for (int i6 : iArr) {
                        i5 += i6;
                    }
                    if (c4 == c3 || !aVar.b(c4)) {
                        throw NotFoundException.getNotFoundInstance();
                    } else if (sb.length() >= 2) {
                        a(sb);
                        sb.setLength(sb.length() - 2);
                        float f2 = i2;
                        return new j(b(sb), null, new k[]{new k((a2[1] + a2[0]) / 2.0f, f2), new k(c2 + (i5 / 2.0f), f2)}, BarcodeFormat.CODE_93);
                    } else {
                        throw NotFoundException.getNotFoundInstance();
                    }
                } else {
                    c2 = c4;
                }
            } else {
                throw NotFoundException.getNotFoundInstance();
            }
        }
    }

    public final int[] a(a aVar) throws NotFoundException {
        int c2 = aVar.c();
        int c3 = aVar.c(0);
        Arrays.fill(this.f11223b, 0);
        int[] iArr = this.f11223b;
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
                } else if (a(iArr) == f11221e) {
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

    public static int a(int[] iArr) {
        int i2 = 0;
        for (int i3 : iArr) {
            i2 += i3;
        }
        int length = iArr.length;
        int i4 = 0;
        for (int i5 = 0; i5 < length; i5++) {
            int round = Math.round((iArr[i5] * 9.0f) / i2);
            if (round <= 0 || round > 4) {
                return -1;
            }
            if ((i5 & 1) == 0) {
                int i6 = i4;
                for (int i7 = 0; i7 < round; i7++) {
                    i6 = (i6 << 1) | 1;
                }
                i4 = i6;
            } else {
                i4 <<= round;
            }
        }
        return i4;
    }

    public static char a(int i2) throws NotFoundException {
        int i3 = 0;
        while (true) {
            int[] iArr = f11220d;
            if (i3 >= iArr.length) {
                throw NotFoundException.getNotFoundInstance();
            } else if (iArr[i3] == i2) {
                return f11219c[i3];
            } else {
                i3++;
            }
        }
    }

    public static void a(CharSequence charSequence) throws ChecksumException {
        int length = charSequence.length();
        a(charSequence, length - 2, 20);
        a(charSequence, length - 1, 15);
    }

    public static void a(CharSequence charSequence, int i2, int i3) throws ChecksumException {
        int i4 = 0;
        int i5 = 1;
        for (int i6 = i2 - 1; i6 >= 0; i6--) {
            i4 += "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".indexOf(charSequence.charAt(i6)) * i5;
            i5++;
            if (i5 > i3) {
                i5 = 1;
            }
        }
        if (charSequence.charAt(i2) != f11219c[i4 % 47]) {
            throw ChecksumException.getChecksumInstance();
        }
    }
}
