package com.hex.wanshiwu.v2.nidongde.p361ks.util;

import java.security.MessageDigest;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.jetbrains.annotations.NotNull;

/* renamed from: com.hex.wanshiwu.v2.nidongde.ks.util.KSRequestUtil */
/* loaded from: classes2.dex */
public class KSRequestUtil {
    /* renamed from: a */
    public static String m12798a(@NotNull String str) {
        return m12797a(str, "ljhlksslgkjfhlksuo8472rju6p2od03");
    }

    @NotNull
    /* renamed from: a */
    public static String m12797a(@NotNull String str, String str2) {
        try {
            Cipher cipher = Cipher.getInstance("AES/CFB/NoPadding");
            byte[][] a = m12799a(32, 16, null, str2.getBytes("UTF-8"), 0);
            cipher.init(1, new SecretKeySpec(a[0], "AES"), new IvParameterSpec(a[1]));
            return m12796a(m12795a(cipher.getIV(), cipher.doFinal(str.getBytes("UTF-8"))));
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public static byte[][] m12799a(int i, int i2, byte[] bArr, byte[] bArr2, int i3) throws Exception {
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

    /* renamed from: a */
    public static byte[] m12795a(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = new byte[bArr.length + bArr2.length];
        System.arraycopy(bArr, 0, bArr3, 0, bArr.length);
        System.arraycopy(bArr2, 0, bArr3, bArr.length, bArr2.length);
        return bArr3;
    }

    /* renamed from: a */
    public static String m12796a(byte[] bArr) {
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
}
