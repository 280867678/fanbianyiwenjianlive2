package com.google.zxing.s;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.WriterException;
import com.google.zxing.common.b;
import java.util.ArrayList;
import java.util.Map;
import tv.danmaku.ijk.media.player.i;

/* compiled from: Code128Writer.java */
/* loaded from: classes2.dex */
public final class d extends s {

    /* renamed from: a  reason: collision with root package name */
    private static final int f7607a = 103;

    /* renamed from: b  reason: collision with root package name */
    private static final int f7608b = 104;

    /* renamed from: c  reason: collision with root package name */
    private static final int f7609c = 105;

    /* renamed from: d  reason: collision with root package name */
    private static final int f7610d = 101;
    private static final int e = 100;
    private static final int f = 99;
    private static final int g = 106;
    private static final char h = 241;
    private static final char i = 242;
    private static final char j = 243;
    private static final char k = 244;
    private static final int l = 102;
    private static final int m = 97;
    private static final int n = 96;
    private static final int o = 101;
    private static final int p = 100;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Code128Writer.java */
    /* loaded from: classes2.dex */
    public enum a {
        UNCODABLE,
        ONE_DIGIT,
        TWO_DIGITS,
        FNC_1
    }

    @Override // com.google.zxing.s.s, com.google.zxing.n
    public b a(String str, BarcodeFormat barcodeFormat, int i2, int i3, Map<EncodeHintType, ?> map) throws WriterException {
        if (barcodeFormat == BarcodeFormat.CODE_128) {
            return super.a(str, barcodeFormat, i2, i3, map);
        }
        throw new IllegalArgumentException("Can only encode CODE_128, but got ".concat(String.valueOf(barcodeFormat)));
    }

    @Override // com.google.zxing.s.s
    public boolean[] a(String str) {
        int length = str.length();
        if (length <= 0 || length > 80) {
            throw new IllegalArgumentException("Contents length should be between 1 and 80 characters, but got ".concat(String.valueOf(length)));
        }
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            char charAt = str.charAt(i3);
            switch (charAt) {
                case 241:
                case 242:
                case 243:
                case i.Y0 /* 244 */:
                    break;
                default:
                    if (charAt <= 127) {
                        break;
                    } else {
                        throw new IllegalArgumentException("Bad character in input: ".concat(String.valueOf(charAt)));
                    }
            }
        }
        ArrayList<int[]> arrayList = new ArrayList();
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 1;
        while (i4 < length) {
            int a2 = a(str, i4, i6);
            int i8 = 100;
            if (a2 == i6) {
                switch (str.charAt(i4)) {
                    case 241:
                        i8 = 102;
                        break;
                    case 242:
                        i8 = 97;
                        break;
                    case 243:
                        i8 = 96;
                        break;
                    case i.Y0 /* 244 */:
                        if (i6 == 101) {
                            i8 = 101;
                            break;
                        }
                        break;
                    default:
                        if (i6 != 100) {
                            if (i6 != 101) {
                                i8 = Integer.parseInt(str.substring(i4, i4 + 2));
                                i4++;
                                break;
                            } else {
                                i8 = str.charAt(i4) - ' ';
                                if (i8 < 0) {
                                    i8 += 96;
                                    break;
                                }
                            }
                        } else {
                            i8 = str.charAt(i4) - ' ';
                            break;
                        }
                        break;
                }
                i4++;
            } else {
                i8 = i6 == 0 ? a2 != 100 ? a2 != 101 ? 105 : 103 : 104 : a2;
                i6 = a2;
            }
            arrayList.add(c.f7556a[i8]);
            i5 += i8 * i7;
            if (i4 != 0) {
                i7++;
            }
        }
        arrayList.add(c.f7556a[i5 % 103]);
        arrayList.add(c.f7556a[106]);
        int i9 = 0;
        for (int[] iArr : arrayList) {
            int i10 = i9;
            for (int i11 : iArr) {
                i10 += i11;
            }
            i9 = i10;
        }
        boolean[] zArr = new boolean[i9];
        for (int[] iArr2 : arrayList) {
            i2 += s.a(zArr, i2, iArr2, true);
        }
        return zArr;
    }

    private static a a(CharSequence charSequence, int i2) {
        int length = charSequence.length();
        if (i2 >= length) {
            return a.UNCODABLE;
        }
        char charAt = charSequence.charAt(i2);
        if (charAt == 241) {
            return a.FNC_1;
        }
        if (charAt < '0' || charAt > '9') {
            return a.UNCODABLE;
        }
        int i3 = i2 + 1;
        if (i3 >= length) {
            return a.ONE_DIGIT;
        }
        char charAt2 = charSequence.charAt(i3);
        if (charAt2 < '0' || charAt2 > '9') {
            return a.ONE_DIGIT;
        }
        return a.TWO_DIGITS;
    }

    private static int a(CharSequence charSequence, int i2, int i3) {
        a a2;
        a a3;
        char charAt;
        a a4 = a(charSequence, i2);
        if (a4 == a.ONE_DIGIT) {
            return 100;
        }
        if (a4 == a.UNCODABLE) {
            return (i2 >= charSequence.length() || ((charAt = charSequence.charAt(i2)) >= ' ' && (i3 != 101 || charAt >= '`'))) ? 100 : 101;
        }
        if (i3 == 99) {
            return 99;
        }
        if (i3 != 100) {
            if (a4 == a.FNC_1) {
                a4 = a(charSequence, i2 + 1);
            }
            return a4 == a.TWO_DIGITS ? 99 : 100;
        } else if (a4 == a.FNC_1 || (a2 = a(charSequence, i2 + 2)) == a.UNCODABLE || a2 == a.ONE_DIGIT) {
            return 100;
        } else {
            if (a2 == a.FNC_1) {
                return a(charSequence, i2 + 3) == a.TWO_DIGITS ? 99 : 100;
            }
            int i4 = i2 + 4;
            while (true) {
                a3 = a(charSequence, i4);
                if (a3 != a.TWO_DIGITS) {
                    break;
                }
                i4 += 2;
            }
            return a3 == a.ONE_DIGIT ? 100 : 99;
        }
    }
}
