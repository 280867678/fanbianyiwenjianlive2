package com.google.zxing.p223a.p224a;

import androidx.exifinterface.media.ExifInterface;
import com.alipay.sdk.p114g.C1473a;
import com.alipay.sdk.util.C1493g;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.zxing.FormatException;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.common.DecoderResult;
import com.google.zxing.common.reedsolomon.GenericGF;
import com.google.zxing.common.reedsolomon.ReedSolomonDecoder;
import com.google.zxing.common.reedsolomon.ReedSolomonException;
import com.google.zxing.p223a.AztecDetectorResult;
import com.niming.weipa.model.PayType;
import com.niming.weipa.model.WalletInfo;
import java.util.Arrays;

/* compiled from: Decoder.java */
/* renamed from: com.google.zxing.a.a.a */
/* loaded from: classes.dex */
public final class C4255a {

    /* renamed from: a */
    private static final String[] f23641a = {"CTRL_PS", " ", "A", "B", "C", "D", ExifInterface.f4742eg, "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", WalletInfo.SALES_TYPE_SHARE, "Q", "R", ExifInterface.f4741ef, ExifInterface.f4753er, "U", ExifInterface.f4747el, ExifInterface.f4743eh, "X", "Y", "Z", "CTRL_LL", "CTRL_ML", "CTRL_DL", "CTRL_BS"};

    /* renamed from: b */
    private static final String[] f23642b = {"CTRL_PS", " ", "a", "b", "c", "d", "e", "f", "g", "h", "i", "j", "k", "l", "m", "n", "o", TtmlNode.f17438e, "q", "r", "s", "t", "u", "v", "w", "x", "y", "z", "CTRL_US", "CTRL_ML", "CTRL_DL", "CTRL_BS"};

    /* renamed from: c */
    private static final String[] f23643c = {"CTRL_PS", " ", "\u0001", "\u0002", "\u0003", "\u0004", "\u0005", "\u0006", "\u0007", "\b", "\t", "\n", "\u000b", "\f", "\r", "\u001b", "\u001c", "\u001d", "\u001e", "\u001f", "@", "\\", "^", "_", "`", "|", "~", "\u007f", "CTRL_LL", "CTRL_UL", "CTRL_PL", "CTRL_BS"};

    /* renamed from: d */
    private static final String[] f23644d = {"", "\r", "\r\n", ". ", ", ", ": ", "!", "\"", "#", "$", "%", C1473a.f9908b, "'", "(", ")", "*", "+", ",", "-", ".", "/", ":", C1493g.f10006b, "<", "=", ">", "?", "[", "]", "{", C1493g.f10008d, "CTRL_UL"};

    /* renamed from: e */
    private static final String[] f23645e = {"CTRL_PS", " ", "0", "1", "2", "3", PayType.TYPE_YUER, PayType.TYPE_DAICONG, "6", "7", "8", "9", ",", ".", "CTRL_UL", "CTRL_US"};

    /* renamed from: f */
    private AztecDetectorResult f23646f;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Decoder.java */
    /* renamed from: com.google.zxing.a.a.a$a */
    /* loaded from: classes.dex */
    public enum EnumC4257a {
        UPPER,
        LOWER,
        MIXED,
        DIGIT,
        PUNCT,
        BINARY
    }

    /* renamed from: a */
    private static int m13413a(int i, boolean z) {
        return ((z ? 88 : 112) + (i << 4)) * i;
    }

    /* renamed from: a */
    public DecoderResult m13411a(AztecDetectorResult aVar) throws FormatException {
        this.f23646f = aVar;
        boolean[] d = m13404d(m13410a(aVar.m13064d()));
        DecoderResult dVar = new DecoderResult(m13406b(d), m13405c(d), null, null);
        dVar.m13078a(d.length);
        return dVar;
    }

    /* renamed from: a */
    public static String m13409a(boolean[] zArr) {
        return m13405c(zArr);
    }

