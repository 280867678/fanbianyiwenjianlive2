package com.blankj.utilcode.util;

import android.os.Build;
import java.io.File;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* compiled from: EncryptUtils.java */
/* loaded from: classes.dex */
public final class y {
    private y() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    public static String a(String str) {
        return (str == null || str.length() == 0) ? "" : b(str.getBytes());
    }

    public static String b(byte[] bArr) {
        return i1.e(a(bArr));
    }

    public static byte[] c(byte[] bArr) {
        return a(bArr, "MD5");
    }

    public static String d(String str) {
        return (str == null || str.length() == 0) ? "" : d(str.getBytes());
    }

    public static String e(String str) {
        return (str == null || str.length() == 0) ? "" : f(str.getBytes());
    }

    public static String f(byte[] bArr) {
        return i1.e(e(bArr));
    }

    public static String g(String str, String str2) {
        if (str == null && str2 == null) {
            return "";
        }
        if (str2 == null) {
            return i1.e(c(str.getBytes()));
        }
        if (str == null) {
            return i1.e(c(str2.getBytes()));
        }
        return i1.e(c((str + str2).getBytes()));
    }

    public static String h(byte[] bArr) {
        return i1.e(g(bArr));
    }

    public static byte[] i(byte[] bArr) {
        return a(bArr, "SHA-256");
    }

    public static String j(byte[] bArr) {
        return i1.e(i(bArr));
    }

    public static byte[] k(byte[] bArr) {
        return a(bArr, "SHA-384");
    }

    public static String l(byte[] bArr) {
        return i1.e(k(bArr));
    }

    public static String m(byte[] bArr, byte[] bArr2) {
        if (bArr == null && bArr2 == null) {
            return "";
        }
        if (bArr2 == null) {
            return i1.e(c(bArr));
        }
        if (bArr == null) {
            return i1.e(c(bArr2));
        }
        byte[] bArr3 = new byte[bArr.length + bArr2.length];
        System.arraycopy(bArr, 0, bArr3, 0, bArr.length);
        System.arraycopy(bArr2, 0, bArr3, bArr.length, bArr2.length);
        return i1.e(c(bArr3));
    }

    public static String n(byte[] bArr) {
        return i1.e(m(bArr));
    }

    public static String o(byte[] bArr, byte[] bArr2, String str, byte[] bArr3) {
        return i1.e(m(bArr, bArr2, str, bArr3));
    }

    public static byte[] b(String str) {
        return a(i1.n(str) ? null : new File(str));
    }

    public static String c(String str) {
        return b(i1.n(str) ? null : new File(str));
    }

    public static String f(String str) {
        return (str == null || str.length() == 0) ? "" : h(str.getBytes());
    }

    public static String h(String str) {
        return (str == null || str.length() == 0) ? "" : l(str.getBytes());
    }

    public static String i(String str) {
        return (str == null || str.length() == 0) ? "" : n(str.getBytes());
    }

    public static String j(byte[] bArr, byte[] bArr2) {
        return i1.e(i(bArr, bArr2));
    }

    public static byte[] k(byte[] bArr, byte[] bArr2) {
        return a(bArr, bArr2, "HmacSHA512");
    }

    public static String l(byte[] bArr, byte[] bArr2) {
        return i1.e(k(bArr, bArr2));
    }

    public static byte[] n(byte[] bArr, byte[] bArr2, String str, byte[] bArr3) {
        return i1.b(m(bArr, bArr2, str, bArr3));
    }

    public static byte[] o(byte[] bArr, byte[] bArr2) {
        if (bArr == null || bArr.length == 0 || bArr2 == null) {
            return null;
        }
        if (bArr2.length < 1 || bArr2.length > 256) {
            throw new IllegalArgumentException("key must be between 1 and 256 bytes");
        }
        byte[] bArr3 = new byte[256];
        byte[] bArr4 = new byte[256];
        int length = bArr2.length;
        for (int i = 0; i < 256; i++) {
            bArr3[i] = (byte) i;
            bArr4[i] = bArr2[i % length];
        }
        int i2 = 0;
        for (int i3 = 0; i3 < 256; i3++) {
            i2 = (i2 + bArr3[i3] + bArr4[i3]) & 255;
            byte b2 = bArr3[i2];
            bArr3[i2] = bArr3[i3];
            bArr3[i3] = b2;
        }
        byte[] bArr5 = new byte[bArr.length];
        int i4 = 0;
        for (int i5 = 0; i5 < bArr.length; i5++) {
            i4 = (i4 + 1) & 255;
            i2 = (i2 + bArr3[i4]) & 255;
            byte b3 = bArr3[i2];
            bArr3[i2] = bArr3[i4];
            bArr3[i4] = b3;
            bArr5[i5] = (byte) (bArr3[(bArr3[i4] + bArr3[i2]) & 255] ^ bArr[i5]);
        }
        return bArr5;
    }

