package com.google.zxing.pdf417.decoder;

import com.google.zxing.FormatException;
import com.google.zxing.pdf417.C7176c;
import java.math.BigInteger;
import java.util.Arrays;

/* loaded from: classes4.dex */
final class DecodedBitStreamParser {

    /* renamed from: A */
    private static final char[] f23645A = ";<>@[\\]_`~!\r\t,:\n-.$/\"|*()?{}'".toCharArray();

    /* renamed from: B */
    private static final char[] f23646B = "0123456789&\r\t,:#-.$/+%*=^".toCharArray();

    /* renamed from: C */
    private static final BigInteger[] f23647C;

    /* renamed from: D */
    private static final int f23648D = 2;

    /* renamed from: a */
    private static final int f23649a = 900;

    /* renamed from: b */
    private static final int f23650b = 901;

    /* renamed from: c */
    private static final int f23651c = 902;

    /* renamed from: d */
    private static final int f23652d = 924;

    /* renamed from: e */
    private static final int f23653e = 925;

    /* renamed from: f */
    private static final int f23654f = 926;

    /* renamed from: g */
    private static final int f23655g = 927;

    /* renamed from: h */
    private static final int f23656h = 928;

    /* renamed from: i */
    private static final int f23657i = 923;

    /* renamed from: j */
    private static final int f23658j = 922;

    /* renamed from: k */
    private static final int f23659k = 913;

    /* renamed from: l */
    private static final int f23660l = 15;

    /* renamed from: m */
    private static final int f23661m = 0;

    /* renamed from: n */
    private static final int f23662n = 1;

    /* renamed from: o */
    private static final int f23663o = 2;

    /* renamed from: p */
    private static final int f23664p = 3;

    /* renamed from: q */
    private static final int f23665q = 4;

    /* renamed from: r */
    private static final int f23666r = 5;

    /* renamed from: s */
    private static final int f23667s = 6;

    /* renamed from: t */
    private static final int f23668t = 25;

    /* renamed from: u */
    private static final int f23669u = 27;

    /* renamed from: v */
    private static final int f23670v = 27;

    /* renamed from: w */
    private static final int f23671w = 28;

    /* renamed from: x */
    private static final int f23672x = 28;

    /* renamed from: y */
    private static final int f23673y = 29;

    /* renamed from: z */
    private static final int f23674z = 29;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes4.dex */
    public enum Mode {
        ALPHA,
        LOWER,
        MIXED,
        PUNCT,
        ALPHA_SHIFT,
        PUNCT_SHIFT
    }

    static {
        BigInteger[] bigIntegerArr = new BigInteger[16];
        f23647C = bigIntegerArr;
        bigIntegerArr[0] = BigInteger.ONE;
        BigInteger valueOf = BigInteger.valueOf(900L);
        f23647C[1] = valueOf;
        int i = 2;
        while (true) {
            BigInteger[] bigIntegerArr2 = f23647C;
            if (i < bigIntegerArr2.length) {
                bigIntegerArr2[i] = bigIntegerArr2[i - 1].multiply(valueOf);
                i++;
            } else {
                return;
            }
        }
    }

