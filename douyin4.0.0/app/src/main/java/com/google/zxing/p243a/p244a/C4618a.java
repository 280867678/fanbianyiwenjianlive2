package com.google.zxing.p243a.p244a;

import androidx.exifinterface.media.ExifInterface;
import com.alipay.sdk.p121g.C1685a;
import com.alipay.sdk.util.C1705g;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.zxing.FormatException;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.common.DecoderResult;
import com.google.zxing.common.reedsolomon.GenericGF;
import com.google.zxing.common.reedsolomon.ReedSolomonDecoder;
import com.google.zxing.common.reedsolomon.ReedSolomonException;
import com.google.zxing.p243a.AztecDetectorResult;
import com.niming.weipa.model.PayType;
import com.niming.weipa.model.WalletInfo;
import java.util.Arrays;

/* compiled from: Decoder.java */
/* renamed from: com.google.zxing.a.a.a */
/* loaded from: classes2.dex */
public final class C4618a {

    /* renamed from: a */
    private static final String[] f25667a = {"CTRL_PS", " ", "A", "B", "C", "D", ExifInterface.f6153em, "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", WalletInfo.SALES_TYPE_SHARE, "Q", "R", ExifInterface.f6152el, ExifInterface.f6164ex, "U", ExifInterface.f6158er, ExifInterface.f6154en, "X", "Y", "Z", "CTRL_LL", "CTRL_ML", "CTRL_DL", "CTRL_BS"};

    /* renamed from: b */
    private static final String[] f25668b = {"CTRL_PS", " ", "a", "b", "c", "d", "e", "f", "g", "h", "i", "j", "k", "l", "m", "n", "o", TtmlNode.f19464e, "q", "r", "s", "t", "u", "v", "w", "x", "y", "z", "CTRL_US", "CTRL_ML", "CTRL_DL", "CTRL_BS"};

    /* renamed from: c */
    private static final String[] f25669c = {"CTRL_PS", " ", "\u0001", "\u0002", "\u0003", "\u0004", "\u0005", "\u0006", "\u0007", "\b", "\t", "\n", "\u000b", "\f", "\r", "\u001b", "\u001c", "\u001d", "\u001e", "\u001f", "@", "\\", "^", "_", "`", "|", "~", "\u007f", "CTRL_LL", "CTRL_UL", "CTRL_PL", "CTRL_BS"};

    /* renamed from: d */
    private static final String[] f25670d = {"", "\r", "\r\n", ". ", ", ", ": ", "!", "\"", "#", "$", "%", C1685a.f11438b, "'", "(", ")", "*", "+", ",", "-", ".", "/", ":", C1705g.f11536b, "<", "=", ">", "?", "[", "]", "{", C1705g.f11538d, "CTRL_UL"};

    /* renamed from: e */
    private static final String[] f25671e = {"CTRL_PS", " ", "0", "1", "2", "3", PayType.TYPE_YUER, PayType.TYPE_DAICONG, "6", "7", "8", "9", ",", ".", "CTRL_UL", "CTRL_US"};

    /* renamed from: f */
    private AztecDetectorResult f25672f;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Decoder.java */
    /* renamed from: com.google.zxing.a.a.a$a */
    /* loaded from: classes2.dex */
    public enum EnumC4620a {
        UPPER,
        LOWER,
        MIXED,
        DIGIT,
        PUNCT,
        BINARY
    }

    /* renamed from: a */
    private static int m15998a(int i, boolean z) {
        return ((z ? 88 : 112) + (i << 4)) * i;
    }

    /* renamed from: a */
    public DecoderResult m15996a(AztecDetectorResult aVar) throws FormatException {
        this.f25672f = aVar;
        boolean[] d = m15989d(m15995a(aVar.m15649d()));
        DecoderResult dVar = new DecoderResult(m15991b(d), m15990c(d), null, null);
        dVar.m15663a(d.length);
        return dVar;
    }

    /* renamed from: a */
    public static String m15994a(boolean[] zArr) {
        return m15990c(zArr);
    }

