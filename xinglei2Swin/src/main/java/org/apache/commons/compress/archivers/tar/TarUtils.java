package org.apache.commons.compress.archivers.tar;

import io.agora.rtc.Constants;
import java.io.IOException;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import org.apache.commons.compress.archivers.zip.ZipEncoding;
import org.apache.commons.compress.archivers.zip.ZipEncodingHelper;
import org.eclipse.jetty.http.HttpTokens;

public class TarUtils {
    private static final int BYTE_MASK = 255;
    static final ZipEncoding DEFAULT_ENCODING = ZipEncodingHelper.getZipEncoding(null);
    static final ZipEncoding FALLBACK_ENCODING = new ZipEncoding() {
        public boolean canEncode(String str) {
            return true;
        }

        public ByteBuffer encode(String str) {
            int length = str.length();
            byte[] bArr = new byte[length];
            for (int i = 0; i < length; i++) {
                bArr[i] = (byte) str.charAt(i);
            }
            return ByteBuffer.wrap(bArr);
        }

        public String decode(byte[] bArr) {
            StringBuilder stringBuilder = new StringBuilder(r0);
            for (byte b : bArr) {
                if (b == (byte) 0) {
                    break;
                }
                stringBuilder.append((char) (b & 255));
            }
            return stringBuilder.toString();
        }
    };

    private TarUtils() {
    }

    public static long parseOctal(byte[] bArr, int i, int i2) {
        int i3 = i + i2;
        if (i2 >= 2) {
            long j = 0;
            if (bArr[i] == (byte) 0) {
                return 0;
            }
            int i4 = i;
            while (i4 < i3 && bArr[i4] == HttpTokens.SPACE) {
                i4++;
            }
            byte b = bArr[i3 - 1];
            while (i4 < i3 && (r5 == (byte) 0 || r5 == HttpTokens.SPACE)) {
                i3--;
                b = bArr[i3 - 1];
            }
            while (i4 < i3) {
                byte b2 = bArr[i4];
                if (b2 < TarConstants.LF_NORMAL || b2 > TarConstants.LF_CONTIG) {
                    throw new IllegalArgumentException(exceptionMessage(bArr, i, i2, i4, b2));
                }
                j = (j << 3) + ((long) (b2 - 48));
                i4++;
            }
            return j;
        }
        i = new StringBuilder();
        i.append("Length ");
        i.append(i2);
        i.append(" must be at least 2");
        throw new IllegalArgumentException(i.toString());
    }

    public static long parseOctalOrBinary(byte[] bArr, int i, int i2) {
        if ((bArr[i] & 128) == 0) {
            return parseOctal(bArr, i, i2);
        }
        boolean z = bArr[i] == (byte) -1;
        if (i2 < 9) {
            return parseBinaryLong(bArr, i, i2, z);
        }
        return parseBinaryBigInteger(bArr, i, i2, z);
    }

    private static long parseBinaryLong(byte[] bArr, int i, int i2, boolean z) {
        if (i2 < 9) {
            long j = 0;
            for (int i3 = 1; i3 < i2; i3++) {
                j = (j << 8) + ((long) (bArr[i + i3] & 255));
            }
            if (z) {
                j = (j - 1) ^ (((long) Math.pow(2.0d, (double) ((i2 - 1) * 8))) - 1);
            }
            return z ? -j : j;
        } else {
            z = new StringBuilder();
            z.append("At offset ");
            z.append(i);
            z.append(", ");
            z.append(i2);
            z.append(" byte binary number");
            z.append(" exceeds maximum signed long");
            z.append(" value");
            throw new IllegalArgumentException(z.toString());
        }
    }

    private static long parseBinaryBigInteger(byte[] bArr, int i, int i2, boolean z) {
        int i3 = i2 - 1;
        Object obj = new byte[i3];
        System.arraycopy(bArr, i + 1, obj, 0, i3);
        bArr = new BigInteger(obj);
        if (z) {
            bArr = bArr.add(BigInteger.valueOf(-1)).not();
        }
        if (bArr.bitLength() <= 63) {
            bArr = bArr.longValue();
            return z ? -bArr : bArr;
        } else {
            z = new StringBuilder();
            z.append("At offset ");
            z.append(i);
            z.append(", ");
            z.append(i2);
            z.append(" byte binary number");
            z.append(" exceeds maximum signed long");
            z.append(" value");
            throw new IllegalArgumentException(z.toString());
        }
    }

