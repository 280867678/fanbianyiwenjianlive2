package com.google.android.exoplayer2.util;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;

/* renamed from: com.google.android.exoplayer2.util.h0 */
/* loaded from: classes3.dex */
public class C1449h0 {
    public static byte[][] OooO00o(int i, int i2, byte[] bArr, byte[] bArr2, int i3) throws Exception {
        MessageDigest messageDigest = MessageDigest.getInstance("md5");
        int i4 = i;
        byte[] bArr3 = new byte[i4];
        int i5 = i2;
        byte[] bArr4 = new byte[i5];
        byte[][] bArr5 = {bArr3, bArr4};
        if (bArr2 == null) {
            return bArr5;
        }
        byte[] bArr6 = null;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        while (true) {
            messageDigest.reset();
            i6++;
            if (i6 > 0) {
                messageDigest.update(bArr6);
            }
            messageDigest.update(bArr2);
            if (bArr != null) {
                messageDigest.update(bArr, 0, 8);
            }
            bArr6 = messageDigest.digest();
            for (int i9 = 1; i9 < i3; i9++) {
                messageDigest.reset();
                messageDigest.update(bArr6);
                bArr6 = messageDigest.digest();
            }
            int i10 = 0;
            if (i4 > 0) {
                while (i4 != 0 && i10 != bArr6.length) {
                    bArr3[i7] = bArr6[i10];
                    i4--;
                    i10++;
                    i7++;
                }
            }
            if (i5 > 0 && i10 != bArr6.length) {
                while (i5 != 0 && i10 != bArr6.length) {
                    bArr4[i8] = bArr6[i10];
                    i5--;
                    i10++;
                    i8++;
                }
            }
            if (i4 == 0 && i5 == 0) {
                Arrays.fill(bArr6, (byte) 0);
                return bArr5;
            }
        }
    }

    public static String OooO0O0(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bArr) {
            String hexString = Integer.toHexString(b & 255);
            if (hexString.length() == 1) {
                sb.append("0");
            }
            sb.append(hexString);
        }
        return sb.toString();
    }

    public static String OooO0OO(byte[] bArr) {
        StringBuilder sb;
        String str = "";
        for (byte b : bArr) {
            String hexString = Integer.toHexString(b & 255);
            if (hexString.length() == 1) {
                sb = new StringBuilder();
                sb.append(str);
                str = "0";
            } else {
                sb = new StringBuilder();
            }
            sb.append(str);
            sb.append(hexString);
            str = sb.toString();
        }
        return str.toUpperCase();
    }

    public static byte[] OooO0Oo(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = new byte[bArr.length + bArr2.length];
        System.arraycopy(bArr, 0, bArr3, 0, bArr.length);
        System.arraycopy(bArr2, 0, bArr3, bArr.length, bArr2.length);
        return bArr3;
    }

    public static byte[] OooO0o(String str) {
        if (str == null) {
            return null;
        }
        int length = str.length();
        if (length % 2 == 1) {
            return null;
        }
        int i = length / 2;
        byte[] bArr = new byte[i];
        for (int i2 = 0; i2 != i; i2++) {
            int i3 = i2 * 2;
            bArr[i2] = (byte) Integer.parseInt(str.substring(i3, i3 + 2), 16);
        }
        return bArr;
    }

    public static String OooO0o0(String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            messageDigest.update(str.getBytes(StandardCharsets.UTF_8));
            return OooO0O0(messageDigest.digest());
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
            return "";
        }
    }
}
