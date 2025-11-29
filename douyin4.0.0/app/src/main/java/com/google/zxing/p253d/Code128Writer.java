package com.google.zxing.p253d;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.WriterException;
import com.google.zxing.common.BitMatrix;
import java.util.ArrayList;
import java.util.Map;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: com.google.zxing.d.d */
/* loaded from: classes2.dex */
public final class Code128Writer extends OneDimensionalCodeWriter {

    /* renamed from: a */
    private static final int f26088a = 103;

    /* renamed from: b */
    private static final int f26089b = 104;

    /* renamed from: c */
    private static final int f26090c = 105;

    /* renamed from: d */
    private static final int f26091d = 101;

    /* renamed from: e */
    private static final int f26092e = 100;

    /* renamed from: f */
    private static final int f26093f = 99;

    /* renamed from: g */
    private static final int f26094g = 106;

    /* renamed from: h */
    private static final char f26095h = 241;

    /* renamed from: i */
    private static final char f26096i = 242;

    /* renamed from: j */
    private static final char f26097j = 243;

    /* renamed from: k */
    private static final char f26098k = 244;

    /* renamed from: l */
    private static final int f26099l = 102;

    /* renamed from: m */
    private static final int f26100m = 97;

    /* renamed from: n */
    private static final int f26101n = 96;

    /* renamed from: o */
    private static final int f26102o = 101;

    /* renamed from: p */
    private static final int f26103p = 100;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Code128Writer.java */
    /* renamed from: com.google.zxing.d.d$a */
    /* loaded from: classes2.dex */
    public enum EnumC4633a {
        UNCODABLE,
        ONE_DIGIT,
        TWO_DIGITS,
        FNC_1
    }

    @Override // com.google.zxing.p253d.OneDimensionalCodeWriter, com.google.zxing.Writer
    /* renamed from: a */
    public BitMatrix mo14989a(String str, BarcodeFormat barcodeFormat, int i, int i2, Map<EncodeHintType, ?> map) throws WriterException {
        if (barcodeFormat == BarcodeFormat.CODE_128) {
            return super.mo14989a(str, barcodeFormat, i, i2, map);
        }
        throw new IllegalArgumentException("Can only encode CODE_128, but got ".concat(String.valueOf(barcodeFormat)));
    }

    @Override // com.google.zxing.p253d.OneDimensionalCodeWriter
    /* renamed from: a */
    public boolean[] mo15443a(String str) {
        int length = str.length();
        if (length <= 0 || length > 80) {
            throw new IllegalArgumentException("Contents length should be between 1 and 80 characters, but got ".concat(String.valueOf(length)));
        }
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            char charAt = str.charAt(i2);
            switch (charAt) {
                case 241:
                case 242:
                case 243:
                case IjkMediaMeta.f37957aQ /* 244 */:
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
        while (true) {
            int i7 = 103;
            if (i3 < length) {
                int a = m15475a(str, i3, i5);
                if (a == i5) {
                    i7 = 101;
                    switch (str.charAt(i3)) {
                        case 241:
                            i7 = 102;
                            break;
                        case 242:
                            i7 = 97;
                            break;
                        case 243:
                            i7 = 96;
                            break;
                        case IjkMediaMeta.f37957aQ /* 244 */:
                            if (i5 != 101) {
                                i7 = 100;
                                break;
                            }
                            break;
                        default:
                            switch (i5) {
                                case 100:
                                    i7 = str.charAt(i3) - ' ';
                                    break;
                                case 101:
                                    i7 = str.charAt(i3) - ' ';
                                    if (i7 < 0) {
                                        i7 += 96;
                                        break;
                                    }
                                    break;
                                default:
                                    i7 = Integer.parseInt(str.substring(i3, i3 + 2));
                                    i3++;
                                    break;
                            }
                    }
                    i3++;
                } else {
                    if (i5 == 0) {
                        switch (a) {
                            case 100:
                                i7 = 104;
                                break;
                            case 101:
                                break;
                            default:
                                i7 = 105;
                                break;
                        }
                    } else {
                        i7 = a;
                    }
                    i5 = a;
                }
                arrayList.add(Code128Reader.f26072a[i7]);
                i4 += i7 * i6;
                if (i3 != 0) {
                    i6++;
                }
            } else {
                arrayList.add(Code128Reader.f26072a[i4 % 103]);
                arrayList.add(Code128Reader.f26072a[106]);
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
                    i += m15441b(zArr, i, iArr2, true);
                }
                return zArr;
            }
        }
    }

    /* renamed from: a */
    private static EnumC4633a m15476a(CharSequence charSequence, int i) {
        int length = charSequence.length();
        if (i >= length) {
            return EnumC4633a.UNCODABLE;
        }
        char charAt = charSequence.charAt(i);
        if (charAt == 241) {
            return EnumC4633a.FNC_1;
        }
        if (charAt < '0' || charAt > '9') {
            return EnumC4633a.UNCODABLE;
        }
        int i2 = i + 1;
        if (i2 >= length) {
            return EnumC4633a.ONE_DIGIT;
        }
        char charAt2 = charSequence.charAt(i2);
        if (charAt2 < '0' || charAt2 > '9') {
            return EnumC4633a.ONE_DIGIT;
        }
        return EnumC4633a.TWO_DIGITS;
    }

    /* renamed from: a */
    private static int m15475a(CharSequence charSequence, int i, int i2) {
        EnumC4633a a;
        EnumC4633a a2;
        char charAt;
        EnumC4633a a3 = m15476a(charSequence, i);
        if (a3 == EnumC4633a.ONE_DIGIT) {
            return 100;
        }
        if (a3 == EnumC4633a.UNCODABLE) {
            return (i >= charSequence.length() || ((charAt = charSequence.charAt(i)) >= ' ' && (i2 != 101 || charAt >= '`'))) ? 100 : 101;
        }
        if (i2 == 99) {
            return 99;
        }
        if (i2 != 100) {
            if (a3 == EnumC4633a.FNC_1) {
                a3 = m15476a(charSequence, i + 1);
            }
            return a3 == EnumC4633a.TWO_DIGITS ? 99 : 100;
        } else if (a3 == EnumC4633a.FNC_1 || (a = m15476a(charSequence, i + 2)) == EnumC4633a.UNCODABLE || a == EnumC4633a.ONE_DIGIT) {
            return 100;
        } else {
            if (a == EnumC4633a.FNC_1) {
                return m15476a(charSequence, i + 3) == EnumC4633a.TWO_DIGITS ? 99 : 100;
            }
            int i3 = i + 4;
            while (true) {
                a2 = m15476a(charSequence, i3);
                if (a2 != EnumC4633a.TWO_DIGITS) {
                    break;
                }
                i3 += 2;
            }
            return a2 == EnumC4633a.ONE_DIGIT ? 100 : 99;
        }
    }
}
