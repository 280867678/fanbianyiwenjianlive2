package org.eclipse.jetty.util;

import com.seven.movie.common.utils.IOUtils;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import org.bouncycastle.pqc.math.linearalgebra.Matrix;

public class B64Code {
    static final char __pad = '=';
    static final char[] __rfc1421alphabet = new char[]{'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', Matrix.MATRIX_TYPE_RANDOM_LT, 'M', 'N', 'O', 'P', 'Q', Matrix.MATRIX_TYPE_RANDOM_REGULAR, 'S', 'T', Matrix.MATRIX_TYPE_RANDOM_UT, 'V', 'W', 'X', 'Y', Matrix.MATRIX_TYPE_ZERO, 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '+', IOUtils.DIR_SEPARATOR_UNIX};
    static final byte[] __rfc1421nibbles = new byte[256];

    static {
        for (int i = 0; i < 256; i++) {
            __rfc1421nibbles[i] = (byte) -1;
        }
        for (byte b = (byte) 0; b < (byte) 64; b = (byte) (b + 1)) {
            __rfc1421nibbles[(byte) __rfc1421alphabet[b]] = b;
        }
        __rfc1421nibbles[61] = (byte) 0;
    }

    public static String encode(String str) {
        try {
            return encode(str, null);
        } catch (String str2) {
            throw new IllegalArgumentException(str2.toString());
        }
    }

    public static String encode(String str, String str2) throws UnsupportedEncodingException {
        byte[] bytes;
        if (str2 == null) {
            bytes = str.getBytes("ISO-8859-1");
        } else {
            bytes = str.getBytes(str2);
        }
        return new String(encode(bytes));
    }

    public static char[] encode(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        int length = bArr.length;
        char[] cArr = new char[(((length + 2) / 3) * 4)];
        int i = (length / 3) * 3;
        int i2 = 0;
        int i3 = 0;
        while (i2 < i) {
            int i4 = i2 + 1;
            byte b = bArr[i2];
            int i5 = i4 + 1;
            byte b2 = bArr[i4];
            int i6 = i5 + 1;
            byte b3 = bArr[i5];
            int i7 = i3 + 1;
            char[] cArr2 = __rfc1421alphabet;
            cArr[i3] = cArr2[(b >>> 2) & 63];
            i3 = i7 + 1;
            cArr[i7] = cArr2[((b << 4) & 63) | ((b2 >>> 4) & 15)];
            i2 = i3 + 1;
            cArr[i3] = cArr2[((b2 << 2) & 63) | ((b3 >>> 6) & 3)];
            i3 = i2 + 1;
            cArr[i2] = cArr2[b3 & 63];
            i2 = i6;
        }
        if (length != i2) {
            length %= 3;
            if (length == 1) {
                bArr = bArr[i2];
                length = i3 + 1;
                char[] cArr3 = __rfc1421alphabet;
                cArr[i3] = cArr3[(bArr >>> 2) & 63];
                i3 = length + 1;
                cArr[length] = cArr3[(bArr << 4) & 63];
                bArr = i3 + 1;
                cArr[i3] = __pad;
                cArr[bArr] = __pad;
            } else if (length == 2) {
                length = i2 + 1;
                b = bArr[i2];
                bArr = bArr[length];
                length = i3 + 1;
                char[] cArr4 = __rfc1421alphabet;
                cArr[i3] = cArr4[(b >>> 2) & 63];
                i3 = length + 1;
                cArr[length] = cArr4[((b << 4) & 63) | ((bArr >>> 4) & 15)];
                length = i3 + 1;
                cArr[i3] = cArr4[(bArr << 2) & 63];
                cArr[length] = __pad;
            }
        }
        return cArr;
    }

