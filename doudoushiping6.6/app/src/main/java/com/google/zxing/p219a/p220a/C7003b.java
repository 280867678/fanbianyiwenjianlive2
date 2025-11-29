package com.google.zxing.p219a.p220a;

import com.google.zxing.common.C7063d;
import com.one.cucumber.entity.event.WatchPreEvent;
import com.tencent.tinker.loader.shareutil.ShareElfFile;
import com.umeng.commonsdk.proguard.C16075n;
import java.text.DecimalFormat;
import org.eclipse.jetty.http.AbstractC20557o;

/* renamed from: com.google.zxing.a.a.b */
/* loaded from: classes4.dex */
final class C7003b {

    /* renamed from: a */
    private static final char f23014a = 65520;

    /* renamed from: b */
    private static final char f23015b = 65521;

    /* renamed from: c */
    private static final char f23016c = 65522;

    /* renamed from: d */
    private static final char f23017d = 65523;

    /* renamed from: e */
    private static final char f23018e = 65524;

    /* renamed from: f */
    private static final char f23019f = 65525;

    /* renamed from: g */
    private static final char f23020g = 65526;

    /* renamed from: h */
    private static final char f23021h = 65527;

    /* renamed from: i */
    private static final char f23022i = 65528;

    /* renamed from: j */
    private static final char f23023j = 65529;

    /* renamed from: k */
    private static final char f23024k = 65530;

    /* renamed from: l */
    private static final char f23025l = 65531;

    /* renamed from: m */
    private static final char f23026m = 65532;

    /* renamed from: n */
    private static final char f23027n = 28;

    /* renamed from: o */
    private static final char f23028o = 29;

    /* renamed from: p */
    private static final char f23029p = 30;

