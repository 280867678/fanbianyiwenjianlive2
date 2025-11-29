package org.bouncycastle.crypto.generators;

import java.io.ByteArrayOutputStream;
import java.util.HashSet;
import java.util.Set;
import kotlin.text.Typography;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.util.Arrays;
import org.bouncycastle.util.Strings;

public class OpenBSDBCrypt {
    private static final Set<String> allowedVersions = new HashSet();
    private static final byte[] decodingTable = new byte[128];
    private static final String defaultVersion = "2y";
    private static final byte[] encodingTable = new byte[]{(byte) 46, (byte) 47, (byte) 65, (byte) 66, (byte) 67, (byte) 68, (byte) 69, (byte) 70, (byte) 71, (byte) 72, (byte) 73, (byte) 74, TarConstants.LF_GNUTYPE_LONGLINK, TarConstants.LF_GNUTYPE_LONGNAME, (byte) 77, (byte) 78, (byte) 79, (byte) 80, (byte) 81, (byte) 82, TarConstants.LF_GNUTYPE_SPARSE, (byte) 84, (byte) 85, (byte) 86, (byte) 87, TarConstants.LF_PAX_EXTENDED_HEADER_UC, (byte) 89, (byte) 90, (byte) 97, (byte) 98, (byte) 99, (byte) 100, (byte) 101, (byte) 102, TarConstants.LF_PAX_GLOBAL_EXTENDED_HEADER, (byte) 104, (byte) 105, (byte) 106, (byte) 107, (byte) 108, (byte) 109, (byte) 110, (byte) 111, (byte) 112, (byte) 113, (byte) 114, (byte) 115, (byte) 116, (byte) 117, (byte) 118, (byte) 119, (byte) 120, (byte) 121, (byte) 122, TarConstants.LF_NORMAL, (byte) 49, (byte) 50, TarConstants.LF_CHR, TarConstants.LF_BLK, TarConstants.LF_DIR, TarConstants.LF_FIFO, TarConstants.LF_CONTIG, (byte) 56, (byte) 57};

    static {
        allowedVersions.add("2");
        allowedVersions.add("2x");
        allowedVersions.add("2a");
        allowedVersions.add(defaultVersion);
        allowedVersions.add("2b");
        int i = 0;
        int i2 = 0;
        while (true) {
            byte[] bArr = decodingTable;
            if (i2 >= bArr.length) {
                break;
            }
            bArr[i2] = (byte) -1;
            i2++;
        }
        while (true) {
            byte[] bArr2 = encodingTable;
            if (i < bArr2.length) {
                decodingTable[bArr2[i]] = (byte) i;
                i++;
            } else {
                return;
            }
        }
    }

    private OpenBSDBCrypt() {
    }

    public static boolean checkPassword(String str, byte[] bArr) {
        if (bArr != null) {
            return doCheckPassword(str, Arrays.clone(bArr));
        }
        throw new IllegalArgumentException("Missing password.");
    }

    public static boolean checkPassword(String str, char[] cArr) {
        if (cArr != null) {
            return doCheckPassword(str, Strings.toUTF8ByteArray(cArr));
        }
        throw new IllegalArgumentException("Missing password.");
    }

    private static String createBcryptString(String str, byte[] bArr, byte[] bArr2, int i) {
        if (allowedVersions.contains(str)) {
            StringBuilder stringBuilder = new StringBuilder(60);
            stringBuilder.append(Typography.dollar);
            stringBuilder.append(str);
            stringBuilder.append(Typography.dollar);
            if (i < 10) {
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("0");
                stringBuilder2.append(i);
                str = stringBuilder2.toString();
            } else {
                str = Integer.toString(i);
            }
            stringBuilder.append(str);
            stringBuilder.append(Typography.dollar);
            encodeData(stringBuilder, bArr2);
            encodeData(stringBuilder, BCrypt.generate(bArr, bArr2, i));
            return stringBuilder.toString();
        }
        StringBuilder stringBuilder3 = new StringBuilder();
        stringBuilder3.append("Version ");
        stringBuilder3.append(str);
        stringBuilder3.append(" is not accepted by this implementation.");
        throw new IllegalArgumentException(stringBuilder3.toString());
    }