    private DecodedBitStreamParser() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:17:0x004e  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.google.zxing.common.C7063d m46306a(int[] r6, java.lang.String r7) throws com.google.zxing.FormatException {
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
        L12:
            r5 = 0
            r5 = r6[r5]
            if (r4 >= r5) goto L6d
            r5 = 913(0x391, float:1.28E-42)
            if (r2 == r5) goto L58
            switch(r2) {
                case 900: goto L53;
                case 901: goto L4e;
                case 902: goto L49;
                default: goto L1e;
            }
        L1e:
            switch(r2) {
                case 922: goto L44;
                case 923: goto L44;
                case 924: goto L4e;
                case 925: goto L41;
                case 926: goto L3e;
                case 927: goto L2d;
                case 928: goto L28;
                default: goto L21;
            }
        L21:
            int r4 = r4 + (-1)
            int r2 = m46307a(r6, r4, r0)
            goto L60
        L28:
            int r2 = m46308a(r6, r4, r3)
            goto L60
        L2d:
            int r2 = r4 + 1
            r1 = r6[r4]
            com.google.zxing.common.CharacterSetECI r1 = com.google.zxing.common.CharacterSetECI.getCharacterSetECIByValue(r1)
            java.lang.String r1 = r1.name()
            java.nio.charset.Charset r1 = java.nio.charset.Charset.forName(r1)
            goto L60
        L3e:
            int r2 = r4 + 2
            goto L60
        L41:
            int r2 = r4 + 1
            goto L60
        L44:
            com.google.zxing.FormatException r6 = com.google.zxing.FormatException.getFormatInstance()
            throw r6
        L49:
            int r2 = m46304b(r6, r4, r0)
            goto L60
        L4e:
            int r2 = m46310a(r2, r6, r1, r4, r0)
            goto L60
        L53:
            int r2 = m46307a(r6, r4, r0)
            goto L60
        L58:
            int r2 = r4 + 1
            r4 = r6[r4]
            char r4 = (char) r4
            r0.append(r4)
        L60:
            int r4 = r6.length
            if (r2 >= r4) goto L68
            int r4 = r2 + 1
            r2 = r6[r2]
            goto L12
        L68:
            com.google.zxing.FormatException r6 = com.google.zxing.FormatException.getFormatInstance()
            throw r6
        L6d:
            int r6 = r0.length()
            if (r6 == 0) goto L81
            com.google.zxing.common.d r6 = new com.google.zxing.common.d
            java.lang.String r0 = r0.toString()
            r1 = 0
            r6.<init>(r1, r0, r1, r7)
            r6.m46765a(r3)
            return r6
        L81:
            com.google.zxing.FormatException r6 = com.google.zxing.FormatException.getFormatInstance()
            goto L87
        L86:
            throw r6
        L87:
            goto L86
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.DecodedBitStreamParser.m46306a(int[], java.lang.String):com.google.zxing.common.d");
    }

    /* renamed from: a */
    static int m46308a(int[] iArr, int i, C7176c cVar) throws FormatException {
        if (i + 2 <= iArr[0]) {
            int[] iArr2 = new int[2];
            int i2 = i;
            int i3 = 0;
            while (i3 < 2) {
                iArr2[i3] = iArr[i2];
                i3++;
                i2++;
            }
            cVar.m46334a(Integer.parseInt(m46309a(iArr2, 2)));
            StringBuilder sb = new StringBuilder();
            int a = m46307a(iArr, i2, sb);
            cVar.m46332a(sb.toString());
            int i4 = iArr[a] == f23657i ? a + 1 : -1;
            while (a < iArr[0]) {
                int i5 = iArr[a];
                if (i5 == f23658j) {
                    a++;
                    cVar.m46331a(true);
                } else if (i5 == f23657i) {
                    int i6 = a + 1;
                    switch (iArr[i6]) {
                        case 0:
                            StringBuilder sb2 = new StringBuilder();
                            a = m46307a(iArr, i6 + 1, sb2);
                            cVar.m46321d(sb2.toString());
                            continue;
                        case 1:
                            StringBuilder sb3 = new StringBuilder();
                            a = m46304b(iArr, i6 + 1, sb3);
                            cVar.m46328b(Integer.parseInt(sb3.toString()));
                            continue;
                        case 2:
                            StringBuilder sb4 = new StringBuilder();
                            a = m46304b(iArr, i6 + 1, sb4);
                            cVar.m46327b(Long.parseLong(sb4.toString()));
                            continue;
                        case 3:
                            StringBuilder sb5 = new StringBuilder();
                            a = m46307a(iArr, i6 + 1, sb5);
                            cVar.m46326b(sb5.toString());
                            continue;
                        case 4:
                            StringBuilder sb6 = new StringBuilder();
                            a = m46307a(iArr, i6 + 1, sb6);
                            cVar.m46323c(sb6.toString());
                            continue;
                        case 5:
                            StringBuilder sb7 = new StringBuilder();
                            a = m46304b(iArr, i6 + 1, sb7);
                            cVar.m46333a(Long.parseLong(sb7.toString()));
                            continue;
                        case 6:
                            StringBuilder sb8 = new StringBuilder();
                            a = m46304b(iArr, i6 + 1, sb8);
                            cVar.m46324c(Integer.parseInt(sb8.toString()));
                            continue;
                        default:
                            throw FormatException.getFormatInstance();
                    }
                } else {
                    throw FormatException.getFormatInstance();
                }
            }
            if (i4 != -1) {
                int i7 = a - i4;
                if (cVar.m46322d()) {
                    i7--;
                }
                cVar.m46330a(Arrays.copyOfRange(iArr, i4, i7 + i4));
            }
            return a;
        }
        throw FormatException.getFormatInstance();
    }

