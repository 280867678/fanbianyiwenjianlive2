package com.blankj.utilcode.util;

import android.util.Base64;
import java.io.File;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.Mac;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: com.blankj.utilcode.util.u */
/* loaded from: classes.dex */
public final class EncryptUtils {

    /* renamed from: a */
    private static final char[] f11138a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    private EncryptUtils() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    /* renamed from: a */
    public static String m25963a(String str) {
        return (str == null || str.length() == 0) ? "" : m25959a(str.getBytes());
    }

    /* renamed from: a */
    public static String m25959a(byte[] bArr) {
        return m25889o(m25947b(bArr));
    }

    /* renamed from: b */
    public static byte[] m25947b(byte[] bArr) {
        return m25958a(bArr, "MD2");
    }

    /* renamed from: b */
    public static String m25950b(String str) {
        return (str == null || str.length() == 0) ? "" : m25940c(str.getBytes());
    }

    /* renamed from: a */
    public static String m25962a(String str, String str2) {
        if (str == null && str2 == null) {
            return "";
        }
        if (str2 == null) {
            return m25889o(m25934d(str.getBytes()));
        }
        if (str == null) {
            return m25889o(m25934d(str2.getBytes()));
        }
        return m25889o(m25934d((str + str2).getBytes()));
    }

    /* renamed from: c */
    public static String m25940c(byte[] bArr) {
        return m25889o(m25934d(bArr));
    }

    /* renamed from: a */
    public static String m25957a(byte[] bArr, byte[] bArr2) {
        if (bArr == null && bArr2 == null) {
            return "";
        }
        if (bArr2 == null) {
            return m25889o(m25934d(bArr));
        }
        if (bArr == null) {
            return m25889o(m25934d(bArr2));
        }
        byte[] bArr3 = new byte[bArr.length + bArr2.length];
        System.arraycopy(bArr, 0, bArr3, 0, bArr.length);
        System.arraycopy(bArr2, 0, bArr3, bArr.length, bArr2.length);
        return m25889o(m25934d(bArr3));
    }

    /* renamed from: d */
    public static byte[] m25934d(byte[] bArr) {
        return m25958a(bArr, "MD5");
    }

    /* renamed from: c */
    public static String m25943c(String str) {
        return m25964a(m25902k(str) ? null : new File(str));
    }

    /* renamed from: d */
    public static byte[] m25936d(String str) {
        return m25951b(m25902k(str) ? null : new File(str));
    }

