package org.bouncycastle.crypto.digests;

public class XofUtils {
    public static byte[] leftEncode(long j) {
        byte b = (byte) 1;
        long j2 = j;
        while (true) {
            j2 >>= 8;
            if (j2 == 0) {
                break;
            }
            b = (byte) (b + 1);
        }
        byte[] bArr = new byte[(b + 1)];
        bArr[0] = b;
        for (byte b2 = (byte) 1; b2 <= b; b2++) {
            bArr[b2] = (byte) ((int) (j >> ((b - b2) * 8)));
        }
        return bArr;
    }

    public static byte[] rightEncode(long j) {
        byte b = (byte) 1;
        long j2 = j;
        while (true) {
            j2 >>= 8;
            if (j2 == 0) {
                break;
            }
            b = (byte) (b + 1);
        }
        byte[] bArr = new byte[(b + 1)];
        bArr[b] = b;
        for (byte b2 = (byte) 0; b2 < b; b2++) {
            bArr[b2] = (byte) ((int) (j >> (((b - b2) - 1) * 8)));
        }
        return bArr;
    }
}