    /* renamed from: c */
    private static String m15990c(boolean[] zArr) {
        int length = zArr.length;
        EnumC4620a aVar = EnumC4620a.UPPER;
        EnumC4620a aVar2 = EnumC4620a.UPPER;
        StringBuilder sb = new StringBuilder(20);
        EnumC4620a aVar3 = aVar;
        int i = 0;
        while (i < length) {
            if (aVar2 == EnumC4620a.BINARY) {
                if (length - i < 5) {
                    break;
                }
                int a = m15992a(zArr, i, 5);
                int i2 = i + 5;
                if (a == 0) {
                    if (length - i2 < 11) {
                        break;
                    }
                    a = m15992a(zArr, i2, 11) + 31;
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
                        sb.append((char) m15992a(zArr, i2, 8));
                        i2 += 8;
                        i3++;
                    }
                }
                aVar2 = aVar3;
            } else {
                int i4 = aVar2 == EnumC4620a.DIGIT ? 4 : 5;
                if (length - i < i4) {
                    break;
                }
                int a2 = m15992a(zArr, i, i4);
                i += i4;
                String a3 = m15997a(aVar2, a2);
                if (a3.startsWith("CTRL_")) {
                    aVar3 = m15999a(a3.charAt(5));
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
    private static EnumC4620a m15999a(char c) {
        if (c == 'B') {
            return EnumC4620a.BINARY;
        }
        if (c == 'D') {
            return EnumC4620a.DIGIT;
        }
        if (c == 'P') {
            return EnumC4620a.PUNCT;
        }
        switch (c) {
            case 'L':
                return EnumC4620a.LOWER;
            case 'M':
                return EnumC4620a.MIXED;
            default:
                return EnumC4620a.UPPER;
        }
    }

    /* renamed from: a */
    private static String m15997a(EnumC4620a aVar, int i) {
        switch (aVar) {
            case UPPER:
                return f25667a[i];
            case LOWER:
                return f25668b[i];
            case MIXED:
                return f25669c[i];
            case PUNCT:
                return f25670d[i];
            case DIGIT:
                return f25671e[i];
            default:
                throw new IllegalStateException("Bad table");
        }
    }

    /* renamed from: d */
    private boolean[] m15989d(boolean[] zArr) throws FormatException {
        GenericGF aVar;
        int i = 8;
        if (this.f25672f.m16002a() <= 2) {
            i = 6;
            aVar = GenericGF.f25943c;
        } else if (this.f25672f.m16002a() <= 8) {
            aVar = GenericGF.f25947g;
        } else if (this.f25672f.m16002a() <= 22) {
            i = 10;
            aVar = GenericGF.f25942b;
        } else {
            i = 12;
            aVar = GenericGF.f25941a;
        }
        int b = this.f25672f.m16001b();
        int length = zArr.length / i;
        if (length >= b) {
            int length2 = zArr.length % i;
            int[] iArr = new int[length];
            int i2 = 0;
            while (i2 < length) {
                iArr[i2] = m15992a(zArr, length2, i);
                i2++;
                length2 += i;
            }
            try {
                new ReedSolomonDecoder(aVar).m15602a(iArr, length - b);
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
    private boolean[] m15995a(BitMatrix bVar) {
        boolean c = this.f25672f.m16000c();
        int a = this.f25672f.m16002a();
        int i = (c ? 11 : 14) + (a << 2);
        int[] iArr = new int[i];
        boolean[] zArr = new boolean[m15998a(a, c)];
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
                    zArr[i9 + i14 + i15] = bVar.m15689a(iArr[i16], iArr[i17]);
                    int i18 = i12 - i15;
                    zArr[(i10 * 2) + i9 + i14 + i15] = bVar.m15689a(iArr[i17], iArr[i18]);
                    int i19 = i12 - i13;
                    zArr[(i10 * 4) + i9 + i14 + i15] = bVar.m15689a(iArr[i18], iArr[i19]);
                    zArr[(i10 * 6) + i9 + i14 + i15] = bVar.m15689a(iArr[i19], iArr[i16]);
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
    private static int m15992a(boolean[] zArr, int i, int i2) {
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
    private static byte m15993a(boolean[] zArr, int i) {
        int length = zArr.length - i;
        if (length >= 8) {
            return (byte) m15992a(zArr, i, 8);
        }
        return (byte) (m15992a(zArr, i, length) << (8 - length));
    }

    /* renamed from: b */
    static byte[] m15991b(boolean[] zArr) {
        byte[] bArr = new byte[(zArr.length + 7) / 8];
        for (int i = 0; i < bArr.length; i++) {
            bArr[i] = m15993a(zArr, i << 3);
        }
        return bArr;
    }
}