    public static byte[] a(byte[] bArr) {
        return a(bArr, "MD2");
    }

    public static String d(byte[] bArr) {
        return i1.e(c(bArr));
    }

    public static byte[] e(byte[] bArr) {
        return a(bArr, "SHA-1");
    }

    public static byte[] j(byte[] bArr, byte[] bArr2, String str, byte[] bArr3) {
        return a(bArr, bArr2, "AES", str, bArr3, true);
    }

    public static byte[] k(byte[] bArr, byte[] bArr2, String str, byte[] bArr3) {
        return i1.b(j(bArr, bArr2, str, bArr3));
    }

    public static String l(byte[] bArr, byte[] bArr2, String str, byte[] bArr3) {
        return i1.e(j(bArr, bArr2, str, bArr3));
    }

    private static byte[] n(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = new byte[bArr.length + bArr2.length];
        System.arraycopy(bArr, 0, bArr3, 0, bArr.length);
        System.arraycopy(bArr2, 0, bArr3, bArr.length, bArr2.length);
        return bArr3;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x003f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static byte[] a(java.io.File r4) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.blankj.utilcode.util.y.a(java.io.File):byte[]");
    }

    public static String b(File file) {
        return i1.e(a(file));
    }

    public static byte[] c(byte[] bArr, byte[] bArr2) {
        return a(bArr, bArr2, "HmacSHA1");
    }

    public static String d(byte[] bArr, byte[] bArr2) {
        return i1.e(c(bArr, bArr2));
    }

    public static byte[] e(byte[] bArr, byte[] bArr2) {
        return a(bArr, bArr2, "HmacSHA224");
    }

    public static String f(byte[] bArr, byte[] bArr2) {
        return i1.e(e(bArr, bArr2));
    }

    public static byte[] g(byte[] bArr) {
        return a(bArr, "SHA224");
    }

    public static String h(byte[] bArr, byte[] bArr2) {
        return i1.e(g(bArr, bArr2));
    }

    public static byte[] i(byte[] bArr, byte[] bArr2) {
        return a(bArr, bArr2, "HmacSHA384");
    }

    public static String b(byte[] bArr, byte[] bArr2) {
        return i1.e(a(bArr, bArr2));
    }

    public static String c(String str, String str2) {
        return (str == null || str.length() == 0 || str2 == null || str2.length() == 0) ? "" : f(str.getBytes(), str2.getBytes());
    }

    public static String d(String str, String str2) {
        return (str == null || str.length() == 0 || str2 == null || str2.length() == 0) ? "" : h(str.getBytes(), str2.getBytes());
    }

    public static String e(String str, String str2) {
        return (str == null || str.length() == 0 || str2 == null || str2.length() == 0) ? "" : j(str.getBytes(), str2.getBytes());
    }

    public static String f(String str, String str2) {
        return (str == null || str.length() == 0 || str2 == null || str2.length() == 0) ? "" : l(str.getBytes(), str2.getBytes());
    }

    public static String g(String str) {
        return (str == null || str.length() == 0) ? "" : j(str.getBytes());
    }

    public static byte[] h(byte[] bArr, byte[] bArr2, String str, byte[] bArr3) {
        return i1.b(g(bArr, bArr2, str, bArr3));
    }

    public static String i(byte[] bArr, byte[] bArr2, String str, byte[] bArr3) {
        return i1.e(g(bArr, bArr2, str, bArr3));
    }

    public static String b(String str, String str2) {
        return (str == null || str.length() == 0 || str2 == null || str2.length() == 0) ? "" : d(str.getBytes(), str2.getBytes());
    }

    public static byte[] c(String str, byte[] bArr, String str2, byte[] bArr2) {
        return f(i1.j(str), bArr, str2, bArr2);
    }

    public static byte[] d(byte[] bArr, byte[] bArr2, String str, byte[] bArr3) {
        return f(i1.a(bArr), bArr2, str, bArr3);
    }

    public static byte[] e(byte[] bArr, byte[] bArr2, String str, byte[] bArr3) {
        return a(i1.a(bArr), bArr2, str, bArr3);
    }

    public static byte[] f(byte[] bArr, byte[] bArr2, String str, byte[] bArr3) {
        return a(bArr, bArr2, "DES", str, bArr3, false);
    }

    public static byte[] g(byte[] bArr, byte[] bArr2) {
        return a(bArr, bArr2, "HmacSHA256");
    }

    public static byte[] m(byte[] bArr) {
        return a(bArr, "SHA-512");
    }

    public static byte[] b(String str, byte[] bArr, String str2, byte[] bArr2) {
        return b(i1.j(str), bArr, str2, bArr2);
    }

    public static byte[] c(byte[] bArr, byte[] bArr2, String str, byte[] bArr3) {
        return b(i1.a(bArr), bArr2, str, bArr3);
    }

    public static byte[] d(byte[] bArr, byte[] bArr2, int i, String str) {
        return i1.b(c(bArr, bArr2, i, str));
    }

