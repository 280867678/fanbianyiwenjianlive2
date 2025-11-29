package com.tencent.cos.xml.s3;

/* loaded from: classes2.dex */
public enum CodecUtils {
    ;

    public static int sanitize(String str, byte[] bArr) {
        int length = bArr.length;
        char[] charArray = str.toCharArray();
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            char c2 = charArray[i3];
            if (!(c2 == '\r' || c2 == '\n' || c2 == ' ')) {
                if (c2 <= 127) {
                    i2++;
                    bArr[i2] = (byte) c2;
                } else {
                    throw new IllegalArgumentException("Invalid character found at position " + i3 + " for " + str);
                }
            }
        }
        return i2;
    }

    public static void sanityCheckLastPos(int i2, int i3) {
        if ((i2 & i3) != 0) {
            throw new IllegalArgumentException("Invalid last non-pad character detected");
        }
    }

    public static byte[] toBytesDirect(String str) {
        char[] charArray = str.toCharArray();
        byte[] bArr = new byte[charArray.length];
        for (int i2 = 0; i2 < bArr.length; i2++) {
            char c2 = charArray[i2];
            if (c2 <= 127) {
                bArr[i2] = (byte) c2;
            } else {
                throw new IllegalArgumentException("Invalid character found at position " + i2 + " for " + str);
            }
        }
        return bArr;
    }

    public static String toStringDirect(byte[] bArr) {
        char[] cArr = new char[bArr.length];
        int i2 = 0;
        for (byte b2 : bArr) {
            i2++;
            cArr[i2] = (char) b2;
        }
        return new String(cArr);
    }
}
