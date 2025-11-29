package com.taobao.gcanvas.util;

import org.apache.commons.compress.archivers.tar.TarConstants;
import org.eclipse.jetty.http.HttpTokens;

public final class GCanvasBase64 {
    public static byte[] decode(byte[] bArr) {
        return decode(bArr, bArr.length);
    }

    public static byte[] decode(byte[] bArr, int i) {
        int i2 = (i / 4) * 3;
        if (i2 == 0) {
            return new byte[0];
        }
        Object obj = new byte[i2];
        int i3 = 0;
        while (true) {
            byte b = bArr[i - 1];
            if (!(b == (byte) 10 || b == HttpTokens.CARRIAGE_RETURN || b == HttpTokens.SPACE)) {
                if (b != (byte) 9) {
                    if (b != (byte) 61) {
                        break;
                    }
                    i3++;
                }
            }
            i--;
        }
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        for (int i7 = 0; i7 < i; i7++) {
            byte b2 = bArr[i7];
            if (!(b2 == (byte) 10 || b2 == HttpTokens.CARRIAGE_RETURN || b2 == HttpTokens.SPACE)) {
                if (b2 != (byte) 9) {
                    int i8;
                    if (b2 >= (byte) 65 && b2 <= (byte) 90) {
                        i8 = b2 - 65;
                    } else if (b2 >= (byte) 97 && b2 <= (byte) 122) {
                        i8 = b2 - 71;
                    } else if (b2 >= TarConstants.LF_NORMAL && b2 <= (byte) 57) {
                        i8 = b2 + 4;
                    } else if (b2 == (byte) 43) {
                        i8 = 62;
                    } else if (b2 != (byte) 47) {
                        return null;
                    } else {
                        i8 = 63;
                    }
                    i4 = (i4 << 6) | ((byte) i8);
                    if (i6 % 4 == 3) {
                        i8 = i5 + 1;
                        obj[i5] = (byte) (i4 >> 16);
                        i5 = i8 + 1;
                        obj[i8] = (byte) (i4 >> 8);
                        i8 = i5 + 1;
                        obj[i5] = (byte) i4;
                        i5 = i8;
                    }
                    i6++;
                }
            }
        }
        if (i3 > 0) {
            bArr = i4 << (i3 * 6);
            i = i5 + 1;
            obj[i5] = (byte) (bArr >> 16);
            if (i3 == 1) {
                i5 = i + 1;
                obj[i] = (byte) (bArr >> 8);
            } else {
                i5 = i;
            }
        }
        bArr = new byte[i5];
        System.arraycopy(obj, 0, bArr, 0, i5);
        return bArr;
    }
}