    public static String e(byte[] bArr, byte[] bArr2, int i, String str) {
        return i1.e(c(bArr, bArr2, i, str));
    }

    public static byte[] g(byte[] bArr, byte[] bArr2, String str, byte[] bArr3) {
        return a(bArr, bArr2, "DESede", str, bArr3, true);
    }

    public static byte[] m(byte[] bArr, byte[] bArr2, String str, byte[] bArr3) {
        return a(bArr, bArr2, "DES", str, bArr3, true);
    }

    public static byte[] b(byte[] bArr, byte[] bArr2, String str, byte[] bArr3) {
        return a(bArr, bArr2, "AES", str, bArr3, false);
    }

    public static byte[] c(byte[] bArr, byte[] bArr2, int i, String str) {
        return a(bArr, bArr2, i, str, true);
    }

    public static byte[] b(byte[] bArr, byte[] bArr2, int i, String str) {
        return a(bArr, bArr2, i, str, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static byte[] a(byte[] bArr, String str) {
        if (bArr != null && bArr.length > 0) {
            try {
                MessageDigest instance = MessageDigest.getInstance(str);
                instance.update(bArr);
                return instance.digest();
            } catch (NoSuchAlgorithmException e) {
                e.printStackTrace();
            }
        }
        return null;
    }

    public static String a(String str, String str2) {
        return (str == null || str.length() == 0 || str2 == null || str2.length() == 0) ? "" : b(str.getBytes(), str2.getBytes());
    }

    public static byte[] a(byte[] bArr, byte[] bArr2) {
        return a(bArr, bArr2, "HmacMD5");
    }

    private static byte[] a(byte[] bArr, byte[] bArr2, String str) {
        if (!(bArr == null || bArr.length == 0 || bArr2 == null || bArr2.length == 0)) {
            try {
                SecretKeySpec secretKeySpec = new SecretKeySpec(bArr2, str);
                Mac instance = Mac.getInstance(str);
                instance.init(secretKeySpec);
                return instance.doFinal(bArr);
            } catch (InvalidKeyException | NoSuchAlgorithmException e) {
                e.printStackTrace();
            }
        }
        return null;
    }

    public static byte[] a(String str, byte[] bArr, String str2, byte[] bArr2) {
        return a(i1.j(str), bArr, str2, bArr2);
    }

    public static byte[] a(byte[] bArr, byte[] bArr2, String str, byte[] bArr3) {
        return a(bArr, bArr2, "DESede", str, bArr3, false);
    }

    private static byte[] a(byte[] bArr, byte[] bArr2, String str, String str2, byte[] bArr3, boolean z) {
        SecretKey secretKey;
        if (!(bArr == null || bArr.length == 0 || bArr2 == null || bArr2.length == 0)) {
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
            }
        }
        return null;
    }

    public static byte[] a(byte[] bArr, byte[] bArr2, int i, String str) {
        return b(i1.a(bArr), bArr2, i, str);
    }

    public static byte[] a(String str, byte[] bArr, int i, String str2) {
        return b(i1.j(str), bArr, i, str2);
    }

    private static byte[] a(byte[] bArr, byte[] bArr2, int i, String str, boolean z) {
        KeyFactory keyFactory;
        Key key;
        if (!(bArr == null || bArr.length == 0 || bArr2 == null || bArr2.length == 0)) {
            try {
                if (Build.VERSION.SDK_INT < 28) {
                    keyFactory = KeyFactory.getInstance("RSA", "BC");
                } else {
                    keyFactory = KeyFactory.getInstance("RSA");
                }
                if (z) {
                    key = keyFactory.generatePublic(new X509EncodedKeySpec(bArr2));
                } else {
                    key = keyFactory.generatePrivate(new PKCS8EncodedKeySpec(bArr2));
                }
                if (key == null) {
                    return null;
                }
                Cipher instance = Cipher.getInstance(str);
                instance.init(z ? 1 : 2, key);
                int length = bArr.length;
                int i2 = i / 8;
                if (z && str.toLowerCase().endsWith("pkcs1padding")) {
                    i2 -= 11;
                }
                int i3 = length / i2;
                if (i3 <= 0) {
                    return instance.doFinal(bArr);
                }
                byte[] bArr3 = new byte[0];
                byte[] bArr4 = new byte[i2];
                int i4 = 0;
                for (int i5 = 0; i5 < i3; i5++) {
                    System.arraycopy(bArr, i4, bArr4, 0, i2);
                    bArr3 = n(bArr3, instance.doFinal(bArr4));
                    i4 += i2;
                }
                if (i4 == length) {
                    return bArr3;
                }
                int i6 = length - i4;
                byte[] bArr5 = new byte[i6];
                System.arraycopy(bArr, i4, bArr5, 0, i6);
                return n(bArr3, instance.doFinal(bArr5));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return null;
    }
}
