package com.google.zxing.pdf417.p239a;

import com.google.zxing.FormatException;
import com.google.zxing.pdf417.PDF417ResultMetadata;
import java.io.ByteArrayOutputStream;
import java.math.BigInteger;
import java.nio.charset.Charset;
import java.util.Arrays;

/* compiled from: DecodedBitStreamParser.java */
/* renamed from: com.google.zxing.pdf417.a.e */
/* loaded from: classes.dex */
final class C4287e {

    /* renamed from: A */
    private static final char[] f24293A = ";<>@[\\]_`~!\r\t,:\n-.$/\"|*()?{}'".toCharArray();

    /* renamed from: B */
    private static final char[] f24294B = "0123456789&\r\t,:#-.$/+%*=^".toCharArray();

    /* renamed from: C */
    private static final BigInteger[] f24295C;

    /* renamed from: D */
    private static final int f24296D = 2;

    /* renamed from: a */
    private static final int f24297a = 900;

    /* renamed from: b */
    private static final int f24298b = 901;

    /* renamed from: c */
    private static final int f24299c = 902;

    /* renamed from: d */
    private static final int f24300d = 924;

    /* renamed from: e */
    private static final int f24301e = 925;

    /* renamed from: f */
    private static final int f24302f = 926;

    /* renamed from: g */
    private static final int f24303g = 927;

    /* renamed from: h */
    private static final int f24304h = 928;

    /* renamed from: i */
    private static final int f24305i = 923;

    /* renamed from: j */
    private static final int f24306j = 922;

    /* renamed from: k */
    private static final int f24307k = 913;

    /* renamed from: l */
    private static final int f24308l = 15;

    /* renamed from: m */
    private static final int f24309m = 0;

    /* renamed from: n */
    private static final int f24310n = 1;

    /* renamed from: o */
    private static final int f24311o = 2;

    /* renamed from: p */
    private static final int f24312p = 3;

    /* renamed from: q */
    private static final int f24313q = 4;

    /* renamed from: r */
    private static final int f24314r = 5;

    /* renamed from: s */
    private static final int f24315s = 6;

    /* renamed from: t */
    private static final int f24316t = 25;

    /* renamed from: u */
    private static final int f24317u = 27;

    /* renamed from: v */
    private static final int f24318v = 27;

    /* renamed from: w */
    private static final int f24319w = 28;

    /* renamed from: x */
    private static final int f24320x = 28;

    /* renamed from: y */
    private static final int f24321y = 29;

    /* renamed from: z */
    private static final int f24322z = 29;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DecodedBitStreamParser.java */
    /* renamed from: com.google.zxing.pdf417.a.e$a */
    /* loaded from: classes.dex */
    public enum EnumC4289a {
        ALPHA,
        LOWER,
        MIXED,
        PUNCT,
        ALPHA_SHIFT,
        PUNCT_SHIFT
    }

    static {
        BigInteger[] bigIntegerArr = new BigInteger[16];
        f24295C = bigIntegerArr;
        bigIntegerArr[0] = BigInteger.ONE;
        BigInteger valueOf = BigInteger.valueOf(900L);
        f24295C[1] = valueOf;
        int i = 2;
        while (true) {
            BigInteger[] bigIntegerArr2 = f24295C;
            if (i < bigIntegerArr2.length) {
                bigIntegerArr2[i] = bigIntegerArr2[i - 1].multiply(valueOf);
                i++;
            } else {
                return;
            }
        }
    }

