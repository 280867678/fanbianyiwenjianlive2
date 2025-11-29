package com.google.zxing.q.b;

import com.google.zxing.common.d;
import java.text.DecimalFormat;
import tv.danmaku.ijk.media.player.i;

/* compiled from: DecodedBitStreamParser.java */
/* loaded from: classes2.dex */
final class b {

    /* renamed from: a  reason: collision with root package name */
    private static final char f7509a = 65520;

    /* renamed from: b  reason: collision with root package name */
    private static final char f7510b = 65521;

    /* renamed from: c  reason: collision with root package name */
    private static final char f7511c = 65522;

    /* renamed from: d  reason: collision with root package name */
    private static final char f7512d = 65523;
    private static final char e = 65524;
    private static final char f = 65525;
    private static final char g = 65526;
    private static final char h = 65527;
    private static final char i = 65528;
    private static final char j = 65529;
    private static final char k = 65530;
    private static final char l = 65531;
    private static final char m = 65532;
    private static final char n = 28;
    private static final char o = 29;
    private static final char p = 30;
    private static final String[] q = {"\nABCDEFGHIJKLMNOPQRSTUVWXYZ\ufffa\u001c\u001d\u001e\ufffb ￼\"#$%&'()*+,-./0123456789:\ufff1\ufff2\ufff3\ufff4\ufff8", "`abcdefghijklmnopqrstuvwxyz\ufffa\u001c\u001d\u001e\ufffb{￼}~\u007f;<=>?[\\]^_ ,./:@!|￼\ufff5\ufff6￼\ufff0\ufff2\ufff3\ufff4\ufff7", "ÀÁÂÃÄÅÆÇÈÉÊËÌÍÎÏÐÑÒÓÔÕÖ×ØÙÚ\ufffa\u001c\u001d\u001eÛÜÝÞßª¬±²³µ¹º¼½¾\u0080\u0081\u0082\u0083\u0084\u0085\u0086\u0087\u0088\u0089\ufff7 \ufff9\ufff3\ufff4\ufff8", "àáâãäåæçèéêëìíîïðñòóôõö÷øùú\ufffa\u001c\u001d\u001e\ufffbûüýþÿ¡¨«¯°´·¸»¿\u008a\u008b\u008c\u008d\u008e\u008f\u0090\u0091\u0092\u0093\u0094\ufff7 \ufff2\ufff9\ufff4\ufff8", "\u0000\u0001\u0002\u0003\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\ufffa￼￼\u001b\ufffb\u001c\u001d\u001e\u001f\u009f ¢£¤¥¦§©\u00ad®¶\u0095\u0096\u0097\u0098\u0099\u009a\u009b\u009c\u009d\u009e\ufff7 \ufff2\ufff3\ufff9\ufff8", "\u0000\u0001\u0002\u0003\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"#$%&'()*+,-./0123456789:;<=>?"};

    private b() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static d a(byte[] bArr, int i2) {
        String str;
        StringBuilder sb = new StringBuilder((int) i.X0);
        if (i2 == 2 || i2 == 3) {
            if (i2 == 2) {
                str = new DecimalFormat("0000000000".substring(0, c(bArr))).format(b(bArr));
            } else {
                str = d(bArr);
            }
            DecimalFormat decimalFormat = new DecimalFormat("000");
            String format = decimalFormat.format(a(bArr));
            String format2 = decimalFormat.format(e(bArr));
            sb.append(a(bArr, 10, 84));
            if (sb.toString().startsWith("[)>\u001e01\u001d")) {
                sb.insert(9, str + o + format + o + format2 + o);
            } else {
                sb.insert(0, str + o + format + o + format2 + o);
            }
        } else if (i2 == 4) {
            sb.append(a(bArr, 1, 93));
        } else if (i2 == 5) {
            sb.append(a(bArr, 1, 77));
        }
        return new d(bArr, sb.toString(), null, String.valueOf(i2));
    }

    private static int b(byte[] bArr) {
        return a(bArr, new byte[]{33, 34, 35, 36, 25, 26, 27, 28, 29, 30, 19, 20, 21, 22, 23, 24, 13, 14, 15, 16, 17, 18, 7, 8, 9, 10, com.liulishuo.filedownloader.model.b.f7959b, 12, 1, 2});
    }

    private static int c(byte[] bArr) {
        return a(bArr, new byte[]{39, 40, 41, 42, 31, 32});
    }

    private static String d(byte[] bArr) {
        return String.valueOf(new char[]{q[0].charAt(a(bArr, new byte[]{39, 40, 41, 42, 31, 32})), q[0].charAt(a(bArr, new byte[]{33, 34, 35, 36, 25, 26})), q[0].charAt(a(bArr, new byte[]{27, 28, 29, 30, 19, 20})), q[0].charAt(a(bArr, new byte[]{21, 22, 23, 24, 13, 14})), q[0].charAt(a(bArr, new byte[]{15, 16, 17, 18, 7, 8})), q[0].charAt(a(bArr, new byte[]{9, 10, com.liulishuo.filedownloader.model.b.f7959b, 12, 1, 2}))});
    }

    private static int e(byte[] bArr) {
        return a(bArr, new byte[]{55, 56, 57, 58, 59, 60, 49, 50, 51, 52});
    }

    private static int a(int i2, byte[] bArr) {
        int i3 = i2 - 1;
        return ((1 << (5 - (i3 % 6))) & bArr[i3 / 6]) == 0 ? 0 : 1;
    }

    private static int a(byte[] bArr, byte[] bArr2) {
        if (bArr2.length != 0) {
            int i2 = 0;
            for (int i3 = 0; i3 < bArr2.length; i3++) {
                i2 += a(bArr2[i3], bArr) << ((bArr2.length - i3) - 1);
            }
            return i2;
        }
        throw new IllegalArgumentException();
    }

    private static int a(byte[] bArr) {
        return a(bArr, new byte[]{53, 54, 43, 44, 45, 46, 47, 48, 37, 38});
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private static String a(byte[] bArr, int i2, int i3) {
        int i4;
        int i5;
        int i6;
        int i7;
        StringBuilder sb = new StringBuilder();
        int i8 = i2;
        int i9 = 0;
        int i10 = -1;
        int i11 = 0;
        while (i8 < i2 + i3) {
            char charAt = q[i9].charAt(bArr[i8]);
            switch (charAt) {
                case 65520:
                case 65521:
                case 65522:
                case 65523:
                case 65524:
                    i9 = charAt - f7509a;
                    i11 = i9;
                    i10 = 1;
                    break;
                case 65525:
                    i10 = 2;
                    i11 = i9;
                    i9 = 0;
                    break;
                case 65526:
                    i10 = 3;
                    i11 = i9;
                    i9 = 0;
                    break;
                case 65527:
                    i9 = 0;
                    i10 = -1;
                    break;
                case 65528:
                    i9 = 1;
                    i10 = -1;
                    break;
                case 65529:
                    i10 = -1;
                    break;
                case 65530:
                default:
                    sb.append(charAt);
                    break;
                case 65531:
                    i8 = i8 + 1 + 1 + 1 + 1 + 1;
                    sb.append(new DecimalFormat("000000000").format((bArr[i4] << 24) + (bArr[i5] << 18) + (bArr[i6] << 12) + (bArr[i7] << 6) + bArr[i8]));
                    break;
            }
            i10--;
            if (i10 == 0) {
                i9 = i11;
            }
            i8++;
        }
        while (sb.length() > 0 && sb.charAt(sb.length() - 1) == 65532) {
            sb.setLength(sb.length() - 1);
        }
        return sb.toString();
    }
}
