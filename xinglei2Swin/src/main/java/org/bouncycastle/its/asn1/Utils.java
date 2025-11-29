package org.bouncycastle.its.asn1;

import org.bouncycastle.util.Arrays;

class Utils {
    Utils() {
    }

    static byte[] octetStringFixed(byte[] bArr) {
        if (bArr.length >= 1 && bArr.length <= 32) {
            return Arrays.clone(bArr);
        }
        throw new IllegalArgumentException("octet string out of range");
    }

    static byte[] octetStringFixed(byte[] bArr, int i) {
        if (bArr.length == i) {
            return bArr;
        }
        throw new IllegalArgumentException("octet string out of range");
    }
}