    /* renamed from: a */
    private static int m46307a(int[] iArr, int i, StringBuilder sb) {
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
            } else if (i4 != f23659k) {
                if (i4 != 928) {
                    switch (i4) {
                        case 900:
                            i2++;
                            iArr2[i2] = 900;
                            break;
                        case 901:
                        case 902:
                            break;
                        default:
                            switch (i4) {
                            }
                    }
                }
                i = i3 - 1;
                z = true;
            } else {
                iArr2[i2] = f23659k;
                i = i3 + 1;
                iArr3[i2] = iArr[i3];
                i2++;
            }
            i = i3;
        }
        m46305a(iArr2, iArr3, i2, sb);
        return i;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00d2 A[PHI: r1 
      PHI: (r1v5 com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode) = (r1v2 com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode), (r1v2 com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode), (r1v2 com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode), (r1v18 com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode) binds: [B:54:0x00c1, B:43:0x00a0, B:33:0x007d, B:20:0x0050] A[DONT_GENERATE, DONT_INLINE]] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void m46305a(int[] r12, int[] r13, int r14, java.lang.StringBuilder r15) {
        /*
            Method dump skipped, instructions count: 288
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.DecodedBitStreamParser.m46305a(int[], int[], int, java.lang.StringBuilder):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0046 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0021 A[ADDED_TO_REGION, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static int m46310a(int r16, int[] r17, java.nio.charset.Charset r18, int r19, java.lang.StringBuilder r20) {
        /*
            Method dump skipped, instructions count: 258
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.DecodedBitStreamParser.m46310a(int, int[], java.nio.charset.Charset, int, java.lang.StringBuilder):int");
    }

    /* renamed from: b */
    private static int m46304b(int[] iArr, int i, StringBuilder sb) throws FormatException {
        int[] iArr2 = new int[15];
        boolean z = false;
        int i2 = 0;
        while (i < iArr[0] && !z) {
            int i3 = i + 1;
            int i4 = iArr[i];
            if (i3 == iArr[0]) {
                z = true;
            }
            if (i4 < 900) {
                iArr2[i2] = i4;
                i2++;
            } else {
                if (!(i4 == 900 || i4 == 901 || i4 == 928)) {
                    switch (i4) {
                    }
                }
                i3--;
                z = true;
            }
            if ((i2 % 15 == 0 || i4 == 902 || z) && i2 > 0) {
                sb.append(m46309a(iArr2, i2));
                i2 = 0;
            }
            i = i3;
        }
        return i;
    }

    /* renamed from: a */
    private static String m46309a(int[] iArr, int i) throws FormatException {
        BigInteger bigInteger = BigInteger.ZERO;
        for (int i2 = 0; i2 < i; i2++) {
            bigInteger = bigInteger.add(f23647C[(i - i2) - 1].multiply(BigInteger.valueOf(iArr[i2])));
        }
        String bigInteger2 = bigInteger.toString();
        if (bigInteger2.charAt(0) == '1') {
            return bigInteger2.substring(1);
        }
        throw FormatException.getFormatInstance();
    }
}
