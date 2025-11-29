package org.apache.commons.compress.archivers.cpio;

class CpioUtil {
    static long fileType(long j) {
        return j & 61440;
    }

    CpioUtil() {
    }

    static long byteArray2long(byte[] bArr, boolean z) {
        if (bArr.length % 2 == 0) {
            Object obj = new byte[bArr.length];
            System.arraycopy(bArr, 0, obj, 0, bArr.length);
            if (!z) {
                z = false;
                while (z < obj.length) {
                    byte b = obj[z];
                    int i = z + 1;
                    obj[z] = obj[i];
                    obj[i] = b;
                    z = i + 1;
                }
            }
            long j = (long) (obj[0] & 255);
            for (bArr = 1; bArr < obj.length; bArr++) {
                j = (j << true) | ((long) (obj[bArr] & 255));
            }
            return j;
        }
        throw new UnsupportedOperationException();
    }

    static byte[] long2byteArray(long j, int i, boolean z) {
        byte[] bArr = new byte[i];
        if (i % 2 != 0 || i < 2) {
            throw new UnsupportedOperationException();
        }
        for (int i2 = i - 1; i2 >= 0; i2--) {
            bArr[i2] = (byte) ((int) (255 & j));
            j >>= 8;
        }
        if (!z) {
            j = null;
            while (j < i) {
                byte b = bArr[j];
                z = j + 1;
                bArr[j] = bArr[z];
                bArr[z] = b;
                j = z + 1;
            }
        }
        return bArr;
    }
}
