package com.duoduo.util;

import android.annotation.SuppressLint;
import com.duoduo.ui.widgets.KeyboardListenRelativeLayout;
import com.pgl.sys.ces.out.ISdkLite;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import javax.crypto.KeyGenerator;
import javax.crypto.Mac;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;

/* compiled from: EncryptUtil.java */
@SuppressLint({"TrulyRandom"})
/* loaded from: classes.dex */
public class n {
    public static final String HmacMD5 = "HmacMD5";
    public static final String HmacSHA1 = "HmacSHA1";
    public static final String HmacSHA256 = "HmacSHA256";
    public static final String HmacSHA384 = "HmacSHA384";
    public static final String HmacSHA512 = "HmacSHA512";
    public static final String MD5 = "MD5";
    public static final String SHA1 = "SHA-1";
    public static final String SHA256 = "SHA-256";
    public static final String SHA384 = "SHA-384";
    public static final String SHA512 = "SHA-512";

    public static String a(File file, String str) throws IOException {
        try {
            MessageDigest instance = MessageDigest.getInstance(str);
            FileInputStream fileInputStream = new FileInputStream(file);
            byte[] bArr = new byte[1048576];
            while (true) {
                int read = fileInputStream.read(bArr);
                if (read > 0) {
                    instance.update(bArr, 0, read);
                } else {
                    fileInputStream.close();
                    return a(instance.digest());
                }
            }
        } catch (NoSuchAlgorithmException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public static String b(String str, String str2) {
        return a(str.getBytes(), str2);
    }

    /* renamed from: ًًٌٍََُِِِِّْْٜٕٕٜٖٕٜٖٞٗٔٛ٘ٚٝٝ٘ٙٙٓٔٔٙ٘ٔٗ  reason: not valid java name and contains not printable characters */
    private static int m3971(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1356710075);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٌٌٌٌٌٍََُِِِِّّّْْْٟٜٖٖٖٚٝ٘ٞٞٞٙٗٚٓٞٚٓٔ  reason: not valid java name and contains not printable characters */
    private static String m3972(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 50659));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 55326));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 6150));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public static String a(File file, String str, String str2) throws IOException {
        return a(file, a(str2, str));
    }

    public static String a(File file, SecretKey secretKey) throws IOException {
        try {
            Mac instance = Mac.getInstance(secretKey.getAlgorithm());
            instance.init(secretKey);
            FileInputStream fileInputStream = new FileInputStream(file);
            byte[] bArr = new byte[1048576];
            while (true) {
                int read = fileInputStream.read(bArr);
                if (read > 0) {
                    instance.update(bArr, 0, read);
                } else {
                    fileInputStream.close();
                    return a(instance.doFinal());
                }
            }
        } catch (InvalidKeyException e2) {
            e2.printStackTrace();
            return null;
        } catch (NoSuchAlgorithmException e3) {
            e3.printStackTrace();
            return null;
        }
    }

    public static String a(String str, String str2, String str3) {
        return a(str, a(str3, str2));
    }

    public static String a(String str, SecretKey secretKey) {
        return a(str.getBytes(), secretKey);
    }

    public static String a(byte[] bArr, String str) {
        if (!str.equals(m3972("얮\ud85aᠳ").intern()) && !str.equals(m3972("얰\ud856ᡇￒ엒").intern()) && !str.equals(m3972("얰\ud856ᡇￒ엑\ud82bᠰ").intern()) && !str.equals(m3972("얰\ud856ᡇￒ에\ud826ᠲ").intern()) && !str.equals(m3972("얰\ud856ᡇￒ엖\ud82fᠴ").intern())) {
            return null;
        }
        try {
            MessageDigest instance = MessageDigest.getInstance(str);
            instance.update(bArr);
            return a(instance.digest());
        } catch (NoSuchAlgorithmException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public static String a(byte[] bArr, String str, String str2) {
        return a(bArr, a(str2, str));
    }

    public static String a(byte[] bArr, SecretKey secretKey) {
        String algorithm = secretKey.getAlgorithm();
        if (!algorithm.equals(m3972("얫\ud873ᡧﾜ얮\ud85aᠳ").intern()) && !algorithm.equals(m3972("얫\ud873ᡧﾜ얰\ud856ᡇￎ").intern()) && !algorithm.equals(m3972("얫\ud873ᡧﾜ얰\ud856ᡇￍ엖\ud828").intern()) && !algorithm.equals(m3972("얫\ud873ᡧﾜ얰\ud856ᡇￌ엛\ud82a").intern()) && !algorithm.equals(m3972("얫\ud873ᡧﾜ얰\ud856ᡇￊ엒\ud82c").intern())) {
            return null;
        }
        try {
            Mac instance = Mac.getInstance(algorithm);
            instance.init(secretKey);
            return a(instance.doFinal(bArr));
        } catch (InvalidKeyException e2) {
            e2.printStackTrace();
            return null;
        } catch (NoSuchAlgorithmException e3) {
            e3.printStackTrace();
            return null;
        }
    }

    @SuppressLint({"TrulyRandom"})
    public static SecretKey a(String str) {
        try {
            return KeyGenerator.getInstance(str).generateKey();
        } catch (NoSuchAlgorithmException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public static SecretKey a(String str, String str2) {
        return new SecretKeySpec(str.getBytes(), str2);
    }

    public static String a(byte[] bArr) {
        String str = "";
        for (byte b2 : bArr) {
            String hexString = Integer.toHexString(b2 & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT);
            str = hexString.length() == 1 ? str + m3972("엓").intern() + hexString : str + hexString;
        }
        return str;
    }
}