    public static boolean parseBoolean(byte[] bArr, int i) {
        return bArr[i] == 1;
    }

    private static String exceptionMessage(byte[] bArr, int i, int i2, int i3, byte b) {
        bArr = new String(bArr, i, i2).replaceAll("\u0000", "{NUL}");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Invalid byte ");
        stringBuilder.append(b);
        stringBuilder.append(" at offset ");
        stringBuilder.append(i3 - i);
        stringBuilder.append(" in '");
        stringBuilder.append(bArr);
        stringBuilder.append("' len=");
        stringBuilder.append(i2);
        return stringBuilder.toString();
    }

    public static java.lang.String parseName(byte[] r1, int r2, int r3) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = DEFAULT_ENCODING;	 Catch:{ IOException -> 0x0007 }
        r1 = parseName(r1, r2, r3, r0);	 Catch:{ IOException -> 0x0007 }
        return r1;
    L_0x0007:
        r0 = FALLBACK_ENCODING;	 Catch:{ IOException -> 0x000e }
        r1 = parseName(r1, r2, r3, r0);	 Catch:{ IOException -> 0x000e }
        return r1;
    L_0x000e:
        r1 = move-exception;
        r2 = new java.lang.RuntimeException;
        r2.<init>(r1);
        throw r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.compress.archivers.tar.TarUtils.parseName(byte[], int, int):java.lang.String");
    }

    public static String parseName(byte[] bArr, int i, int i2, ZipEncoding zipEncoding) throws IOException {
        while (i2 > 0) {
            if (bArr[(i + i2) - 1] != (byte) 0) {
                break;
            }
            i2--;
        }
        if (i2 <= 0) {
            return "";
        }
        Object obj = new byte[i2];
        System.arraycopy(bArr, i, obj, 0, i2);
        return zipEncoding.decode(obj);
    }

    public static int formatNameBytes(java.lang.String r1, byte[] r2, int r3, int r4) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = DEFAULT_ENCODING;	 Catch:{ IOException -> 0x0007 }
        r1 = formatNameBytes(r1, r2, r3, r4, r0);	 Catch:{ IOException -> 0x0007 }
        return r1;
    L_0x0007:
        r0 = FALLBACK_ENCODING;	 Catch:{ IOException -> 0x000e }
        r1 = formatNameBytes(r1, r2, r3, r4, r0);	 Catch:{ IOException -> 0x000e }
        return r1;
    L_0x000e:
        r1 = move-exception;
        r2 = new java.lang.RuntimeException;
        r2.<init>(r1);
        throw r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.compress.archivers.tar.TarUtils.formatNameBytes(java.lang.String, byte[], int, int):int");
    }

    public static int formatNameBytes(String str, byte[] bArr, int i, int i2, ZipEncoding zipEncoding) throws IOException {
        int length = str.length();
        ByteBuffer encode = zipEncoding.encode(str);
        while (encode.limit() > i2 && length > 0) {
            length--;
            encode = zipEncoding.encode(str.substring(0, length));
        }
        str = encode.limit() - encode.position();
        System.arraycopy(encode.array(), encode.arrayOffset(), bArr, i, str);
        while (str < i2) {
            bArr[i + str] = (byte) 0;
            str++;
        }
        return i + i2;
    }

    public static void formatUnsignedOctalString(long j, byte[] bArr, int i, int i2) {
        int i3 = i2 - 1;
        if (j == 0) {
            j = i3 - 1;
            bArr[i3 + i] = TarConstants.LF_NORMAL;
        } else {
            long j2 = j;
            while (i3 >= 0 && j2 != 0) {
                bArr[i + i3] = (byte) (((byte) ((int) (7 & j2))) + 48);
                j2 >>>= 3;
                i3--;
            }
            if (j2 == 0) {
                j = i3;
            } else {
                i = new StringBuilder();
                i.append(j);
                i.append("=");
                i.append(Long.toOctalString(j));
                i.append(" will not fit in octal number buffer of length ");
                i.append(i2);
                throw new IllegalArgumentException(i.toString());
            }
        }
        while (j >= null) {
            bArr[i + j] = TarConstants.LF_NORMAL;
            j--;
        }
    }

    public static int formatOctalBytes(long j, byte[] bArr, int i, int i2) {
        int i3 = i2 - 2;
        formatUnsignedOctalString(j, bArr, i, i3);
        j = i3 + 1;
        bArr[i3 + i] = HttpTokens.SPACE;
        bArr[j + i] = (byte) 0;
        return i + i2;
    }

    public static int formatLongOctalBytes(long j, byte[] bArr, int i, int i2) {
        int i3 = i2 - 1;
        formatUnsignedOctalString(j, bArr, i, i3);
        bArr[i3 + i] = 32;
        return i + i2;
    }

    public static int formatLongOctalOrBinaryBytes(long j, byte[] bArr, int i, int i2) {
        long j2 = i2 == 8 ? TarConstants.MAXID : TarConstants.MAXSIZE;
        boolean z = j < 0;
        if (!z && j <= j2) {
            return formatLongOctalBytes(j, bArr, i, i2);
        }
        if (i2 < 9) {
            formatLongBinary(j, bArr, i, i2, z);
        }
        formatBigIntegerBinary(j, bArr, i, i2, z);
        bArr[i] = (byte) (z ? 255 : 128);
        return i + i2;
    }

    private static void formatLongBinary(long j, byte[] bArr, int i, int i2, boolean z) {
        int i3 = (i2 - 1) * 8;
        long j2 = 1 << i3;
        long abs = Math.abs(j);
        if (abs < j2) {
            if (z) {
                abs = ((abs ^ (j2 - 1)) | ((long) (true << i3))) + 1;
            }
            for (i2 = (i2 + i) - 1; i2 >= i; i2--) {
                bArr[i2] = (byte) ((int) abs);
                abs >>= 8;
            }
            return;
        }
        i = new StringBuilder();
        i.append("Value ");
        i.append(j);
        i.append(" is too large for ");
        i.append(i2);
        i.append(" byte field.");
        throw new IllegalArgumentException(i.toString());
    }

    private static void formatBigIntegerBinary(long j, byte[] bArr, int i, int i2, boolean z) {
        j = BigInteger.valueOf(j).toByteArray();
        int length = j.length;
        i2 = (i2 + i) - length;
        int i3 = 0;
        System.arraycopy(j, 0, bArr, i2, length);
        if (z) {
            i3 = 255;
        }
        j = (byte) i3;
        while (true) {
            i++;
            if (i < i2) {
                bArr[i] = j;
            } else {
                return;
            }
        }
    }

    public static int formatCheckSumOctalBytes(long j, byte[] bArr, int i, int i2) {
        int i3 = i2 - 2;
        formatUnsignedOctalString(j, bArr, i, i3);
        j = i3 + 1;
        bArr[i3 + i] = (byte) 0;
        bArr[j + i] = HttpTokens.SPACE;
        return i + i2;
    }

    public static long computeCheckSum(byte[] bArr) {
        long j = 0;
        for (byte b : bArr) {
            j += (long) (b & 255);
        }
        return j;
    }

    public static boolean verifyCheckSum(byte[] bArr) {
        long j = 0;
        long j2 = j;
        int i = 0;
        long j3 = j2;
        int i2 = 0;
        while (i2 < bArr.length) {
            int i3 = bArr[i2];
            if (148 <= i2 && i2 < Constants.ERR_PUBLISH_STREAM_FORMAT_NOT_SUPPORTED) {
                if (48 <= i3 && i3 <= 55) {
                    int i4 = i + 1;
                    if (i < 6) {
                        j3 = ((j3 * 8) + ((long) i3)) - 48;
                        i = i4;
                        i3 = 32;
                    } else {
                        i = i4;
                    }
                }
                if (i > 0) {
                    i = 6;
                }
                i3 = 32;
            }
            j += (long) (i3 & 255);
            j2 += (long) i3;
            i2++;
        }
        if (j3 == j || j3 == j2 || j3 > j) {
            return true;
        }
        return false;
    }
}
