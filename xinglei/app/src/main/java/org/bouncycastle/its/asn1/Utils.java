package org.bouncycastle.its.asn1;

import org.bouncycastle.util.Arrays;

/* loaded from: classes3.dex */
class Utils {
    Utils() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static byte[] octetStringFixed(byte[] bArr) {
        if (bArr.length >= 1 && bArr.length <= 32) {
            return Arrays.clone(bArr);
        }
        throw new IllegalArgumentException("octet string out of range");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static byte[] octetStringFixed(byte[] bArr, int i) {
        if (bArr.length == i) {
            return bArr;
        }
        throw new IllegalArgumentException("octet string out of range");
    }
}
