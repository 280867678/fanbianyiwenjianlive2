package com.nimbusds.jose.util;

import java.util.Arrays;
import kotlin.UByte;
import org.objectweb.asm.signature.SignatureVisitor;

/* access modifiers changed from: package-private */
public final class Base64Codec {
    private static final char[] CA = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/".toCharArray();
    private static final char[] CA_URL_SAFE = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_".toCharArray();
    private static final int[] IA = new int[256];
    private static final int[] IA_URL_SAFE = new int[256];

    Base64Codec() {
    }

    static {
        Arrays.fill(IA, -1);
        int length = CA.length;
        for (int i = 0; i < length; i++) {
            IA[CA[i]] = i;
        }
        IA[61] = 0;
        Arrays.fill(IA_URL_SAFE, -1);
        int length2 = CA_URL_SAFE.length;
        for (int i2 = 0; i2 < length2; i2++) {
            IA_URL_SAFE[CA_URL_SAFE[i2]] = i2;
        }
        IA_URL_SAFE[61] = 0;
    }

    public static int computeEncodedLength(int i, boolean z) {
        if (i == 0) {
            return 0;
        }
        if (!z) {
            return (((i - 1) / 3) + 1) << 2;
        }
        int i2 = (i / 3) << 2;
        int i3 = i % 3;
        return i3 == 0 ? i2 : i2 + i3 + 1;
    }

    public static String normalizeEncodedString(String str) {
        int length = str.length();
        int countIllegalChars = (length - countIllegalChars(str)) % 4;
        int i = countIllegalChars == 0 ? 0 : 4 - countIllegalChars;
        char[] cArr = new char[(length + i)];
        str.getChars(0, length, cArr, 0);
        for (int i2 = 0; i2 < i; i2++) {
            cArr[length + i2] = SignatureVisitor.INSTANCEOF;
        }
        for (int i3 = 0; i3 < length; i3++) {
            if (cArr[i3] == '_') {
                cArr[i3] = '/';
            } else if (cArr[i3] == '-') {
                cArr[i3] = SignatureVisitor.EXTENDS;
            }
        }
        return new String(cArr);
    }

    public static int countIllegalChars(String str) {
        int i = 0;
        for (int i2 = 0; i2 < str.length(); i2++) {
            char charAt = str.charAt(i2);
            if (IA[charAt] == -1 && IA_URL_SAFE[charAt] == -1) {
                i++;
            }
        }
        return i;
    }

    public static char[] encodeToChar(byte[] bArr, boolean z) {
        int i = 0;
        int length = bArr != null ? bArr.length : 0;
        if (length == 0) {
            return new char[0];
        }
        int i2 = (length / 3) * 3;
        int computeEncodedLength = computeEncodedLength(length, z);
        char[] cArr = new char[computeEncodedLength];
        int i3 = 0;
        int i4 = 0;
        while (i3 < i2) {
            int i5 = i3 + 1;
            int i6 = i5 + 1;
            int i7 = ((bArr[i3] & UByte.MAX_VALUE) << 16) | ((bArr[i5] & UByte.MAX_VALUE) << 8);
            int i8 = i6 + 1;
            int i9 = i7 | (bArr[i6] & UByte.MAX_VALUE);
            if (z) {
                int i10 = i4 + 1;
                char[] cArr2 = CA_URL_SAFE;
                cArr[i4] = cArr2[(i9 >>> 18) & 63];
                int i11 = i10 + 1;
                cArr[i10] = cArr2[(i9 >>> 12) & 63];
                int i12 = i11 + 1;
                cArr[i11] = cArr2[(i9 >>> 6) & 63];
                i4 = i12 + 1;
                cArr[i12] = cArr2[i9 & 63];
            } else {
                int i13 = i4 + 1;
                char[] cArr3 = CA;
                cArr[i4] = cArr3[(i9 >>> 18) & 63];
                int i14 = i13 + 1;
                cArr[i13] = cArr3[(i9 >>> 12) & 63];
                int i15 = i14 + 1;
                cArr[i14] = cArr3[(i9 >>> 6) & 63];
                i4 = i15 + 1;
                cArr[i15] = cArr3[i9 & 63];
            }
            i3 = i8;
        }
        int i16 = length - i2;
        if (i16 > 0) {
            int i17 = (bArr[i2] & UByte.MAX_VALUE) << 10;
            if (i16 == 2) {
                i = (bArr[length - 1] & UByte.MAX_VALUE) << 2;
            }
            int i18 = i17 | i;
            if (!z) {
                char[] cArr4 = CA;
                cArr[computeEncodedLength - 4] = cArr4[i18 >> 12];
                cArr[computeEncodedLength - 3] = cArr4[(i18 >>> 6) & 63];
                cArr[computeEncodedLength - 2] = i16 == 2 ? cArr4[i18 & 63] : SignatureVisitor.INSTANCEOF;
                cArr[computeEncodedLength - 1] = SignatureVisitor.INSTANCEOF;
            } else if (i16 == 2) {
                char[] cArr5 = CA_URL_SAFE;
                cArr[computeEncodedLength - 3] = cArr5[i18 >> 12];
                cArr[computeEncodedLength - 2] = cArr5[(i18 >>> 6) & 63];
                cArr[computeEncodedLength - 1] = cArr5[i18 & 63];
            } else {
                char[] cArr6 = CA_URL_SAFE;
                cArr[computeEncodedLength - 2] = cArr6[i18 >> 12];
                cArr[computeEncodedLength - 1] = cArr6[(i18 >>> 6) & 63];
            }
        }
        return cArr;
    }

    public static String encodeToString(byte[] bArr, boolean z) {
        return new String(encodeToChar(bArr, z));
    }

    public static byte[] decode(String str) {
        if (str == null || str.isEmpty()) {
            return new byte[0];
        }
        String normalizeEncodedString = normalizeEncodedString(str);
        int length = normalizeEncodedString.length();
        int countIllegalChars = length - countIllegalChars(normalizeEncodedString);
        if (countIllegalChars % 4 != 0) {
            return new byte[0];
        }
        int i = 0;
        while (length > 1) {
            length--;
            if (IA[normalizeEncodedString.charAt(length)] > 0) {
                break;
            } else if (normalizeEncodedString.charAt(length) == '=') {
                i++;
            }
        }
        int i2 = ((countIllegalChars * 6) >> 3) - i;
        byte[] bArr = new byte[i2];
        int i3 = 0;
        int i4 = 0;
        while (i3 < i2) {
            int i5 = i4;
            int i6 = 0;
            int i7 = 0;
            while (i6 < 4) {
                int i8 = i5 + 1;
                int i9 = IA[normalizeEncodedString.charAt(i5)];
                if (i9 >= 0) {
                    i7 = (i9 << (18 - (i6 * 6))) | i7;
                } else {
                    i6--;
                }
                i6++;
                i5 = i8;
            }
            int i10 = i3 + 1;
            bArr[i3] = (byte) (i7 >> 16);
            if (i10 < i2) {
                i3 = i10 + 1;
                bArr[i10] = (byte) (i7 >> 8);
                if (i3 < i2) {
                    i10 = i3 + 1;
                    bArr[i3] = (byte) i7;
                } else {
                    i4 = i5;
                }
            }
            i3 = i10;
            i4 = i5;
        }
        return bArr;
    }
}