    private static byte[] decodeSaltString(String str) {
        Object toCharArray = str.toCharArray();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(16);
        if (toCharArray.length == 22) {
            for (char c : toCharArray) {
                if (c > 'z' || c < '.' || (c > '9' && c < 'A')) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Salt string contains invalid character: ");
                    stringBuilder.append(c);
                    throw new IllegalArgumentException(stringBuilder.toString());
                }
            }
            Object obj = new char[24];
            System.arraycopy(toCharArray, 0, obj, 0, toCharArray.length);
            int length = obj.length;
            for (int i = 0; i < length; i += 4) {
                byte[] bArr = decodingTable;
                byte b = bArr[obj[i]];
                byte b2 = bArr[obj[i + 1]];
                byte b3 = bArr[obj[i + 2]];
                byte b4 = bArr[obj[i + 3]];
                byteArrayOutputStream.write((b << 2) | (b2 >> 4));
                byteArrayOutputStream.write((b2 << 4) | (b3 >> 2));
                byteArrayOutputStream.write(b4 | (b3 << 6));
            }
            toCharArray = byteArrayOutputStream.toByteArray();
            Object obj2 = new byte[16];
            System.arraycopy(toCharArray, 0, obj2, 0, obj2.length);
            return obj2;
        }
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("Invalid base64 salt length: ");
        stringBuilder2.append(toCharArray.length);
        stringBuilder2.append(" , 22 required.");
        throw new DataLengthException(stringBuilder2.toString());
    }

    private static boolean doCheckPassword(java.lang.String r9, byte[] r10) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = "Invalid cost factor: ";
        if (r9 == 0) goto L_0x0124;
    L_0x0004:
        r1 = 1;
        r2 = r9.charAt(r1);
        r3 = 50;
        if (r2 != r3) goto L_0x011c;
    L_0x000d:
        r2 = r9.length();
        r3 = 60;
        r4 = 2;
        r5 = 36;
        if (r2 == r3) goto L_0x003f;
    L_0x0018:
        r3 = 59;
        if (r2 != r3) goto L_0x0023;
    L_0x001c:
        r3 = r9.charAt(r4);
        if (r3 != r5) goto L_0x0023;
    L_0x0022:
        goto L_0x003f;
    L_0x0023:
        r9 = new org.bouncycastle.crypto.DataLengthException;
        r10 = new java.lang.StringBuilder;
        r10.<init>();
        r0 = "Bcrypt String length: ";
        r10.append(r0);
        r10.append(r2);
        r0 = ", 60 required.";
        r10.append(r0);
        r10 = r10.toString();
        r9.<init>(r10);
        throw r9;
    L_0x003f:
        r3 = r9.charAt(r4);
        r6 = "Invalid Bcrypt String format.";
        r7 = 3;
        r8 = 0;
        if (r3 != r5) goto L_0x005d;
    L_0x0049:
        r3 = r9.charAt(r8);
        if (r3 != r5) goto L_0x0057;
    L_0x004f:
        r3 = 5;
        r3 = r9.charAt(r3);
        if (r3 != r5) goto L_0x0057;
    L_0x0056:
        goto L_0x0070;
    L_0x0057:
        r9 = new java.lang.IllegalArgumentException;
        r9.<init>(r6);
        throw r9;
    L_0x005d:
        r3 = r9.charAt(r8);
        if (r3 != r5) goto L_0x0116;
    L_0x0063:
        r3 = r9.charAt(r7);
        if (r3 != r5) goto L_0x0116;
    L_0x0069:
        r3 = 6;
        r3 = r9.charAt(r3);
        if (r3 != r5) goto L_0x0116;
    L_0x0070:
        r3 = r9.charAt(r4);
        r6 = 4;
        if (r3 != r5) goto L_0x007c;
    L_0x0077:
        r3 = r9.substring(r1, r4);
        goto L_0x0081;
    L_0x007c:
        r3 = r9.substring(r1, r7);
        r7 = 4;
    L_0x0081:
        r4 = allowedVersions;
        r4 = r4.contains(r3);
        if (r4 == 0) goto L_0x00fa;
    L_0x0089:
        r4 = r7 + 2;
        r4 = r9.substring(r7, r4);
        r4 = java.lang.Integer.parseInt(r4);	 Catch:{ NumberFormatException -> 0x00e5 }
        if (r4 < r6) goto L_0x00cb;
    L_0x0095:
        r6 = 31;
        if (r4 > r6) goto L_0x00cb;
    L_0x0099:
        r0 = r9.lastIndexOf(r5);
        r0 = r0 + r1;
        r5 = r2 + -31;
        r0 = r9.substring(r0, r5);
        r0 = decodeSaltString(r0);
        r10 = doGenerate(r3, r10, r0, r4);
        r0 = r10.length();
        if (r2 != r0) goto L_0x00b4;
    L_0x00b2:
        r0 = 1;
        goto L_0x00b5;
    L_0x00b4:
        r0 = 0;
    L_0x00b5:
        r3 = r0;
        r0 = 0;
    L_0x00b7:
        if (r0 == r2) goto L_0x00ca;
    L_0x00b9:
        r4 = r9.charAt(r0);
        r5 = r10.charAt(r0);
        if (r4 != r5) goto L_0x00c5;
    L_0x00c3:
        r4 = 1;
        goto L_0x00c6;
    L_0x00c5:
        r4 = 0;
    L_0x00c6:
        r3 = r3 & r4;
        r0 = r0 + 1;
        goto L_0x00b7;
    L_0x00ca:
        return r3;
    L_0x00cb:
        r9 = new java.lang.IllegalArgumentException;
        r10 = new java.lang.StringBuilder;
        r10.<init>();
        r10.append(r0);
        r10.append(r4);
        r0 = ", 4 < cost < 31 expected.";
        r10.append(r0);
        r10 = r10.toString();
        r9.<init>(r10);
        throw r9;
    L_0x00e5:
        r9 = new java.lang.IllegalArgumentException;
        r10 = new java.lang.StringBuilder;
        r10.<init>();
        r10.append(r0);
        r10.append(r4);
        r10 = r10.toString();
        r9.<init>(r10);
        throw r9;
    L_0x00fa:
        r9 = new java.lang.IllegalArgumentException;
        r10 = new java.lang.StringBuilder;
        r10.<init>();
        r0 = "Bcrypt version '";
        r10.append(r0);
        r10.append(r3);
        r0 = "' is not supported by this implementation";
        r10.append(r0);
        r10 = r10.toString();
        r9.<init>(r10);
        throw r9;
    L_0x0116:
        r9 = new java.lang.IllegalArgumentException;
        r9.<init>(r6);
        throw r9;
    L_0x011c:
        r9 = new java.lang.IllegalArgumentException;
        r10 = "not a Bcrypt string";
        r9.<init>(r10);
        throw r9;
    L_0x0124:
        r9 = new java.lang.IllegalArgumentException;
        r10 = "Missing bcryptString.";
        r9.<init>(r10);
        goto L_0x012d;
    L_0x012c:
        throw r9;
    L_0x012d:
        goto L_0x012c;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.crypto.generators.OpenBSDBCrypt.doCheckPassword(java.lang.String, byte[]):boolean");
    }

    private static String doGenerate(String str, byte[] bArr, byte[] bArr2, int i) {
        if (!allowedVersions.contains(str)) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Version ");
            stringBuilder.append(str);
            stringBuilder.append(" is not accepted by this implementation.");
            throw new IllegalArgumentException(stringBuilder.toString());
        } else if (bArr2 == null) {
            throw new IllegalArgumentException("Salt required.");
        } else if (bArr2.length != 16) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("16 byte salt required: ");
            stringBuilder2.append(bArr2.length);
            throw new DataLengthException(stringBuilder2.toString());
        } else if (i < 4 || i > 31) {
            throw new IllegalArgumentException("Invalid cost factor.");
        } else {
            int i2 = 72;
            if (bArr.length < 72) {
                i2 = bArr.length + 1;
            }
            byte[] bArr3 = new byte[i2];
            System.arraycopy(bArr, 0, bArr3, 0, bArr3.length > bArr.length ? bArr.length : bArr3.length);
            Arrays.fill(bArr, (byte) 0);
            str = createBcryptString(str, bArr3, bArr2, i);
            Arrays.fill(bArr3, (byte) 0);
            return str;
        }
    }

    private static void encodeData(StringBuilder stringBuilder, byte[] bArr) {
        Object obj;
        if (bArr.length != 24) {
            if (bArr.length != 16) {
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("Invalid length: ");
                stringBuilder2.append(bArr.length);
                stringBuilder2.append(", 24 for key or 16 for salt expected");
                throw new DataLengthException(stringBuilder2.toString());
            }
        }
        int i = 0;
        if (bArr.length == 16) {
            obj = new byte[18];
            System.arraycopy(bArr, 0, obj, 0, bArr.length);
            bArr = obj;
            obj = 1;
        } else {
            bArr[bArr.length - 1] = (byte) 0;
            obj = null;
        }
        int length = bArr.length;
        while (i < length) {
            int i2 = bArr[i] & 255;
            int i3 = bArr[i + 1] & 255;
            int i4 = bArr[i + 2] & 255;
            stringBuilder.append((char) encodingTable[(i2 >>> 2) & 63]);
            stringBuilder.append((char) encodingTable[((i2 << 4) | (i3 >>> 4)) & 63]);
            stringBuilder.append((char) encodingTable[((i3 << 2) | (i4 >>> 6)) & 63]);
            stringBuilder.append((char) encodingTable[i4 & 63]);
            i += 3;
        }
        int length2 = stringBuilder.length();
        stringBuilder.setLength(obj == 1 ? length2 - 2 : length2 - 1);
    }

    public static String generate(String str, byte[] bArr, byte[] bArr2, int i) {
        if (bArr != null) {
            return doGenerate(str, Arrays.clone(bArr), bArr2, i);
        }
        throw new IllegalArgumentException("Password required.");
    }

    public static String generate(String str, char[] cArr, byte[] bArr, int i) {
        if (cArr != null) {
            return doGenerate(str, Strings.toUTF8ByteArray(cArr), bArr, i);
        }
        throw new IllegalArgumentException("Password required.");
    }

    public static String generate(byte[] bArr, byte[] bArr2, int i) {
        return generate(defaultVersion, bArr, bArr2, i);
    }

    public static String generate(char[] cArr, byte[] bArr, int i) {
        return generate(defaultVersion, cArr, bArr, i);
    }
}