    /* renamed from: c */
    private static String m13405c(boolean[] zArr) {
        int length = zArr.length;
        EnumC4257a aVar = EnumC4257a.UPPER;
        EnumC4257a aVar2 = EnumC4257a.UPPER;
        StringBuilder sb = new StringBuilder(20);
        EnumC4257a aVar3 = aVar;
        int i = 0;
        while (i < length) {
            if (aVar2 == EnumC4257a.BINARY) {
                if (length - i < 5) {
                    break;
                }
                int a = m13407a(zArr, i, 5);
                int i2 = i + 5;
                if (a == 0) {
                    if (length - i2 < 11) {
                        break;
                    }
                    a = m13407a(zArr, i2, 11) + 31;
                    i2 += 11;
                }
                int i3 = 0;
                while (true) {
                    if (i3 >= a) {
                        i = i2;
                        break;
                    } else if (length - i2 < 8) {
                        i = length;
                        break;
                    } else {
                        sb.append((char) m13407a(zArr, i2, 8));
                        i2 += 8;
                        i3++;
                    }
                }
                aVar2 = aVar3;
            } else {
                int i4 = aVar2 == EnumC4257a.DIGIT ? 4 : 5;
                if (length - i < i4) {
                    break;
                }
                int a2 = m13407a(zArr, i, i4);
                i += i4;
                String a3 = m13412a(aVar2, a2);
                if (a3.startsWith("CTRL_")) {
                    aVar3 = m13414a(a3.charAt(5));
                    if (a3.charAt(6) == 'L') {
                        aVar2 = aVar3;
                    } else {
                        aVar3 = aVar2;
                        aVar2 = aVar3;
                    }
                } else {
                    sb.append(a3);
                    aVar2 = aVar3;
                }
            }
        }
        return sb.toString();
    }

    /* renamed from: a */
    private static EnumC4257a m13414a(char c) {
        if (c == 'B') {
            return EnumC4257a.BINARY;
        }
        if (c == 'D') {
            return EnumC4257a.DIGIT;
        }
        if (c == 'P') {
            return EnumC4257a.PUNCT;
        }
        switch (c) {
            case 'L':
                return EnumC4257a.LOWER;
            case 'M':
                return EnumC4257a.MIXED;
            default:
                return EnumC4257a.UPPER;
        }
    }

    /* renamed from: a */
    private static String m13412a(EnumC4257a aVar, int i) {
        switch (aVar) {
            case UPPER:
                return f23641a[i];
            case LOWER:
                return f23642b[i];
            case MIXED:
                return f23643c[i];
            case PUNCT:
                return f23644d[i];
            case DIGIT:
                return f23645e[i];
            default:
                throw new IllegalStateException("Bad table");
        }
    }

    /* renamed from: d */
    private boolean[] m13404d(boolean[] zArr) throws FormatException {
        GenericGF aVar;
        int i = 8;
        if (this.f23646f.m13417a() <= 2) {
            i = 6;
            aVar = GenericGF.f23917c;
        } else if (this.f23646f.m13417a() <= 8) {
            aVar = GenericGF.f23921g;
        } else if (this.f23646f.m13417a() <= 22) {
            i = 10;
            aVar = GenericGF.f23916b;
        } else {
            i = 12;
            aVar = GenericGF.f23915a;
        }
        int b = this.f23646f.m13416b();
        int length = zArr.length / i;
        if (length >= b) {
            int length2 = zArr.length % i;
            int[] iArr = new int[length];
            int i2 = 0;
            while (i2 < length) {
                iArr[i2] = m13407a(zArr, length2, i);
                i2++;
                length2 += i;
            }
            try {
                new ReedSolomonDecoder(aVar).m13017a(iArr, length - b);
                int i3 = (1 << i) - 1;
                int i4 = 0;
                for (int i5 = 0; i5 < b; i5++) {
                    int i6 = iArr[i5];
                    if (i6 == 0 || i6 == i3) {
                        throw FormatException.getFormatInstance();
                    }
                    if (i6 == 1 || i6 == i3 - 1) {
                        i4++;
                    }
                }
                boolean[] zArr2 = new boolean[(b * i) - i4];
                int i7 = 0;
                for (int i8 = 0; i8 < b; i8++) {
                    int i9 = iArr[i8];
                    if (i9 == 1 || i9 == i3 - 1) {
                        Arrays.fill(zArr2, i7, (i7 + i) - 1, i9 > 1);
                        i7 += i - 1;
                    } else {
                        for (int i10 = i - 1; i10 >= 0; i10--) {
                            i7++;
                            zArr2[i7] = ((1 << i10) & i9) != 0;
                        }
                    }
                }
                return zArr2;
            } catch (ReedSolomonException e) {
                throw FormatException.getFormatInstance(e);
            }
        } else {
            throw FormatException.getFormatInstance();
        }
    }

