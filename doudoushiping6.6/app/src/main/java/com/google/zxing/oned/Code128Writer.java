package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.WriterException;
import com.google.zxing.common.C7061b;
import com.tencent.smtt.sdk.TbsListener;
import java.util.ArrayList;
import java.util.Map;

/* loaded from: classes4.dex */
public final class Code128Writer extends AbstractC7135r {

    /* renamed from: a */
    private static final int f23409a = 103;

    /* renamed from: b */
    private static final int f23410b = 104;

    /* renamed from: c */
    private static final int f23411c = 105;

    /* renamed from: d */
    private static final int f23412d = 101;

    /* renamed from: e */
    private static final int f23413e = 100;

    /* renamed from: f */
    private static final int f23414f = 99;

    /* renamed from: g */
    private static final int f23415g = 106;

    /* renamed from: h */
    private static final char f23416h = 241;

    /* renamed from: i */
    private static final char f23417i = 242;

    /* renamed from: j */
    private static final char f23418j = 243;

    /* renamed from: k */
    private static final char f23419k = 244;

    /* renamed from: l */
    private static final int f23420l = 102;

    /* renamed from: m */
    private static final int f23421m = 97;

    /* renamed from: n */
    private static final int f23422n = 96;

    /* renamed from: o */
    private static final int f23423o = 101;

    /* renamed from: p */
    private static final int f23424p = 100;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes4.dex */
    public enum CType {
        UNCODABLE,
        ONE_DIGIT,
        TWO_DIGITS,
        FNC_1
    }

    @Override // com.google.zxing.oned.AbstractC7135r, com.google.zxing.AbstractC7116n
    /* renamed from: a */
    public C7061b mo46070a(String str, BarcodeFormat barcodeFormat, int i, int i2, Map<EncodeHintType, ?> map) throws WriterException {
        if (barcodeFormat == BarcodeFormat.CODE_128) {
            return super.mo46070a(str, barcodeFormat, i, i2, map);
        }
        throw new IllegalArgumentException("Can only encode CODE_128, but got ".concat(String.valueOf(barcodeFormat)));
    }

    @Override // com.google.zxing.oned.AbstractC7135r
    /* renamed from: a */
    public boolean[] mo46492a(String str) {
        int length = str.length();
        if (length <= 0 || length > 80) {
            throw new IllegalArgumentException("Contents length should be between 1 and 80 characters, but got ".concat(String.valueOf(length)));
        }
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            char charAt = str.charAt(i2);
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
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 1;
        while (i3 < length) {
            int a = m46532a(str, i3, i5);
            int i7 = 100;
            if (a == i5) {
                switch (str.charAt(i3)) {
                    case TbsListener.ErrorCode.TPATCH_BACKUP_NOT_VALID /* 241 */:
                        i7 = 102;
                        break;
                    case TbsListener.ErrorCode.TPATCH_ENABLE_EXCEPTION /* 242 */:
                        i7 = 97;
                        break;
                    case 243:
                        i7 = 96;
                        break;
                    case 244:
                        if (i5 == 101) {
                            i7 = 101;
                            break;
                        }
                        break;
                    default:
                        if (i5 != 100) {
                            if (i5 != 101) {
                                i7 = Integer.parseInt(str.substring(i3, i3 + 2));
                                i3++;
                                break;
                            } else {
                                i7 = str.charAt(i3) - ' ';
                                if (i7 < 0) {
                                    i7 += 96;
                                    break;
                                }
                            }
                        } else {
                            i7 = str.charAt(i3) - ' ';
                            break;
                        }
                        break;
                }
                i3++;
            } else {
                i7 = i5 == 0 ? a != 100 ? a != 101 ? 105 : 103 : 104 : a;
                i5 = a;
            }
            arrayList.add(C7120c.f23441a[i7]);
            i4 += i7 * i6;
            if (i3 != 0) {
                i6++;
            }
        }
        arrayList.add(C7120c.f23441a[i4 % 103]);
        arrayList.add(C7120c.f23441a[106]);
        int i8 = 0;
        for (int[] iArr : arrayList) {
            int i9 = i8;
            for (int i10 : iArr) {
                i9 += i10;
            }
            i8 = i9;
        }
        boolean[] zArr = new boolean[i8];
        for (int[] iArr2 : arrayList) {
            i += m46490b(zArr, i, iArr2, true);
        }
        return zArr;
    }

    /* renamed from: a */
    private static CType m46533a(CharSequence charSequence, int i) {
        int length = charSequence.length();
        if (i >= length) {
            return CType.UNCODABLE;
        }
        char charAt = charSequence.charAt(i);
        if (charAt == 241) {
            return CType.FNC_1;
        }
        if (charAt < '0' || charAt > '9') {
            return CType.UNCODABLE;
        }
        int i2 = i + 1;
        if (i2 >= length) {
            return CType.ONE_DIGIT;
        }
        char charAt2 = charSequence.charAt(i2);
        if (charAt2 < '0' || charAt2 > '9') {
            return CType.ONE_DIGIT;
        }
        return CType.TWO_DIGITS;
    }

    /* renamed from: a */
    private static int m46532a(CharSequence charSequence, int i, int i2) {
        CType a;
        CType a2;
        char charAt;
        CType a3 = m46533a(charSequence, i);
        if (a3 == CType.ONE_DIGIT) {
            return i2 == 101 ? 101 : 100;
        }
        if (a3 == CType.UNCODABLE) {
            return (i >= charSequence.length() || ((charAt = charSequence.charAt(i)) >= ' ' && (i2 != 101 || (charAt >= '`' && (charAt < 241 || charAt > 244))))) ? 100 : 101;
        }
        if (i2 == 101 && a3 == CType.FNC_1) {
            return 101;
        }
        if (i2 == 99) {
            return 99;
        }
        if (i2 != 100) {
            if (a3 == CType.FNC_1) {
                a3 = m46533a(charSequence, i + 1);
            }
            return a3 == CType.TWO_DIGITS ? 99 : 100;
        } else if (a3 == CType.FNC_1 || (a = m46533a(charSequence, i + 2)) == CType.UNCODABLE || a == CType.ONE_DIGIT) {
            return 100;
        } else {
            if (a == CType.FNC_1) {
                return m46533a(charSequence, i + 3) == CType.TWO_DIGITS ? 99 : 100;
            }
            int i3 = i + 4;
            while (true) {
                a2 = m46533a(charSequence, i3);
                if (a2 != CType.TWO_DIGITS) {
                    break;
                }
                i3 += 2;
            }
            return a2 == CType.ONE_DIGIT ? 100 : 99;
        }
    }
}
