package com.hex.wanshiwu.v2.nidongde.p361ks.util;

import java.security.MessageDigest;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: com.hex.wanshiwu.v2.nidongde.ks.util.KSResponseUtil */
/* loaded from: classes2.dex */
public class KSResponseUtil {
    /* renamed from: a */
    public static String m12792a(String str, String str2) {
        try {
            byte[] a = m12793a(str);
            byte[] copyOfRange = Arrays.copyOfRange(a, 0, 16);
            byte[] copyOfRange2 = Arrays.copyOfRange(a, 16, a.length);
            byte[][] a2 = m12794a(32, 16, null, str2.getBytes("UTF-8"), 0);
            IvParameterSpec ivParameterSpec = new IvParameterSpec(copyOfRange);
            SecretKeySpec secretKeySpec = new SecretKeySpec(a2[0], "AES");
            Cipher cipher = Cipher.getInstance("AES/CFB/NoPadding");
            cipher.init(2, secretKeySpec, ivParameterSpec);
            return new String(cipher.doFinal(copyOfRange2), "UTF-8");
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: b */
    public static String m12791b(String str) {
        return m12792a(str, "ljhlksslgkjfhlksuo8472rju6p2od03");
    }

    /* renamed from: a */
    public static byte[] m12793a(String str) {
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

    /* renamed from: a */
    public static byte[][] m12794a(int i, int i2, byte[] bArr, byte[] bArr2, int i3) throws Exception {
        byte[] digest;
        int i4;
        MessageDigest messageDigest = MessageDigest.getInstance("md5");
        byte[] bArr3 = new byte[i];
        byte[] bArr4 = new byte[i2];
        byte[][] bArr5 = {bArr3, bArr4};
        if (bArr2 == null) {
            return bArr5;
        }
        byte[] bArr6 = null;
        int i5 = i2;
        int i6 = 0;
        int i7 = 0;
        int i8 = i;
        int i9 = 0;
        while (true) {
            messageDigest.reset();
            i9++;
            if (i9 > 0) {
                messageDigest.update(bArr6);
            }
            messageDigest.update(bArr2);
            if (bArr != null) {
                messageDigest.update(bArr, 0, 8);
            }
            digest = messageDigest.digest();
            for (int i10 = 1; i10 < i3; i10++) {
                messageDigest.reset();
                messageDigest.update(digest);
                digest = messageDigest.digest();
            }
            if (i8 > 0) {
                i4 = 0;
                while (i8 != 0 && i4 != digest.length) {
                    bArr3[i6] = digest[i4];
                    i8--;
                    i4++;
                    i6++;
                }
            } else {
                i4 = 0;
            }
            if (i5 > 0 && i4 != digest.length) {
                while (i5 != 0 && i4 != digest.length) {
                    bArr4[i7] = digest[i4];
                    i5--;
                    i4++;
                    i7++;
                }
            }
            if (i8 == 0 && i5 == 0) {
                break;
            }
            bArr6 = digest;
        }
        for (int i11 = 0; i11 < digest.length; i11++) {
            digest[i11] = 0;
        }
        return bArr5;
    }
}
