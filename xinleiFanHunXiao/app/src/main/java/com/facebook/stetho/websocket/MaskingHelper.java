package com.facebook.stetho.websocket;

/* loaded from: classes6.dex */
class MaskingHelper {
    MaskingHelper() {
    }

    public static void unmask(byte[] bArr, byte[] bArr2, int i, int i2) {
        int i3 = 0;
        while (true) {
            i2--;
            if (i2 > 0) {
                i++;
                i3++;
                bArr2[i] = (byte) (bArr[i3 % bArr.length] ^ bArr2[i]);
            } else {
                return;
            }
        }
    }
}
