package com.alipay.sdk.pay.demo;

/* loaded from: classes.dex */
public final class Base64 {

    /* renamed from: a */
    public static byte[] f8898a = new byte[128];

    /* renamed from: b */
    public static char[] f8899b = new char[64];

    static {
        int i;
        int i2;
        int i3 = 0;
        for (int i4 = 0; i4 < 128; i4++) {
            f8898a[i4] = -1;
        }
        for (int i5 = 90; i5 >= 65; i5--) {
            f8898a[i5] = (byte) (i5 - 65);
        }
        int i6 = 122;
        while (true) {
            i = 26;
            if (i6 < 97) {
                break;
            }
            f8898a[i6] = (byte) ((i6 - 97) + 26);
            i6--;
        }
        int i7 = 57;
        while (true) {
            i2 = 52;
            if (i7 < 48) {
                break;
            }
            f8898a[i7] = (byte) ((i7 - 48) + 52);
            i7--;
        }
        byte[] bArr = f8898a;
        bArr[43] = 62;
        bArr[47] = 63;
        for (int i8 = 0; i8 <= 25; i8++) {
            f8899b[i8] = (char) (i8 + 65);
        }
        int i9 = 0;
        while (i <= 51) {
            f8899b[i] = (char) (i9 + 97);
            i++;
            i9++;
        }
        while (i2 <= 61) {
            f8899b[i2] = (char) (i3 + 48);
            i2++;
            i3++;
        }
        char[] cArr = f8899b;
        cArr[62] = '+';
        cArr[63] = '/';
    }
}
