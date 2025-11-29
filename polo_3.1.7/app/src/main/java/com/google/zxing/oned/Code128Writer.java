package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.WriterException;
import com.tencent.smtt.sdk.TbsListener;
import e.j.b.o.b;
import e.j.b.s.c;
import e.j.b.s.r;
import java.util.ArrayList;
import java.util.Map;

/* loaded from: classes.dex */
public final class Code128Writer extends r {

    /* loaded from: classes.dex */
    public enum CType {
        UNCODABLE,
        ONE_DIGIT,
        TWO_DIGITS,
        FNC_1
    }

    @Override // e.j.b.s.r, e.j.b.m
    public b a(String str, BarcodeFormat barcodeFormat, int i2, int i3, Map<EncodeHintType, ?> map) throws WriterException {
        if (barcodeFormat == BarcodeFormat.CODE_128) {
            return super.a(str, barcodeFormat, i2, i3, map);
        }
        throw new IllegalArgumentException("Can only encode CODE_128, but got ".concat(String.valueOf(barcodeFormat)));
    }

    @Override // e.j.b.s.r
    public boolean[] a(String str) {
        int length = str.length();
        if (length <= 0 || length > 80) {
            throw new IllegalArgumentException("Contents length should be between 1 and 80 characters, but got ".concat(String.valueOf(length)));
        }
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            char charAt = str.charAt(i3);
            switch (charAt) {
                case TbsListener.ErrorCode.TPATCH_BACKUP_NOT_VALID /* 241 */:
                case TbsListener.ErrorCode.TPATCH_ENABLE_EXCEPTION /* 242 */:
                case 243:
                case 244:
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
                    case TbsListener.ErrorCode.TPATCH_BACKUP_NOT_VALID /* 241 */:
                        i8 = 102;
                        break;
                    case TbsListener.ErrorCode.TPATCH_ENABLE_EXCEPTION /* 242 */:
                        i8 = 97;
                        break;
                    case 243:
                        i8 = 96;
                        break;
                    case 244:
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
            arrayList.add(c.f11213a[i8]);
            i5 += i8 * i7;
            if (i4 != 0) {
                i7++;
            }
        }
        arrayList.add(c.f11213a[i5 % 103]);
        arrayList.add(c.f11213a[106]);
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
            i2 += r.a(zArr, i2, iArr2, true);
        }
        return zArr;
    }

    public static CType a(CharSequence charSequence, int i2) {
        int length = charSequence.length();
        if (i2 >= length) {
            return CType.UNCODABLE;
        }
        char charAt = charSequence.charAt(i2);
        if (charAt == 241) {
            return CType.FNC_1;
        }
        if (charAt < '0' || charAt > '9') {
            return CType.UNCODABLE;
        }
        int i3 = i2 + 1;
        if (i3 >= length) {
            return CType.ONE_DIGIT;
        }
        char charAt2 = charSequence.charAt(i3);
        if (charAt2 < '0' || charAt2 > '9') {
            return CType.ONE_DIGIT;
        }
        return CType.TWO_DIGITS;
    }

    public static int a(CharSequence charSequence, int i2, int i3) {
        CType a2;
        CType a3;
        char charAt;
        CType a4 = a(charSequence, i2);
        if (a4 == CType.ONE_DIGIT) {
            return 100;
        }
        if (a4 == CType.UNCODABLE) {
            return (i2 >= charSequence.length() || ((charAt = charSequence.charAt(i2)) >= ' ' && (i3 != 101 || charAt >= '`'))) ? 100 : 101;
        }
        if (i3 == 99) {
            return 99;
        }
        if (i3 != 100) {
            if (a4 == CType.FNC_1) {
                a4 = a(charSequence, i2 + 1);
            }
            return a4 == CType.TWO_DIGITS ? 99 : 100;
        } else if (a4 == CType.FNC_1 || (a2 = a(charSequence, i2 + 2)) == CType.UNCODABLE || a2 == CType.ONE_DIGIT) {
            return 100;
        } else {
            if (a2 == CType.FNC_1) {
                return a(charSequence, i2 + 3) == CType.TWO_DIGITS ? 99 : 100;
            }
            int i4 = i2 + 4;
            while (true) {
                a3 = a(charSequence, i4);
                if (a3 != CType.TWO_DIGITS) {
                    break;
                }
                i4 += 2;
            }
            return a3 == CType.ONE_DIGIT ? 100 : 99;
        }
    }
}