    /* renamed from: a */
    private boolean[] m13410a(BitMatrix bVar) {
        boolean c = this.f23646f.m13415c();
        int a = this.f23646f.m13417a();
        int i = (c ? 11 : 14) + (a << 2);
        int[] iArr = new int[i];
        boolean[] zArr = new boolean[m13413a(a, c)];
        int i2 = 2;
        if (c) {
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = i3;
            }
        } else {
            int i4 = i / 2;
            int i5 = ((i + 1) + (((i4 - 1) / 15) * 2)) / 2;
            for (int i6 = 0; i6 < i4; i6++) {
                int i7 = (i6 / 15) + i6;
                iArr[(i4 - i6) - 1] = (i5 - i7) - 1;
                iArr[i4 + i6] = i7 + i5 + 1;
            }
        }
        int i8 = 0;
        int i9 = 0;
        while (i8 < a) {
            int i10 = ((a - i8) << i2) + (c ? 9 : 12);
            int i11 = i8 << 1;
            int i12 = (i - 1) - i11;
            int i13 = 0;
            while (i13 < i10) {
                int i14 = i13 << 1;
                int i15 = 0;
                while (i15 < i2) {
                    int i16 = i11 + i15;
                    int i17 = i11 + i13;
                    zArr[i9 + i14 + i15] = bVar.m13104a(iArr[i16], iArr[i17]);
                    int i18 = i12 - i15;
                    zArr[(i10 * 2) + i9 + i14 + i15] = bVar.m13104a(iArr[i17], iArr[i18]);
                    int i19 = i12 - i13;
                    zArr[(i10 * 4) + i9 + i14 + i15] = bVar.m13104a(iArr[i18], iArr[i19]);
                    zArr[(i10 * 6) + i9 + i14 + i15] = bVar.m13104a(iArr[i19], iArr[i16]);
                    i15++;
                    a = a;
                    c = c;
                    i2 = 2;
                }
                i13++;
                i2 = 2;
            }
            i9 += i10 << 3;
            i8++;
            i2 = 2;
        }
        return zArr;
    }

    /* renamed from: a */
    private static int m13407a(boolean[] zArr, int i, int i2) {
        int i3 = 0;
        for (int i4 = i; i4 < i + i2; i4++) {
            i3 <<= 1;
            if (zArr[i4]) {
                i3 |= 1;
            }
        }
        return i3;
    }

    /* renamed from: a */
    private static byte m13408a(boolean[] zArr, int i) {
        int length = zArr.length - i;
        if (length >= 8) {
            return (byte) m13407a(zArr, i, 8);
        }
        return (byte) (m13407a(zArr, i, length) << (8 - length));
    }

    /* renamed from: b */
    static byte[] m13406b(boolean[] zArr) {
        byte[] bArr = new byte[(zArr.length + 7) / 8];
        for (int i = 0; i < bArr.length; i++) {
            bArr[i] = m13408a(zArr, i << 3);
        }
        return bArr;
    }
}
