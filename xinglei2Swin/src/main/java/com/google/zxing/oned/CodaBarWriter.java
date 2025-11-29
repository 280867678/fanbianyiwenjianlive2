package com.google.zxing.oned;

import com.seven.movie.common.utils.IOUtils;

public final class CodaBarWriter extends OneDimensionalCodeWriter {
    private static final char[] ALT_START_END_CHARS = new char[]{'T', 'N', '*', 'E'};
    private static final char[] CHARS_WHICH_ARE_TEN_LENGTH_EACH_AFTER_DECODED = new char[]{IOUtils.DIR_SEPARATOR_UNIX, ':', '+', '.'};
    private static final char DEFAULT_GUARD = START_END_CHARS[0];
    private static final char[] START_END_CHARS = new char[]{'A', 'B', 'C', 'D'};

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean[] encode(java.lang.String r11) {
        /*
        r10 = this;
        r0 = r11.length();
        r1 = 0;
        r2 = 1;
        r3 = 2;
        if (r0 >= r3) goto L_0x0021;
    L_0x0009:
        r0 = new java.lang.StringBuilder;
        r0.<init>();
        r3 = DEFAULT_GUARD;
        r0.append(r3);
        r0.append(r11);
        r11 = DEFAULT_GUARD;
        r0.append(r11);
        r11 = r0.toString();
        goto L_0x0098;
    L_0x0021:
        r0 = r11.charAt(r1);
        r0 = java.lang.Character.toUpperCase(r0);
        r3 = r11.length();
        r3 = r3 - r2;
        r3 = r11.charAt(r3);
        r3 = java.lang.Character.toUpperCase(r3);
        r4 = START_END_CHARS;
        r4 = com.google.zxing.oned.CodaBarReader.arrayContains(r4, r0);
        r5 = START_END_CHARS;
        r5 = com.google.zxing.oned.CodaBarReader.arrayContains(r5, r3);
        r6 = ALT_START_END_CHARS;
        r0 = com.google.zxing.oned.CodaBarReader.arrayContains(r6, r0);
        r6 = ALT_START_END_CHARS;
        r3 = com.google.zxing.oned.CodaBarReader.arrayContains(r6, r3);
        r6 = "Invalid start/end guards: ";
        if (r4 == 0) goto L_0x0067;
    L_0x0052:
        if (r5 == 0) goto L_0x0055;
    L_0x0054:
        goto L_0x0098;
    L_0x0055:
        r0 = new java.lang.IllegalArgumentException;
        r1 = new java.lang.StringBuilder;
        r1.<init>(r6);
        r1.append(r11);
        r11 = r1.toString();
        r0.<init>(r11);
        throw r0;
    L_0x0067:
        if (r0 == 0) goto L_0x007e;
    L_0x0069:
        if (r3 == 0) goto L_0x006c;
    L_0x006b:
        goto L_0x0098;
    L_0x006c:
        r0 = new java.lang.IllegalArgumentException;
        r1 = new java.lang.StringBuilder;
        r1.<init>(r6);
        r1.append(r11);
        r11 = r1.toString();
        r0.<init>(r11);
        throw r0;
    L_0x007e:
        if (r5 != 0) goto L_0x016d;
    L_0x0080:
        if (r3 != 0) goto L_0x016d;
    L_0x0082:
        r0 = new java.lang.StringBuilder;
        r0.<init>();
        r3 = DEFAULT_GUARD;
        r0.append(r3);
        r0.append(r11);
        r11 = DEFAULT_GUARD;
        r0.append(r11);
        r11 = r0.toString();
    L_0x0098:
        r0 = 20;
        r0 = 1;
        r3 = 20;
    L_0x009d:
        r4 = r11.length();
        r4 = r4 - r2;
        if (r0 >= r4) goto L_0x00f0;
    L_0x00a4:
        r4 = r11.charAt(r0);
        r4 = java.lang.Character.isDigit(r4);
        if (r4 != 0) goto L_0x00eb;
    L_0x00ae:
        r4 = r11.charAt(r0);
        r5 = 45;
        if (r4 == r5) goto L_0x00eb;
    L_0x00b6:
        r4 = r11.charAt(r0);
        r5 = 36;
        if (r4 != r5) goto L_0x00bf;
    L_0x00be:
        goto L_0x00eb;
    L_0x00bf:
        r4 = CHARS_WHICH_ARE_TEN_LENGTH_EACH_AFTER_DECODED;
        r5 = r11.charAt(r0);
        r4 = com.google.zxing.oned.CodaBarReader.arrayContains(r4, r5);
        if (r4 == 0) goto L_0x00ce;
    L_0x00cb:
        r3 = r3 + 10;
        goto L_0x00ed;
    L_0x00ce:
        r1 = new java.lang.IllegalArgumentException;
        r2 = new java.lang.StringBuilder;
        r3 = "Cannot encode : '";
        r2.<init>(r3);
        r11 = r11.charAt(r0);
        r2.append(r11);
        r11 = 39;
        r2.append(r11);
        r11 = r2.toString();
        r1.<init>(r11);
        throw r1;
    L_0x00eb:
        r3 = r3 + 9;
    L_0x00ed:
        r0 = r0 + 1;
        goto L_0x009d;
    L_0x00f0:
        r0 = r11.length();
        r0 = r0 - r2;
        r3 = r3 + r0;
        r0 = new boolean[r3];
        r3 = 0;
        r4 = 0;
    L_0x00fa:
        r5 = r11.length();
        if (r3 >= r5) goto L_0x016c;
    L_0x0100:
        r5 = r11.charAt(r3);
        r5 = java.lang.Character.toUpperCase(r5);
        if (r3 == 0) goto L_0x0111;
    L_0x010a:
        r6 = r11.length();
        r6 = r6 - r2;
        if (r3 != r6) goto L_0x012d;
    L_0x0111:
        r6 = 42;
        if (r5 == r6) goto L_0x012b;
    L_0x0115:
        r6 = 69;
        if (r5 == r6) goto L_0x0128;
    L_0x0119:
        r6 = 78;
        if (r5 == r6) goto L_0x0125;
    L_0x011d:
        r6 = 84;
        if (r5 == r6) goto L_0x0122;
    L_0x0121:
        goto L_0x012d;
    L_0x0122:
        r5 = 65;
        goto L_0x012d;
    L_0x0125:
        r5 = 66;
        goto L_0x012d;
    L_0x0128:
        r5 = 68;
        goto L_0x012d;
    L_0x012b:
        r5 = 67;
    L_0x012d:
        r6 = 0;
    L_0x012e:
        r7 = com.google.zxing.oned.CodaBarReader.ALPHABET;
        r8 = r7.length;
        if (r6 >= r8) goto L_0x013f;
    L_0x0133:
        r7 = r7[r6];
        if (r5 != r7) goto L_0x013c;
    L_0x0137:
        r5 = com.google.zxing.oned.CodaBarReader.CHARACTER_ENCODINGS;
        r5 = r5[r6];
        goto L_0x0140;
    L_0x013c:
        r6 = r6 + 1;
        goto L_0x012e;
    L_0x013f:
        r5 = 0;
    L_0x0140:
        r6 = r4;
        r4 = 0;
        r7 = 1;
    L_0x0143:
        r8 = 0;
    L_0x0144:
        r9 = 7;
        if (r4 >= r9) goto L_0x015d;
    L_0x0147:
        r0[r6] = r7;
        r6 = r6 + 1;
        r9 = 6 - r4;
        r9 = r5 >> r9;
        r9 = r9 & r2;
        if (r9 == 0) goto L_0x0158;
    L_0x0152:
        if (r8 != r2) goto L_0x0155;
    L_0x0154:
        goto L_0x0158;
    L_0x0155:
        r8 = r8 + 1;
        goto L_0x0144;
    L_0x0158:
        r7 = r7 ^ 1;
        r4 = r4 + 1;
        goto L_0x0143;
    L_0x015d:
        r4 = r11.length();
        r4 = r4 - r2;
        if (r3 >= r4) goto L_0x0168;
    L_0x0164:
        r0[r6] = r1;
        r6 = r6 + 1;
    L_0x0168:
        r4 = r6;
        r3 = r3 + 1;
        goto L_0x00fa;
    L_0x016c:
        return r0;
    L_0x016d:
        r0 = new java.lang.IllegalArgumentException;
        r1 = new java.lang.StringBuilder;
        r1.<init>(r6);
        r1.append(r11);
        r11 = r1.toString();
        r0.<init>(r11);
        goto L_0x0180;
    L_0x017f:
        throw r0;
    L_0x0180:
        goto L_0x017f;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.CodaBarWriter.encode(java.lang.String):boolean[]");
    }
}