    public static char[] encode(byte[] bArr, boolean z) {
        if (bArr == null) {
            return null;
        }
        if (!z) {
            return encode(bArr);
        }
        z = bArr.length;
        int i = ((z + 2) / 3) * 4;
        char[] cArr = new char[(i + (((i / 76) * 2) + 2))];
        boolean z2 = (z / 3) * 3;
        boolean z3 = false;
        int i2 = 0;
        int i3 = 0;
        while (z3 < z2) {
            int i4 = z3 + 1;
            byte b = bArr[z3];
            int i5 = i4 + 1;
            byte b2 = bArr[i4];
            boolean z4 = i5 + 1;
            byte b3 = bArr[i5];
            int i6 = i2 + 1;
            char[] cArr2 = __rfc1421alphabet;
            cArr[i2] = cArr2[(b >>> 2) & 63];
            i2 = i6 + 1;
            cArr[i6] = cArr2[((b << 4) & 63) | ((b2 >>> 4) & 15)];
            int i7 = i2 + 1;
            cArr[i2] = cArr2[((b2 << 2) & 63) | ((b3 >>> 6) & 3)];
            i2 = i7 + 1;
            cArr[i7] = cArr2[b3 & 63];
            i3 += 4;
            if (i3 % 76 == 0) {
                i7 = i2 + 1;
                cArr[i2] = '\r';
                i2 = i7 + 1;
                cArr[i7] = '\n';
            }
            z3 = z4;
        }
        if (z != z3) {
            z %= 3;
            if (z) {
                bArr = bArr[z3];
                z = i2 + 1;
                char[] cArr3 = __rfc1421alphabet;
                cArr[i2] = cArr3[(bArr >>> 2) & 63];
                i7 = z + 1;
                cArr[z] = cArr3[(bArr << 4) & 63];
                bArr = i7 + 1;
                cArr[i7] = __pad;
                i2 = bArr + 1;
                cArr[bArr] = __pad;
            } else if (z) {
                z = z3 + 1;
                b = bArr[z3];
                bArr = bArr[z];
                z = i2 + 1;
                char[] cArr4 = __rfc1421alphabet;
                cArr[i2] = cArr4[(b >>> 2) & 63];
                i2 = z + 1;
                cArr[z] = cArr4[((b << 4) & 63) | ((bArr >>> 4) & 15)];
                z = i2 + 1;
                cArr[i2] = cArr4[(bArr << 2) & 63];
                i2 = z + 1;
                cArr[z] = __pad;
            }
        }
        bArr = i2 + 1;
        cArr[i2] = '\r';
        cArr[bArr] = '\n';
        return cArr;
    }

    public static String decode(String str, String str2) throws UnsupportedEncodingException {
        str = decode(str);
        if (str2 == null) {
            return new String(str);
        }
        return new String(str, str2);
    }