    /* renamed from: q */
    private static final String[] f23030q = {"\nABCDEFGHIJKLMNOPQRSTUVWXYZ\ufffa\u001c\u001d\u001e\ufffb ￼\"#$%&'()*+,-./0123456789:\ufff1\ufff2\ufff3\ufff4\ufff8", "`abcdefghijklmnopqrstuvwxyz\ufffa\u001c\u001d\u001e\ufffb{￼}~\u007f;<=>?[\\]^_ ,./:@!|￼\ufff5\ufff6￼\ufff0\ufff2\ufff3\ufff4\ufff7", "ÀÁÂÃÄÅÆÇÈÉÊËÌÍÎÏÐÑÒÓÔÕÖ×ØÙÚ\ufffa\u001c\u001d\u001eÛÜÝÞßª¬±²³µ¹º¼½¾\u0080\u0081\u0082\u0083\u0084\u0085\u0086\u0087\u0088\u0089\ufff7 \ufff9\ufff3\ufff4\ufff8", "àáâãäåæçèéêëìíîïðñòóôõö÷øùú\ufffa\u001c\u001d\u001e\ufffbûüýþÿ¡¨«¯°´·¸»¿\u008a\u008b\u008c\u008d\u008e\u008f\u0090\u0091\u0092\u0093\u0094\ufff7 \ufff2\ufff9\ufff4\ufff8", "\u0000\u0001\u0002\u0003\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\ufffa￼￼\u001b\ufffb\u001c\u001d\u001e\u001f\u009f ¢£¤¥¦§©\u00ad®¶\u0095\u0096\u0097\u0098\u0099\u009a\u009b\u009c\u009d\u009e\ufff7 \ufff2\ufff3\ufff9\ufff8", "\u0000\u0001\u0002\u0003\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"#$%&'()*+,-./0123456789:;<=>?"};

    private C7003b() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static C7063d m47093a(byte[] bArr, int i) {
        String str;
        StringBuilder sb = new StringBuilder(144);
        if (i == 2 || i == 3) {
            if (i == 2) {
                str = new DecimalFormat("0000000000".substring(0, m47089c(bArr))).format(m47088d(bArr));
            } else {
                str = m47087e(bArr);
            }
            DecimalFormat decimalFormat = new DecimalFormat("000");
            String format = decimalFormat.format(m47094a(bArr));
            String format2 = decimalFormat.format(m47090b(bArr));
            sb.append(m47092a(bArr, 10, 84));
            if (sb.toString().startsWith("[)>\u001e01\u001d")) {
                sb.insert(9, str + f23028o + format + f23028o + format2 + f23028o);
            } else {
                sb.insert(0, str + f23028o + format + f23028o + format2 + f23028o);
            }
        } else if (i == 4) {
            sb.append(m47092a(bArr, 1, 93));
        } else if (i == 5) {
            sb.append(m47092a(bArr, 1, 77));
        }
        return new C7063d(bArr, sb.toString(), null, String.valueOf(i));
    }

    /* renamed from: a */
    private static int m47095a(int i, byte[] bArr) {
        int i2 = i - 1;
        return ((1 << (5 - (i2 % 6))) & bArr[i2 / 6]) == 0 ? 0 : 1;
    }

    /* renamed from: a */
    private static int m47091a(byte[] bArr, byte[] bArr2) {
        if (bArr2.length != 0) {
            int i = 0;
            for (int i2 = 0; i2 < bArr2.length; i2++) {
                i += m47095a(bArr2[i2], bArr) << ((bArr2.length - i2) - 1);
            }
            return i;
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: a */
    private static int m47094a(byte[] bArr) {
        return m47091a(bArr, new byte[]{53, 54, 43, 44, 45, 46, 47, 48, 37, 38});
    }

    /* renamed from: b */
    private static int m47090b(byte[] bArr) {
        return m47091a(bArr, new byte[]{55, 56, 57, AbstractC20557o.f63714a, AbstractC20557o.f63719f, 60, 49, 50, 51, 52});
    }

    /* renamed from: c */
    private static int m47089c(byte[] bArr) {
        return m47091a(bArr, new byte[]{39, 40, 41, 42, 31, AbstractC20557o.f63715b});
    }

    /* renamed from: d */
    private static int m47088d(byte[] bArr) {
        return m47091a(bArr, new byte[]{33, 34, 35, 36, 25, 26, 27, 28, 29, WatchPreEvent.CHIOCE, 19, WatchPreEvent.NO_CHIOCE, 21, 22, 23, 24, 13, C16075n.f50005l, C16075n.f50006m, C16075n.f50007n, 17, 18, 7, 8, 9, 10, 11, 12, 1, 2});
    }

    /* renamed from: e */
    private static String m47087e(byte[] bArr) {
        return String.valueOf(new char[]{f23030q[0].charAt(m47091a(bArr, new byte[]{39, 40, 41, 42, 31, AbstractC20557o.f63715b})), f23030q[0].charAt(m47091a(bArr, new byte[]{33, 34, 35, 36, 25, 26})), f23030q[0].charAt(m47091a(bArr, new byte[]{27, 28, 29, WatchPreEvent.CHIOCE, 19, WatchPreEvent.NO_CHIOCE})), f23030q[0].charAt(m47091a(bArr, new byte[]{21, 22, 23, 24, 13, C16075n.f50005l})), f23030q[0].charAt(m47091a(bArr, new byte[]{C16075n.f50006m, C16075n.f50007n, 17, 18, 7, 8})), f23030q[0].charAt(m47091a(bArr, new byte[]{9, 10, 11, 12, 1, 2}))});
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: a */
    private static String m47092a(byte[] bArr, int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        StringBuilder sb = new StringBuilder();
        int i7 = i;
        int i8 = 0;
        int i9 = -1;
        int i10 = 0;
        while (i7 < i + i2) {
            char charAt = f23030q[i8].charAt(bArr[i7]);
            switch (charAt) {
                case 65520:
                case ShareElfFile.SectionHeader.SHN_ABS /* 65521 */:
                case ShareElfFile.SectionHeader.SHN_COMMON /* 65522 */:
                case 65523:
                case 65524:
                    i8 = charAt - f23014a;
                    i10 = i8;
                    i9 = 1;
                    break;
                case 65525:
                    i9 = 2;
                    i10 = i8;
                    i8 = 0;
                    break;
                case 65526:
                    i9 = 3;
                    i10 = i8;
                    i8 = 0;
                    break;
                case 65527:
                    i8 = 0;
                    i9 = -1;
                    break;
                case 65528:
                    i8 = 1;
                    i9 = -1;
                    break;
                case 65529:
                    i9 = -1;
                    break;
                case 65530:
                default:
                    sb.append(charAt);
                    break;
                case 65531:
                    i7 = i7 + 1 + 1 + 1 + 1 + 1;
                    sb.append(new DecimalFormat("000000000").format((bArr[i3] << 24) + (bArr[i4] << 18) + (bArr[i5] << 12) + (bArr[i6] << 6) + bArr[i7]));
                    break;
            }
            i9--;
            if (i9 == 0) {
                i8 = i10;
            }
            i7++;
        }
        while (sb.length() > 0 && sb.charAt(sb.length() - 1) == 65532) {
            sb.setLength(sb.length() - 1);
        }
        return sb.toString();
    }
}