    /* renamed from: a */
    public static String m25964a(File file) {
        return m25889o(m25951b(file));
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x003f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static byte[] m25951b(java.io.File r4) {
        /*
            r0 = 0
            if (r4 != 0) goto L_0x0004
            return r0
        L_0x0004:
            java.io.FileInputStream r1 = new java.io.FileInputStream     // Catch: all -> 0x0033, IOException -> 0x0036, NoSuchAlgorithmException -> 0x0038
            r1.<init>(r4)     // Catch: all -> 0x0033, IOException -> 0x0036, NoSuchAlgorithmException -> 0x0038
            java.lang.String r4 = "MD5"
            java.security.MessageDigest r4 = java.security.MessageDigest.getInstance(r4)     // Catch: IOException -> 0x002f, NoSuchAlgorithmException -> 0x0031, all -> 0x0048
            java.security.DigestInputStream r2 = new java.security.DigestInputStream     // Catch: IOException -> 0x002f, NoSuchAlgorithmException -> 0x0031, all -> 0x0048
            r2.<init>(r1, r4)     // Catch: IOException -> 0x002f, NoSuchAlgorithmException -> 0x0031, all -> 0x0048
            r4 = 262144(0x40000, float:3.67342E-40)
            byte[] r4 = new byte[r4]     // Catch: IOException -> 0x002f, NoSuchAlgorithmException -> 0x0031, all -> 0x0048
        L_0x0018:
            int r3 = r2.read(r4)     // Catch: IOException -> 0x002f, NoSuchAlgorithmException -> 0x0031, all -> 0x0048
            if (r3 > 0) goto L_0x0018
            java.security.MessageDigest r4 = r2.getMessageDigest()     // Catch: IOException -> 0x002f, NoSuchAlgorithmException -> 0x0031, all -> 0x0048
            byte[] r4 = r4.digest()     // Catch: IOException -> 0x002f, NoSuchAlgorithmException -> 0x0031, all -> 0x0048
            r1.close()     // Catch: IOException -> 0x002a
            goto L_0x002e
        L_0x002a:
            r0 = move-exception
            r0.printStackTrace()
        L_0x002e:
            return r4
        L_0x002f:
            r4 = move-exception
            goto L_0x003a
        L_0x0031:
            r4 = move-exception
            goto L_0x003a
        L_0x0033:
            r4 = move-exception
            r1 = r0
            goto L_0x0049
        L_0x0036:
            r4 = move-exception
            goto L_0x0039
        L_0x0038:
            r4 = move-exception
        L_0x0039:
            r1 = r0
        L_0x003a:
            r4.printStackTrace()     // Catch: all -> 0x0048
            if (r1 == 0) goto L_0x0047
            r1.close()     // Catch: IOException -> 0x0043
            goto L_0x0047
        L_0x0043:
            r4 = move-exception
            r4.printStackTrace()
        L_0x0047:
            return r0
        L_0x0048:
            r4 = move-exception
        L_0x0049:
            if (r1 == 0) goto L_0x0053
            r1.close()     // Catch: IOException -> 0x004f
            goto L_0x0053
        L_0x004f:
            r0 = move-exception
            r0.printStackTrace()
        L_0x0053:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.blankj.utilcode.util.EncryptUtils.m25951b(java.io.File):byte[]");
    }

    /* renamed from: e */
    public static String m25930e(String str) {
        return (str == null || str.length() == 0) ? "" : m25928e(str.getBytes());
    }

    /* renamed from: e */
    public static String m25928e(byte[] bArr) {
        return m25889o(m25922f(bArr));
    }

    /* renamed from: f */
    public static byte[] m25922f(byte[] bArr) {
        return m25958a(bArr, "SHA-1");
    }

    /* renamed from: f */
    public static String m25924f(String str) {
        return (str == null || str.length() == 0) ? "" : m25917g(str.getBytes());
    }

    /* renamed from: g */
    public static String m25917g(byte[] bArr) {
        return m25889o(m25913h(bArr));
    }

    /* renamed from: h */
    public static byte[] m25913h(byte[] bArr) {
        return m25958a(bArr, "SHA224");
    }

    /* renamed from: g */
    public static String m25919g(String str) {
        return (str == null || str.length() == 0) ? "" : m25909i(str.getBytes());
    }

    /* renamed from: i */
    public static String m25909i(byte[] bArr) {
        return m25889o(m25905j(bArr));
    }

    /* renamed from: j */
    public static byte[] m25905j(byte[] bArr) {
        return m25958a(bArr, "SHA-256");
    }

    /* renamed from: h */
    public static String m25914h(String str) {
        return (str == null || str.length() == 0) ? "" : m25901k(str.getBytes());
    }

    /* renamed from: k */
    public static String m25901k(byte[] bArr) {
        return m25889o(m25898l(bArr));
    }

    /* renamed from: l */
    public static byte[] m25898l(byte[] bArr) {
        return m25958a(bArr, "SHA-384");
    }

    /* renamed from: i */
    public static String m25910i(String str) {
        return (str == null || str.length() == 0) ? "" : m25895m(str.getBytes());
    }

    /* renamed from: m */
    public static String m25895m(byte[] bArr) {
        return m25889o(m25892n(bArr));
    }

    /* renamed from: n */
    public static byte[] m25892n(byte[] bArr) {
        return m25958a(bArr, "SHA-512");
    }

    /* renamed from: a */
    private static byte[] m25958a(byte[] bArr, String str) {
        if (bArr == null || bArr.length <= 0) {
            return null;
        }
        try {
            MessageDigest instance = MessageDigest.getInstance(str);
            instance.update(bArr);
            return instance.digest();
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: b */
    public static String m25949b(String str, String str2) {
        return (str == null || str.length() == 0 || str2 == null || str2.length() == 0) ? "" : m25946b(str.getBytes(), str2.getBytes());
    }

    /* renamed from: b */
    public static String m25946b(byte[] bArr, byte[] bArr2) {
        return m25889o(m25939c(bArr, bArr2));
    }

    /* renamed from: c */
    public static byte[] m25939c(byte[] bArr, byte[] bArr2) {
        return m25956a(bArr, bArr2, "HmacMD5");
    }

    /* renamed from: c */
    public static String m25942c(String str, String str2) {
        return (str == null || str.length() == 0 || str2 == null || str2.length() == 0) ? "" : m25933d(str.getBytes(), str2.getBytes());
    }

    /* renamed from: d */
    public static String m25933d(byte[] bArr, byte[] bArr2) {
        return m25889o(m25927e(bArr, bArr2));
    }

    /* renamed from: e */
    public static byte[] m25927e(byte[] bArr, byte[] bArr2) {
        return m25956a(bArr, bArr2, "HmacSHA1");
    }

    /* renamed from: d */
    public static String m25935d(String str, String str2) {
        return (str == null || str.length() == 0 || str2 == null || str2.length() == 0) ? "" : m25921f(str.getBytes(), str2.getBytes());
    }

    /* renamed from: f */
    public static String m25921f(byte[] bArr, byte[] bArr2) {
        return m25889o(m25916g(bArr, bArr2));
    }

    /* renamed from: g */
    public static byte[] m25916g(byte[] bArr, byte[] bArr2) {
        return m25956a(bArr, bArr2, "HmacSHA224");
    }

    /* renamed from: e */
    public static String m25929e(String str, String str2) {
        return (str == null || str.length() == 0 || str2 == null || str2.length() == 0) ? "" : m25912h(str.getBytes(), str2.getBytes());
    }

    /* renamed from: h */
    public static String m25912h(byte[] bArr, byte[] bArr2) {
        return m25889o(m25908i(bArr, bArr2));
    }

    /* renamed from: i */
    public static byte[] m25908i(byte[] bArr, byte[] bArr2) {
        return m25956a(bArr, bArr2, "HmacSHA256");
    }

    /* renamed from: f */
    public static String m25923f(String str, String str2) {
        return (str == null || str.length() == 0 || str2 == null || str2.length() == 0) ? "" : m25904j(str.getBytes(), str2.getBytes());
    }

    /* renamed from: j */
    public static String m25904j(byte[] bArr, byte[] bArr2) {
        return m25889o(m25900k(bArr, bArr2));
    }

    /* renamed from: k */
    public static byte[] m25900k(byte[] bArr, byte[] bArr2) {
        return m25956a(bArr, bArr2, "HmacSHA384");
    }

    /* renamed from: g */
    public static String m25918g(String str, String str2) {
        return (str == null || str.length() == 0 || str2 == null || str2.length() == 0) ? "" : m25897l(str.getBytes(), str2.getBytes());
    }

    /* renamed from: l */
    public static String m25897l(byte[] bArr, byte[] bArr2) {
        return m25889o(m25894m(bArr, bArr2));
    }

    /* renamed from: m */
    public static byte[] m25894m(byte[] bArr, byte[] bArr2) {
        return m25956a(bArr, bArr2, "HmacSHA512");
    }

    /* renamed from: a */
    private static byte[] m25956a(byte[] bArr, byte[] bArr2, String str) {
        if (bArr == null || bArr.length == 0 || bArr2 == null || bArr2.length == 0) {
            return null;
        }
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArr2, str);
            Mac instance = Mac.getInstance(str);
            instance.init(secretKeySpec);
            return instance.doFinal(bArr);
        } catch (InvalidKeyException | NoSuchAlgorithmException e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public static byte[] m25954a(byte[] bArr, byte[] bArr2, String str, byte[] bArr3) {
        return m25887p(m25938c(bArr, bArr2, str, bArr3));
    }

    /* renamed from: b */
    public static String m25945b(byte[] bArr, byte[] bArr2, String str, byte[] bArr3) {
        return m25889o(m25938c(bArr, bArr2, str, bArr3));
    }

    /* renamed from: c */
    public static byte[] m25938c(byte[] bArr, byte[] bArr2, String str, byte[] bArr3) {
        return m25955a(bArr, bArr2, "DES", str, bArr3, true);
    }

    /* renamed from: d */
    public static byte[] m25932d(byte[] bArr, byte[] bArr2, String str, byte[] bArr3) {
        return m25926e(m25886q(bArr), bArr2, str, bArr3);
    }

    /* renamed from: a */
    public static byte[] m25961a(String str, byte[] bArr, String str2, byte[] bArr2) {
        return m25926e(m25906j(str), bArr, str2, bArr2);
    }

    /* renamed from: e */
    public static byte[] m25926e(byte[] bArr, byte[] bArr2, String str, byte[] bArr3) {
        return m25955a(bArr, bArr2, "DES", str, bArr3, false);
    }

    /* renamed from: f */
    public static byte[] m25920f(byte[] bArr, byte[] bArr2, String str, byte[] bArr3) {
        return m25887p(m25911h(bArr, bArr2, str, bArr3));
    }

    /* renamed from: g */
    public static String m25915g(byte[] bArr, byte[] bArr2, String str, byte[] bArr3) {
        return m25889o(m25911h(bArr, bArr2, str, bArr3));
    }

    /* renamed from: h */
    public static byte[] m25911h(byte[] bArr, byte[] bArr2, String str, byte[] bArr3) {
        return m25955a(bArr, bArr2, "DESede", str, bArr3, true);
    }

    /* renamed from: i */
    public static byte[] m25907i(byte[] bArr, byte[] bArr2, String str, byte[] bArr3) {
        return m25903j(m25886q(bArr), bArr2, str, bArr3);
    }

    /* renamed from: b */
    public static byte[] m25948b(String str, byte[] bArr, String str2, byte[] bArr2) {
        return m25903j(m25906j(str), bArr, str2, bArr2);
    }

    /* renamed from: j */
    public static byte[] m25903j(byte[] bArr, byte[] bArr2, String str, byte[] bArr3) {
        return m25955a(bArr, bArr2, "DESede", str, bArr3, false);
    }

    /* renamed from: k */
    public static byte[] m25899k(byte[] bArr, byte[] bArr2, String str, byte[] bArr3) {
        return m25887p(m25893m(bArr, bArr2, str, bArr3));
    }

    /* renamed from: l */
    public static String m25896l(byte[] bArr, byte[] bArr2, String str, byte[] bArr3) {
        return m25889o(m25893m(bArr, bArr2, str, bArr3));
    }

    /* renamed from: m */
    public static byte[] m25893m(byte[] bArr, byte[] bArr2, String str, byte[] bArr3) {
        return m25955a(bArr, bArr2, "AES", str, bArr3, true);
    }

    /* renamed from: n */
    public static byte[] m25890n(byte[] bArr, byte[] bArr2, String str, byte[] bArr3) {
        return m25888o(m25886q(bArr), bArr2, str, bArr3);
    }

    /* renamed from: c */
    public static byte[] m25941c(String str, byte[] bArr, String str2, byte[] bArr2) {
        return m25888o(m25906j(str), bArr, str2, bArr2);
    }

    /* renamed from: o */
    public static byte[] m25888o(byte[] bArr, byte[] bArr2, String str, byte[] bArr3) {
        return m25955a(bArr, bArr2, "AES", str, bArr3, false);
    }

    /* renamed from: a */
    private static byte[] m25955a(byte[] bArr, byte[] bArr2, String str, String str2, byte[] bArr3, boolean z) {
        SecretKey secretKey;
        if (bArr == null || bArr.length == 0 || bArr2 == null || bArr2.length == 0) {
            return null;
        }
        try {
            if ("DES".equals(str)) {
                secretKey = SecretKeyFactory.getInstance(str).generateSecret(new DESKeySpec(bArr2));
            } else {
                secretKey = new SecretKeySpec(bArr2, str);
            }
            Cipher instance = Cipher.getInstance(str2);
            int i = 1;
            if (!(bArr3 == null || bArr3.length == 0)) {
                IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr3);
                if (!z) {
                    i = 2;
                }
                instance.init(i, secretKey, ivParameterSpec);
                return instance.doFinal(bArr);
            }
            i = 2;
            instance.init(i, secretKey);
            return instance.doFinal(bArr);
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public static byte[] m25953a(byte[] bArr, byte[] bArr2, boolean z, String str) {
        return m25887p(m25937c(bArr, bArr2, z, str));
    }

    /* renamed from: b */
    public static String m25944b(byte[] bArr, byte[] bArr2, boolean z, String str) {
        return m25889o(m25937c(bArr, bArr2, z, str));
    }

    /* renamed from: c */
    public static byte[] m25937c(byte[] bArr, byte[] bArr2, boolean z, String str) {
        return m25952a(bArr, bArr2, z, str, true);
    }

    /* renamed from: d */
    public static byte[] m25931d(byte[] bArr, byte[] bArr2, boolean z, String str) {
        return m25925e(m25886q(bArr), bArr2, z, str);
    }

    /* renamed from: a */
    public static byte[] m25960a(String str, byte[] bArr, boolean z, String str2) {
        return m25925e(m25906j(str), bArr, z, str2);
    }

    /* renamed from: e */
    public static byte[] m25925e(byte[] bArr, byte[] bArr2, boolean z, String str) {
        return m25952a(bArr, bArr2, z, str, false);
    }

    /* renamed from: a */
    private static byte[] m25952a(byte[] bArr, byte[] bArr2, boolean z, String str, boolean z2) {
        Key key;
        if (bArr == null || bArr.length == 0 || bArr2 == null || bArr2.length == 0) {
            return null;
        }
        try {
            if (z) {
                key = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(bArr2));
            } else {
                key = KeyFactory.getInstance("RSA").generatePrivate(new PKCS8EncodedKeySpec(bArr2));
            }
            if (key == null) {
                return null;
            }
            Cipher instance = Cipher.getInstance(str);
            instance.init(z2 ? 1 : 2, key);
            int length = bArr.length;
            int i = z2 ? 117 : 128;
            int i2 = length / i;
            if (i2 <= 0) {
                return instance.doFinal(bArr);
            }
            byte[] bArr3 = new byte[i];
            byte[] bArr4 = new byte[0];
            int i3 = 0;
            for (int i4 = 0; i4 < i2; i4++) {
                System.arraycopy(bArr, i3, bArr3, 0, i);
                bArr4 = m25891n(bArr4, instance.doFinal(bArr3));
                i3 += i;
            }
            if (i3 == length) {
                return bArr4;
            }
            int i5 = length - i3;
            byte[] bArr5 = new byte[i5];
            System.arraycopy(bArr, i3, bArr5, 0, i5);
            return m25891n(bArr4, instance.doFinal(bArr5));
        } catch (InvalidKeyException e) {
            e.printStackTrace();
            return null;
        } catch (NoSuchAlgorithmException e2) {
            e2.printStackTrace();
            return null;
        } catch (InvalidKeySpecException e3) {
            e3.printStackTrace();
            return null;
        } catch (BadPaddingException e4) {
            e4.printStackTrace();
            return null;
        } catch (IllegalBlockSizeException e5) {
            e5.printStackTrace();
            return null;
        } catch (NoSuchPaddingException e6) {
            e6.printStackTrace();
            return null;
        }
    }

    /* renamed from: n */
    private static byte[] m25891n(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = new byte[bArr.length + bArr2.length];
        System.arraycopy(bArr, 0, bArr3, 0, bArr.length);
        System.arraycopy(bArr2, 0, bArr3, bArr.length, bArr2.length);
        return bArr3;
    }

    /* renamed from: o */
    private static String m25889o(byte[] bArr) {
        int length;
        if (bArr == null || (length = bArr.length) <= 0) {
            return "";
        }
        char[] cArr = new char[length << 1];
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = i + 1;
            char[] cArr2 = f11138a;
            cArr[i] = cArr2[(bArr[i2] >> 4) & 15];
            i = i3 + 1;
            cArr[i3] = cArr2[bArr[i2] & 15];
        }
        return new String(cArr);
    }

    /* renamed from: j */
    private static byte[] m25906j(String str) {
        if (m25902k(str)) {
            return null;
        }
        int length = str.length();
        if (length % 2 != 0) {
            str = "0" + str;
            length++;
        }
        char[] charArray = str.toUpperCase().toCharArray();
        byte[] bArr = new byte[length >> 1];
        for (int i = 0; i < length; i += 2) {
            bArr[i >> 1] = (byte) ((m25965a(charArray[i]) << 4) | m25965a(charArray[i + 1]));
        }
        return bArr;
    }

    /* renamed from: a */
    private static int m25965a(char c) {
        if (c >= '0' && c <= '9') {
            return c - '0';
        }
        if (c >= 'A' && c <= 'F') {
            return (c - 'A') + 10;
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: p */
    private static byte[] m25887p(byte[] bArr) {
        return Base64.encode(bArr, 2);
    }

    /* renamed from: q */
    private static byte[] m25886q(byte[] bArr) {
        return Base64.decode(bArr, 2);
    }

    /* renamed from: k */
    private static boolean m25902k(String str) {
        if (str == null) {
            return true;
        }
        int length = str.length();
        for (int i = 0; i < length; i++) {
            if (!Character.isWhitespace(str.charAt(i))) {
                return false;
            }
        }
        return true;
    }
}