    public static byte[] decode(char[] r12) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        if (r12 != 0) goto L_0x0004;
    L_0x0002:
        r12 = 0;
        return r12;
    L_0x0004:
        r0 = r12.length;
        r1 = r0 % 4;
        if (r1 != 0) goto L_0x0106;
    L_0x0009:
        r1 = 1;
        r0 = r0 - r1;
    L_0x000b:
        if (r0 < 0) goto L_0x0016;
    L_0x000d:
        r2 = r12[r0];
        r3 = 61;
        if (r2 != r3) goto L_0x0016;
    L_0x0013:
        r0 = r0 + -1;
        goto L_0x000b;
    L_0x0016:
        r2 = 0;
        if (r0 >= 0) goto L_0x001c;
    L_0x0019:
        r12 = new byte[r2];
        return r12;
    L_0x001c:
        r0 = r0 + r1;
        r0 = r0 * 3;
        r0 = r0 / 4;
        r3 = new byte[r0];
        r4 = r0 / 3;
        r4 = r4 * 3;
        r5 = 0;
    L_0x0028:
        r6 = "Not B64 encoded";
        if (r2 >= r4) goto L_0x0084;
    L_0x002c:
        r7 = __rfc1421nibbles;	 Catch:{ IndexOutOfBoundsException -> 0x0082 }
        r8 = r5 + 1;
        r5 = r12[r5];	 Catch:{ IndexOutOfBoundsException -> 0x00e9 }
        r5 = r7[r5];	 Catch:{ IndexOutOfBoundsException -> 0x00e9 }
        r7 = __rfc1421nibbles;	 Catch:{ IndexOutOfBoundsException -> 0x00e9 }
        r9 = r8 + 1;
        r8 = r12[r8];	 Catch:{ IndexOutOfBoundsException -> 0x007f }
        r7 = r7[r8];	 Catch:{ IndexOutOfBoundsException -> 0x007f }
        r8 = __rfc1421nibbles;	 Catch:{ IndexOutOfBoundsException -> 0x007f }
        r10 = r9 + 1;
        r9 = r12[r9];	 Catch:{ IndexOutOfBoundsException -> 0x007c }
        r8 = r8[r9];	 Catch:{ IndexOutOfBoundsException -> 0x007c }
        r9 = __rfc1421nibbles;	 Catch:{ IndexOutOfBoundsException -> 0x007c }
        r11 = r10 + 1;
        r10 = r12[r10];	 Catch:{ IndexOutOfBoundsException -> 0x0079 }
        r9 = r9[r10];	 Catch:{ IndexOutOfBoundsException -> 0x0079 }
        if (r5 < 0) goto L_0x0073;	 Catch:{ IndexOutOfBoundsException -> 0x0079 }
    L_0x004e:
        if (r7 < 0) goto L_0x0073;	 Catch:{ IndexOutOfBoundsException -> 0x0079 }
    L_0x0050:
        if (r8 < 0) goto L_0x0073;	 Catch:{ IndexOutOfBoundsException -> 0x0079 }
    L_0x0052:
        if (r9 < 0) goto L_0x0073;	 Catch:{ IndexOutOfBoundsException -> 0x0079 }
    L_0x0054:
        r6 = r2 + 1;	 Catch:{ IndexOutOfBoundsException -> 0x0079 }
        r5 = r5 << 2;	 Catch:{ IndexOutOfBoundsException -> 0x0079 }
        r10 = r7 >>> 4;	 Catch:{ IndexOutOfBoundsException -> 0x0079 }
        r5 = r5 | r10;	 Catch:{ IndexOutOfBoundsException -> 0x0079 }
        r5 = (byte) r5;	 Catch:{ IndexOutOfBoundsException -> 0x0079 }
        r3[r2] = r5;	 Catch:{ IndexOutOfBoundsException -> 0x0079 }
        r2 = r6 + 1;	 Catch:{ IndexOutOfBoundsException -> 0x0079 }
        r5 = r7 << 4;	 Catch:{ IndexOutOfBoundsException -> 0x0079 }
        r7 = r8 >>> 2;	 Catch:{ IndexOutOfBoundsException -> 0x0079 }
        r5 = r5 | r7;	 Catch:{ IndexOutOfBoundsException -> 0x0079 }
        r5 = (byte) r5;	 Catch:{ IndexOutOfBoundsException -> 0x0079 }
        r3[r6] = r5;	 Catch:{ IndexOutOfBoundsException -> 0x0079 }
        r5 = r2 + 1;	 Catch:{ IndexOutOfBoundsException -> 0x0079 }
        r6 = r8 << 6;	 Catch:{ IndexOutOfBoundsException -> 0x0079 }
        r6 = r6 | r9;	 Catch:{ IndexOutOfBoundsException -> 0x0079 }
        r6 = (byte) r6;	 Catch:{ IndexOutOfBoundsException -> 0x0079 }
        r3[r2] = r6;	 Catch:{ IndexOutOfBoundsException -> 0x0079 }
        r2 = r5;	 Catch:{ IndexOutOfBoundsException -> 0x0079 }
        r5 = r11;	 Catch:{ IndexOutOfBoundsException -> 0x0079 }
        goto L_0x0028;	 Catch:{ IndexOutOfBoundsException -> 0x0079 }
    L_0x0073:
        r12 = new java.lang.IllegalArgumentException;	 Catch:{ IndexOutOfBoundsException -> 0x0079 }
        r12.<init>(r6);	 Catch:{ IndexOutOfBoundsException -> 0x0079 }
        throw r12;	 Catch:{ IndexOutOfBoundsException -> 0x0079 }
    L_0x0079:
        r8 = r11;
        goto L_0x00e9;
    L_0x007c:
        r8 = r10;
        goto L_0x00e9;
    L_0x007f:
        r8 = r9;
        goto L_0x00e9;
    L_0x0082:
        r8 = r5;
        goto L_0x00e9;
    L_0x0084:
        if (r0 == r2) goto L_0x0105;
    L_0x0086:
        r0 = r0 % 3;	 Catch:{ IndexOutOfBoundsException -> 0x0082 }
        r4 = 2;	 Catch:{ IndexOutOfBoundsException -> 0x0082 }
        if (r0 == r1) goto L_0x00c4;	 Catch:{ IndexOutOfBoundsException -> 0x0082 }
    L_0x008b:
        if (r0 == r4) goto L_0x008f;	 Catch:{ IndexOutOfBoundsException -> 0x0082 }
    L_0x008d:
        goto L_0x0105;	 Catch:{ IndexOutOfBoundsException -> 0x0082 }
    L_0x008f:
        r0 = __rfc1421nibbles;	 Catch:{ IndexOutOfBoundsException -> 0x0082 }
        r1 = r5 + 1;
        r5 = r12[r5];	 Catch:{ IndexOutOfBoundsException -> 0x00e8 }
        r0 = r0[r5];	 Catch:{ IndexOutOfBoundsException -> 0x00e8 }
        r5 = __rfc1421nibbles;	 Catch:{ IndexOutOfBoundsException -> 0x00e8 }
        r7 = r1 + 1;
        r1 = r12[r1];	 Catch:{ IndexOutOfBoundsException -> 0x00e6 }
        r1 = r5[r1];	 Catch:{ IndexOutOfBoundsException -> 0x00e6 }
        r5 = __rfc1421nibbles;	 Catch:{ IndexOutOfBoundsException -> 0x00e6 }
        r8 = r7 + 1;
        r12 = r12[r7];	 Catch:{ IndexOutOfBoundsException -> 0x00e9 }
        r12 = r5[r12];	 Catch:{ IndexOutOfBoundsException -> 0x00e9 }
        if (r0 < 0) goto L_0x00be;	 Catch:{ IndexOutOfBoundsException -> 0x00e9 }
    L_0x00a9:
        if (r1 < 0) goto L_0x00be;	 Catch:{ IndexOutOfBoundsException -> 0x00e9 }
    L_0x00ab:
        if (r12 < 0) goto L_0x00be;	 Catch:{ IndexOutOfBoundsException -> 0x00e9 }
    L_0x00ad:
        r5 = r2 + 1;	 Catch:{ IndexOutOfBoundsException -> 0x00e9 }
        r0 = r0 << r4;	 Catch:{ IndexOutOfBoundsException -> 0x00e9 }
        r6 = r1 >>> 4;	 Catch:{ IndexOutOfBoundsException -> 0x00e9 }
        r0 = r0 | r6;	 Catch:{ IndexOutOfBoundsException -> 0x00e9 }
        r0 = (byte) r0;	 Catch:{ IndexOutOfBoundsException -> 0x00e9 }
        r3[r2] = r0;	 Catch:{ IndexOutOfBoundsException -> 0x00e9 }
        r0 = r1 << 4;	 Catch:{ IndexOutOfBoundsException -> 0x00e9 }
        r12 = r12 >>> r4;	 Catch:{ IndexOutOfBoundsException -> 0x00e9 }
        r12 = r12 | r0;	 Catch:{ IndexOutOfBoundsException -> 0x00e9 }
        r12 = (byte) r12;	 Catch:{ IndexOutOfBoundsException -> 0x00e9 }
        r3[r5] = r12;	 Catch:{ IndexOutOfBoundsException -> 0x00e9 }
        goto L_0x0105;	 Catch:{ IndexOutOfBoundsException -> 0x00e9 }
    L_0x00be:
        r12 = new java.lang.IllegalArgumentException;	 Catch:{ IndexOutOfBoundsException -> 0x00e9 }
        r12.<init>(r6);	 Catch:{ IndexOutOfBoundsException -> 0x00e9 }
        throw r12;	 Catch:{ IndexOutOfBoundsException -> 0x00e9 }
    L_0x00c4:
        r0 = __rfc1421nibbles;	 Catch:{ IndexOutOfBoundsException -> 0x0082 }
        r1 = r5 + 1;
        r5 = r12[r5];	 Catch:{ IndexOutOfBoundsException -> 0x00e8 }
        r0 = r0[r5];	 Catch:{ IndexOutOfBoundsException -> 0x00e8 }
        r5 = __rfc1421nibbles;	 Catch:{ IndexOutOfBoundsException -> 0x00e8 }
        r7 = r1 + 1;
        r12 = r12[r1];	 Catch:{ IndexOutOfBoundsException -> 0x00e6 }
        r12 = r5[r12];	 Catch:{ IndexOutOfBoundsException -> 0x00e6 }
        if (r0 < 0) goto L_0x00e0;	 Catch:{ IndexOutOfBoundsException -> 0x00e6 }
    L_0x00d6:
        if (r12 < 0) goto L_0x00e0;	 Catch:{ IndexOutOfBoundsException -> 0x00e6 }
    L_0x00d8:
        r0 = r0 << r4;	 Catch:{ IndexOutOfBoundsException -> 0x00e6 }
        r12 = r12 >>> 4;	 Catch:{ IndexOutOfBoundsException -> 0x00e6 }
        r12 = r12 | r0;	 Catch:{ IndexOutOfBoundsException -> 0x00e6 }
        r12 = (byte) r12;	 Catch:{ IndexOutOfBoundsException -> 0x00e6 }
        r3[r2] = r12;	 Catch:{ IndexOutOfBoundsException -> 0x00e6 }
        goto L_0x0105;	 Catch:{ IndexOutOfBoundsException -> 0x00e6 }
    L_0x00e0:
        r12 = new java.lang.IllegalArgumentException;	 Catch:{ IndexOutOfBoundsException -> 0x00e6 }
        r12.<init>(r6);	 Catch:{ IndexOutOfBoundsException -> 0x00e6 }
        throw r12;	 Catch:{ IndexOutOfBoundsException -> 0x00e6 }
    L_0x00e6:
        r8 = r7;
        goto L_0x00e9;
    L_0x00e8:
        r8 = r1;
    L_0x00e9:
        r12 = new java.lang.IllegalArgumentException;
        r0 = new java.lang.StringBuilder;
        r0.<init>();
        r1 = "char ";
        r0.append(r1);
        r0.append(r8);
        r1 = " was not B64 encoded";
        r0.append(r1);
        r0 = r0.toString();
        r12.<init>(r0);
        throw r12;
    L_0x0105:
        return r3;
    L_0x0106:
        r12 = new java.lang.IllegalArgumentException;
        r0 = "Input block size is not 4";
        r12.<init>(r0);
        goto L_0x010f;
    L_0x010e:
        throw r12;
    L_0x010f:
        goto L_0x010e;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.util.B64Code.decode(char[]):byte[]");
    }

    public static byte[] decode(String str) {
        if (str == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream((str.length() * 4) / 3);
        decode(str, byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }

    public static void decode(String str, ByteArrayOutputStream byteArrayOutputStream) {
        if (str != null) {
            if (byteArrayOutputStream != null) {
                byte[] bArr = new byte[4];
                int i = 0;
                int i2 = 0;
                while (i < str.length()) {
                    int i3 = i + 1;
                    char charAt = str.charAt(i);
                    if (charAt == __pad) {
                        break;
                    }
                    if (!Character.isWhitespace(charAt)) {
                        byte[] bArr2 = __rfc1421nibbles;
                        if (bArr2[charAt] >= (byte) 0) {
                            int i4 = i2 + 1;
                            bArr[i2] = bArr2[charAt];
                            if (i4 != 1) {
                                if (i4 == 2) {
                                    byteArrayOutputStream.write((bArr[1] >>> 4) | (bArr[0] << 2));
                                } else if (i4 == 3) {
                                    byteArrayOutputStream.write((bArr[1] << 4) | (bArr[2] >>> 2));
                                } else if (i4 == 4) {
                                    byteArrayOutputStream.write((bArr[2] << 6) | bArr[3]);
                                    i2 = 0;
                                }
                            }
                            i2 = i4;
                        } else {
                            throw new IllegalArgumentException("Not B64 encoded");
                        }
                    }
                    i = i3;
                }
                return;
            }
            throw new IllegalArgumentException("No outputstream for decoded bytes");
        }
    }

    public static void encode(int i, Appendable appendable) throws IOException {
        appendable.append(__rfc1421alphabet[((-67108864 & i) >> 26) & 63]);
        appendable.append(__rfc1421alphabet[((66060288 & i) >> 20) & 63]);
        appendable.append(__rfc1421alphabet[((1032192 & i) >> 14) & 63]);
        appendable.append(__rfc1421alphabet[((i & 16128) >> 8) & 63]);
        appendable.append(__rfc1421alphabet[((i & 252) >> 2) & 63]);
        appendable.append(__rfc1421alphabet[((i & 3) << 4) & 63]);
        appendable.append(61);
    }

    public static void encode(long j, Appendable appendable) throws IOException {
        int i = (int) ((j >> 32) & -4);
        appendable.append(__rfc1421alphabet[((-67108864 & i) >> 26) & 63]);
        appendable.append(__rfc1421alphabet[((66060288 & i) >> 20) & 63]);
        appendable.append(__rfc1421alphabet[((1032192 & i) >> 14) & 63]);
        appendable.append(__rfc1421alphabet[((i & 16128) >> 8) & 63]);
        appendable.append(__rfc1421alphabet[((i & 252) >> 2) & 63]);
        appendable.append(__rfc1421alphabet[(((i & 3) << 4) + (((int) (j >> 28)) & 15)) & 63]);
        j = 268435455 & ((int) j);
        appendable.append(__rfc1421alphabet[((264241152 & j) >> 22) & 63]);
        appendable.append(__rfc1421alphabet[((4128768 & j) >> 16) & 63]);
        appendable.append(__rfc1421alphabet[((64512 & j) >> 10) & 63]);
        appendable.append(__rfc1421alphabet[((j & 1008) >> 4) & 63]);
        appendable.append(__rfc1421alphabet[((j & 15) << 2) & 63]);
    }
}