    private C4287e() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:17:0x004e  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.google.zxing.common.DecoderResult m12602a(int[] r6, java.lang.String r7) throws com.google.zxing.FormatException {
        /*
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            int r1 = r6.length
            r2 = 1
            int r1 = r1 << r2
            r0.<init>(r1)
            java.nio.charset.Charset r1 = java.nio.charset.StandardCharsets.ISO_8859_1
            r2 = r6[r2]
            com.google.zxing.pdf417.c r3 = new com.google.zxing.pdf417.c
            r3.<init>()
            r4 = 2
        L_0x0012:
            r5 = 0
            r5 = r6[r5]
            if (r4 >= r5) goto L_0x006d
            r5 = 913(0x391, float:1.28E-42)
            if (r2 == r5) goto L_0x0058
            switch(r2) {
                case 900: goto L_0x0053;
                case 901: goto L_0x004e;
                case 902: goto L_0x0049;
                default: goto L_0x001e;
            }
        L_0x001e:
            switch(r2) {
                case 922: goto L_0x0044;
                case 923: goto L_0x0044;
                case 924: goto L_0x004e;
                case 925: goto L_0x0041;
                case 926: goto L_0x003e;
                case 927: goto L_0x002d;
                case 928: goto L_0x0028;
                default: goto L_0x0021;
            }
        L_0x0021:
            int r4 = r4 + (-1)
            int r2 = m12603a(r6, r4, r0)
            goto L_0x0060
        L_0x0028:
            int r2 = m12604a(r6, r4, r3)
            goto L_0x0060
        L_0x002d:
            int r2 = r4 + 1
            r1 = r6[r4]
            com.google.zxing.common.CharacterSetECI r1 = com.google.zxing.common.CharacterSetECI.getCharacterSetECIByValue(r1)
            java.lang.String r1 = r1.name()
            java.nio.charset.Charset r1 = java.nio.charset.Charset.forName(r1)
            goto L_0x0060
        L_0x003e:
            int r2 = r4 + 2
            goto L_0x0060
        L_0x0041:
            int r2 = r4 + 1
            goto L_0x0060
        L_0x0044:
            com.google.zxing.FormatException r6 = com.google.zxing.FormatException.getFormatInstance()
            throw r6
        L_0x0049:
            int r2 = m12600b(r6, r4, r0)
            goto L_0x0060
        L_0x004e:
            int r2 = m12606a(r2, r6, r1, r4, r0)
            goto L_0x0060
        L_0x0053:
            int r2 = m12603a(r6, r4, r0)
            goto L_0x0060
        L_0x0058:
            int r2 = r4 + 1
            r4 = r6[r4]
            char r4 = (char) r4
            r0.append(r4)
        L_0x0060:
            int r4 = r6.length
            if (r2 >= r4) goto L_0x0068
            int r4 = r2 + 1
            r2 = r6[r2]
            goto L_0x0012
        L_0x0068:
            com.google.zxing.FormatException r6 = com.google.zxing.FormatException.getFormatInstance()
            throw r6
        L_0x006d:
            int r6 = r0.length()
            if (r6 == 0) goto L_0x0081
            com.google.zxing.common.d r6 = new com.google.zxing.common.d
            java.lang.String r0 = r0.toString()
            r1 = 0
            r6.<init>(r1, r0, r1, r7)
            r6.m13076a(r3)
            return r6
        L_0x0081:
            com.google.zxing.FormatException r6 = com.google.zxing.FormatException.getFormatInstance()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.p239a.C4287e.m12602a(int[], java.lang.String):com.google.zxing.common.d");
    }

    /* renamed from: a */
    static int m12604a(int[] iArr, int i, PDF417ResultMetadata cVar) throws FormatException {
        if (i + 2 <= iArr[0]) {
            int[] iArr2 = new int[2];
            int i2 = i;
            int i3 = 0;
            while (i3 < 2) {
                iArr2[i3] = iArr[i2];
                i3++;
                i2++;
            }
            cVar.m12523a(Integer.parseInt(m12605a(iArr2, 2)));
            StringBuilder sb = new StringBuilder();
            int a = m12603a(iArr, i2, sb);
            cVar.m12521a(sb.toString());
            int i4 = iArr[a] == f24305i ? a + 1 : -1;
            while (a < iArr[0]) {
                switch (iArr[a]) {
                    case f24306j /* 922 */:
                        a++;
                        cVar.m12520a(true);
                        break;
                    case f24305i /* 923 */:
                        int i5 = a + 1;
                        switch (iArr[i5]) {
                            case 0:
                                StringBuilder sb2 = new StringBuilder();
                                a = m12603a(iArr, i5 + 1, sb2);
                                cVar.m12510d(sb2.toString());
                                continue;
                            case 1:
                                StringBuilder sb3 = new StringBuilder();
                                a = m12600b(iArr, i5 + 1, sb3);
                                cVar.m12517b(Integer.parseInt(sb3.toString()));
                                continue;
                            case 2:
                                StringBuilder sb4 = new StringBuilder();
                                a = m12600b(iArr, i5 + 1, sb4);
                                cVar.m12516b(Long.parseLong(sb4.toString()));
                                continue;
                            case 3:
                                StringBuilder sb5 = new StringBuilder();
                                a = m12603a(iArr, i5 + 1, sb5);
                                cVar.m12515b(sb5.toString());
                                continue;
                            case 4:
                                StringBuilder sb6 = new StringBuilder();
                                a = m12603a(iArr, i5 + 1, sb6);
                                cVar.m12512c(sb6.toString());
                                continue;
                            case 5:
                                StringBuilder sb7 = new StringBuilder();
                                a = m12600b(iArr, i5 + 1, sb7);
                                cVar.m12522a(Long.parseLong(sb7.toString()));
                                continue;
                            case 6:
                                StringBuilder sb8 = new StringBuilder();
                                a = m12600b(iArr, i5 + 1, sb8);
                                cVar.m12513c(Integer.parseInt(sb8.toString()));
                                continue;
                            default:
                                throw FormatException.getFormatInstance();
                        }
                    default:
                        throw FormatException.getFormatInstance();
                }
            }
            if (i4 != -1) {
                int i6 = a - i4;
                if (cVar.m12511d()) {
                    i6--;
                }
                cVar.m12519a(Arrays.copyOfRange(iArr, i4, i6 + i4));
            }
            return a;
        }
        throw FormatException.getFormatInstance();
    }

    /* renamed from: a */
    private static int m12603a(int[] iArr, int i, StringBuilder sb) {
        int[] iArr2 = new int[(iArr[0] - i) << 1];
        int[] iArr3 = new int[(iArr[0] - i) << 1];
        boolean z = false;
        int i2 = 0;
        while (i < iArr[0] && !z) {
            int i3 = i + 1;
            int i4 = iArr[i];
            if (i4 < 900) {
                iArr2[i2] = i4 / 30;
                iArr2[i2 + 1] = i4 % 30;
                i2 += 2;
                i = i3;
            } else if (i4 != f24307k) {
                if (i4 != 928) {
                    switch (i4) {
                        case 900:
                            i2++;
                            iArr2[i2] = 900;
                            i = i3;
                            break;
                        case 901:
                        case 902:
                            break;
                        default:
                            switch (i4) {
                                case f24306j /* 922 */:
                                case f24305i /* 923 */:
                                case f24300d /* 924 */:
                                    break;
                                default:
                                    i = i3;
                                    break;
                            }
                    }
                }
                i = i3 - 1;
                z = true;
            } else {
                iArr2[i2] = f24307k;
                i = i3 + 1;
                iArr3[i2] = iArr[i3];
                i2++;
            }
        }
        m12601a(iArr2, iArr3, i2, sb);
        return i;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: a */
    private static void m12601a(int[] iArr, int[] iArr2, int i, StringBuilder sb) {
        char c;
        EnumC4289a aVar = EnumC4289a.ALPHA;
        EnumC4289a aVar2 = EnumC4289a.ALPHA;
        EnumC4289a aVar3 = aVar;
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = iArr[i2];
            switch (aVar3) {
                case ALPHA:
                    if (i3 < 26) {
                        c = (char) (i3 + 65);
                        break;
                    } else {
                        if (i3 != 900) {
                            if (i3 != f24307k) {
                                switch (i3) {
                                    case 26:
                                        c = ' ';
                                        break;
                                    case 27:
                                        aVar3 = EnumC4289a.LOWER;
                                        c = 0;
                                        break;
                                    case 28:
                                        aVar3 = EnumC4289a.MIXED;
                                        c = 0;
                                        break;
                                    case 29:
                                        c = 0;
                                        aVar2 = aVar3;
                                        aVar3 = EnumC4289a.PUNCT_SHIFT;
                                        break;
                                }
                            } else {
                                sb.append((char) iArr2[i2]);
                                c = 0;
                                break;
                            }
                        } else {
                            aVar3 = EnumC4289a.ALPHA;
                        }
                        c = 0;
                        break;
                    }
                case LOWER:
                    if (i3 < 26) {
                        c = (char) (i3 + 97);
                        break;
                    } else {
                        if (i3 != 900) {
                            if (i3 != f24307k) {
                                switch (i3) {
                                    case 26:
                                        c = ' ';
                                        break;
                                    case 27:
                                        c = 0;
                                        aVar2 = aVar3;
                                        aVar3 = EnumC4289a.ALPHA_SHIFT;
                                        break;
                                    case 28:
                                        aVar3 = EnumC4289a.MIXED;
                                        c = 0;
                                        break;
                                    case 29:
                                        c = 0;
                                        aVar2 = aVar3;
                                        aVar3 = EnumC4289a.PUNCT_SHIFT;
                                        break;
                                }
                            } else {
                                sb.append((char) iArr2[i2]);
                                c = 0;
                                break;
                            }
                        } else {
                            aVar3 = EnumC4289a.ALPHA;
                        }
                        c = 0;
                        break;
                    }
                case MIXED:
                    if (i3 < 25) {
                        c = f24294B[i3];
                        break;
                    } else {
                        if (i3 != 900) {
                            if (i3 != f24307k) {
                                switch (i3) {
                                    case 25:
                                        aVar3 = EnumC4289a.PUNCT;
                                        c = 0;
                                        break;
                                    case 26:
                                        c = ' ';
                                        break;
                                    case 27:
                                        aVar3 = EnumC4289a.LOWER;
                                        c = 0;
                                        break;
                                    case 28:
                                        aVar3 = EnumC4289a.ALPHA;
                                        c = 0;
                                        break;
                                    case 29:
                                        c = 0;
                                        aVar2 = aVar3;
                                        aVar3 = EnumC4289a.PUNCT_SHIFT;
                                        break;
                                }
                            } else {
                                sb.append((char) iArr2[i2]);
                                c = 0;
                                break;
                            }
                        } else {
                            aVar3 = EnumC4289a.ALPHA;
                        }
                        c = 0;
                        break;
                    }
                case PUNCT:
                    if (i3 >= 29) {
                        if (i3 != 29) {
                            if (i3 != 900) {
                                if (i3 == f24307k) {
                                    sb.append((char) iArr2[i2]);
                                    c = 0;
                                    break;
                                }
                            } else {
                                aVar3 = EnumC4289a.ALPHA;
                            }
                            c = 0;
                            break;
                        } else {
                            aVar3 = EnumC4289a.ALPHA;
                            c = 0;
                            break;
                        }
                    } else {
                        c = f24293A[i3];
                        break;
                    }
                case ALPHA_SHIFT:
                    if (i3 >= 26) {
                        if (i3 != 26) {
                            aVar3 = i3 != 900 ? aVar2 : EnumC4289a.ALPHA;
                            c = 0;
                            break;
                        } else {
                            aVar3 = aVar2;
                            c = ' ';
                            break;
                        }
                    } else {
                        c = (char) (i3 + 65);
                        aVar3 = aVar2;
                        break;
                    }
                case PUNCT_SHIFT:
                    if (i3 >= 29) {
                        if (i3 != 29) {
                            if (i3 != 900) {
                                if (i3 == f24307k) {
                                    sb.append((char) iArr2[i2]);
                                }
                                aVar3 = aVar2;
                                c = 0;
                                break;
                            } else {
                                aVar3 = EnumC4289a.ALPHA;
                                c = 0;
                                break;
                            }
                        } else {
                            aVar3 = EnumC4289a.ALPHA;
                            c = 0;
                            break;
                        }
                    } else {
                        c = f24293A[i3];
                        aVar3 = aVar2;
                        break;
                    }
                default:
                    c = 0;
                    break;
            }
            if (c != 0) {
                sb.append(c);
            }
        }
    }

    /* renamed from: a */
    private static int m12606a(int i, int[] iArr, Charset charset, int i2, StringBuilder sb) {
        int i3;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        long j = 900;
        int i4 = 6;
        if (i == 901) {
            int[] iArr2 = new int[6];
            int i5 = i2 + 1;
            int i6 = iArr[i2];
            boolean z = false;
            int i7 = 0;
            long j2 = 0;
            while (i5 < iArr[0] && !z) {
                int i8 = i7 + 1;
                iArr2[i7] = i6;
                j2 = (j2 * j) + i6;
                int i9 = i5 + 1;
                i6 = iArr[i5];
                if (i6 != 928) {
                    switch (i6) {
                        case 900:
                        case 901:
                        case 902:
                            break;
                        default:
                            switch (i6) {
                                case f24306j /* 922 */:
                                case f24305i /* 923 */:
                                case f24300d /* 924 */:
                                    break;
                                default:
                                    if (i8 % 5 != 0 || i8 <= 0) {
                                        z = z;
                                        i5 = i9;
                                        i7 = i8;
                                        j = 900;
                                        i4 = 6;
                                    } else {
                                        int i10 = 0;
                                        while (i10 < i4) {
                                            byteArrayOutputStream.write((byte) (j2 >> ((5 - i10) * 8)));
                                            i10++;
                                            i4 = 6;
                                            z = z;
                                        }
                                        i5 = i9;
                                        j = 900;
                                        i7 = 0;
                                        j2 = 0;
                                        continue;
                                        continue;
                                    }
                                    break;
                            }
                    }
                }
                i5 = i9 - 1;
                i7 = i8;
                j = 900;
                i4 = 6;
                z = true;
            }
            if (i5 == iArr[0] && i6 < 900) {
                i7++;
                iArr2[i7] = i6;
            }
            for (int i11 = 0; i11 < i7; i11++) {
                byteArrayOutputStream.write((byte) iArr2[i11]);
            }
            i3 = i5;
        } else if (i != f24300d) {
            i3 = i2;
        } else {
            i3 = i2;
            boolean z2 = false;
            int i12 = 0;
            long j3 = 0;
            while (i3 < iArr[0] && !z2) {
                int i13 = i3 + 1;
                int i14 = iArr[i3];
                if (i14 < 900) {
                    i12++;
                    j3 = (j3 * 900) + i14;
                    i3 = i13;
                } else {
                    if (i14 != 928) {
                        switch (i14) {
                            default:
                                switch (i14) {
                                    case f24306j /* 922 */:
                                    case f24305i /* 923 */:
                                    case f24300d /* 924 */:
                                        break;
                                    default:
                                        i3 = i13;
                                        break;
                                }
                            case 900:
                            case 901:
                            case 902:
                                i3 = i13 - 1;
                                z2 = true;
                                break;
                        }
                    }
                    i3 = i13 - 1;
                    z2 = true;
                }
                if (i12 % 5 == 0 && i12 > 0) {
                    for (int i15 = 0; i15 < 6; i15++) {
                        byteArrayOutputStream.write((byte) (j3 >> ((5 - i15) * 8)));
                    }
                    i12 = 0;
                    j3 = 0;
                }
            }
        }
        sb.append(new String(byteArrayOutputStream.toByteArray(), charset));
        return i3;
    }

    /* renamed from: b */
    private static int m12600b(int[] iArr, int i, StringBuilder sb) throws FormatException {
        int[] iArr2 = new int[15];
        boolean z = false;
        int i2 = 0;
        while (i < iArr[0] && !z) {
            i++;
            int i3 = iArr[i];
            if (i == iArr[0]) {
                z = true;
            }
            if (i3 < 900) {
                iArr2[i2] = i3;
                i2++;
            } else {
                if (i3 != 928) {
                    switch (i3) {
                        default:
                            switch (i3) {
                            }
                        case 900:
                        case 901:
                            i--;
                            z = true;
                            break;
                    }
                }
                i--;
                z = true;
            }
            if ((i2 % 15 == 0 || i3 == 902 || z) && i2 > 0) {
                sb.append(m12605a(iArr2, i2));
                i2 = 0;
            }
        }
        return i;
    }

    /* renamed from: a */
    private static String m12605a(int[] iArr, int i) throws FormatException {
        BigInteger bigInteger = BigInteger.ZERO;
        for (int i2 = 0; i2 < i; i2++) {
            bigInteger = bigInteger.add(f24295C[(i - i2) - 1].multiply(BigInteger.valueOf(iArr[i2])));
        }
        String bigInteger2 = bigInteger.toString();
        if (bigInteger2.charAt(0) == '1') {
            return bigInteger2.substring(1);
        }
        throw FormatException.getFormatInstance();
    }
}
