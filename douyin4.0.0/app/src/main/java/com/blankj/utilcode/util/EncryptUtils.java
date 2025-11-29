package com.blankj.utilcode.util;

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

/* renamed from: com.blankj.utilcode.util.w */
/* loaded from: classes.dex */
public final class EncryptUtils {
    private EncryptUtils() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    /* renamed from: a */
    public static String m28986a(String str) {
        return (str == null || str.length() == 0) ? "" : m28982a(str.getBytes());
    }

    /* renamed from: a */
    public static String m28982a(byte[] bArr) {
        return UtilsBridge.m29915a(m28970b(bArr));
    }

    /* renamed from: b */
    public static byte[] m28970b(byte[] bArr) {
        return m28981a(bArr, "MD2");
    }

    /* renamed from: b */
    public static String m28973b(String str) {
        return (str == null || str.length() == 0) ? "" : m28963c(str.getBytes());
    }

    /* renamed from: a */
    public static String m28985a(String str, String str2) {
        if (str == null && str2 == null) {
            return "";
        }
        if (str2 == null) {
            return UtilsBridge.m29915a(m28957d(str.getBytes()));
        }
        if (str == null) {
            return UtilsBridge.m29915a(m28957d(str2.getBytes()));
        }
        return UtilsBridge.m29915a(m28957d((str + str2).getBytes()));
    }

    /* renamed from: c */
    public static String m28963c(byte[] bArr) {
        return UtilsBridge.m29915a(m28957d(bArr));
    }

    /* renamed from: a */
    public static String m28980a(byte[] bArr, byte[] bArr2) {
        if (bArr == null && bArr2 == null) {
            return "";
        }
        if (bArr2 == null) {
            return UtilsBridge.m29915a(m28957d(bArr));
        }
        if (bArr == null) {
            return UtilsBridge.m29915a(m28957d(bArr2));
        }
        byte[] bArr3 = new byte[bArr.length + bArr2.length];
        System.arraycopy(bArr, 0, bArr3, 0, bArr.length);
        System.arraycopy(bArr2, 0, bArr3, bArr.length, bArr2.length);
        return UtilsBridge.m29915a(m28957d(bArr3));
    }

    /* renamed from: d */
    public static byte[] m28957d(byte[] bArr) {
        return m28981a(bArr, "MD5");
    }

    /* renamed from: c */
    public static String m28966c(String str) {
        return m28987a(UtilsBridge.m29853o(str) ? null : new File(str));
    }

    /* renamed from: d */
    public static byte[] m28959d(String str) {
        return m28974b(UtilsBridge.m29853o(str) ? null : new File(str));
    }

    /* renamed from: a */
    public static String m28987a(File file) {
        return UtilsBridge.m29915a(m28974b(file));
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x003f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static byte[] m28974b(java.io.File r4) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.blankj.utilcode.util.EncryptUtils.m28974b(java.io.File):byte[]");
    }

    /* renamed from: e */
    public static String m28953e(String str) {
        return (str == null || str.length() == 0) ? "" : m28951e(str.getBytes());
    }

    /* renamed from: e */
    public static String m28951e(byte[] bArr) {
        return UtilsBridge.m29915a(m28945f(bArr));
    }

    /* renamed from: f */
    public static byte[] m28945f(byte[] bArr) {
        return m28981a(bArr, "SHA-1");
    }

    /* renamed from: f */
    public static String m28947f(String str) {
        return (str == null || str.length() == 0) ? "" : m28940g(str.getBytes());
    }

    /* renamed from: g */
    public static String m28940g(byte[] bArr) {
        return UtilsBridge.m29915a(m28936h(bArr));
    }

    /* renamed from: h */
    public static byte[] m28936h(byte[] bArr) {
        return m28981a(bArr, "SHA224");
    }

    /* renamed from: g */
    public static String m28942g(String str) {
        return (str == null || str.length() == 0) ? "" : m28932i(str.getBytes());
    }

    /* renamed from: i */
    public static String m28932i(byte[] bArr) {
        return UtilsBridge.m29915a(m28929j(bArr));
    }

    /* renamed from: j */
    public static byte[] m28929j(byte[] bArr) {
        return m28981a(bArr, "SHA-256");
    }

    /* renamed from: h */
    public static String m28937h(String str) {
        return (str == null || str.length() == 0) ? "" : m28926k(str.getBytes());
    }

    /* renamed from: k */
    public static String m28926k(byte[] bArr) {
        return UtilsBridge.m29915a(m28923l(bArr));
    }

    /* renamed from: l */
    public static byte[] m28923l(byte[] bArr) {
        return m28981a(bArr, "SHA-384");
    }

    /* renamed from: i */
    public static String m28933i(String str) {
        return (str == null || str.length() == 0) ? "" : m28920m(str.getBytes());
    }

    /* renamed from: m */
    public static String m28920m(byte[] bArr) {
        return UtilsBridge.m29915a(m28917n(bArr));
    }

    /* renamed from: n */
    public static byte[] m28917n(byte[] bArr) {
        return m28981a(bArr, "SHA-512");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static byte[] m28981a(byte[] bArr, String str) {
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
    public static String m28972b(String str, String str2) {
        return (str == null || str.length() == 0 || str2 == null || str2.length() == 0) ? "" : m28969b(str.getBytes(), str2.getBytes());
    }

    /* renamed from: b */
    public static String m28969b(byte[] bArr, byte[] bArr2) {
        return UtilsBridge.m29915a(m28962c(bArr, bArr2));
    }

    /* renamed from: c */
    public static byte[] m28962c(byte[] bArr, byte[] bArr2) {
        return m28977a(bArr, bArr2, "HmacMD5");
    }

    /* renamed from: c */
    public static String m28965c(String str, String str2) {
        return (str == null || str.length() == 0 || str2 == null || str2.length() == 0) ? "" : m28956d(str.getBytes(), str2.getBytes());
    }

    /* renamed from: d */
    public static String m28956d(byte[] bArr, byte[] bArr2) {
        return UtilsBridge.m29915a(m28950e(bArr, bArr2));
    }

    /* renamed from: e */
    public static byte[] m28950e(byte[] bArr, byte[] bArr2) {
        return m28977a(bArr, bArr2, "HmacSHA1");
    }

    /* renamed from: d */
    public static String m28958d(String str, String str2) {
        return (str == null || str.length() == 0 || str2 == null || str2.length() == 0) ? "" : m28944f(str.getBytes(), str2.getBytes());
    }

    /* renamed from: f */
    public static String m28944f(byte[] bArr, byte[] bArr2) {
        return UtilsBridge.m29915a(m28939g(bArr, bArr2));
    }

    /* renamed from: g */
    public static byte[] m28939g(byte[] bArr, byte[] bArr2) {
        return m28977a(bArr, bArr2, "HmacSHA224");
    }

    /* renamed from: e */
    public static String m28952e(String str, String str2) {
        return (str == null || str.length() == 0 || str2 == null || str2.length() == 0) ? "" : m28935h(str.getBytes(), str2.getBytes());
    }

    /* renamed from: h */
    public static String m28935h(byte[] bArr, byte[] bArr2) {
        return UtilsBridge.m29915a(m28931i(bArr, bArr2));
    }

    /* renamed from: i */
    public static byte[] m28931i(byte[] bArr, byte[] bArr2) {
        return m28977a(bArr, bArr2, "HmacSHA256");
    }

    /* renamed from: f */
    public static String m28946f(String str, String str2) {
        return (str == null || str.length() == 0 || str2 == null || str2.length() == 0) ? "" : m28928j(str.getBytes(), str2.getBytes());
    }

    /* renamed from: j */
    public static String m28928j(byte[] bArr, byte[] bArr2) {
        return UtilsBridge.m29915a(m28925k(bArr, bArr2));
    }

    /* renamed from: k */
    public static byte[] m28925k(byte[] bArr, byte[] bArr2) {
        return m28977a(bArr, bArr2, "HmacSHA384");
    }

    /* renamed from: g */
    public static String m28941g(String str, String str2) {
        return (str == null || str.length() == 0 || str2 == null || str2.length() == 0) ? "" : m28922l(str.getBytes(), str2.getBytes());
    }

    /* renamed from: l */
    public static String m28922l(byte[] bArr, byte[] bArr2) {
        return UtilsBridge.m29915a(m28919m(bArr, bArr2));
    }

    /* renamed from: m */
    public static byte[] m28919m(byte[] bArr, byte[] bArr2) {
        return m28977a(bArr, bArr2, "HmacSHA512");
    }

    /* renamed from: a */
    private static byte[] m28977a(byte[] bArr, byte[] bArr2, String str) {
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
    public static byte[] m28975a(byte[] bArr, byte[] bArr2, String str, byte[] bArr3) {
        return UtilsBridge.m29877f(m28960c(bArr, bArr2, str, bArr3));
    }

    /* renamed from: b */
    public static String m28967b(byte[] bArr, byte[] bArr2, String str, byte[] bArr3) {
        return UtilsBridge.m29915a(m28960c(bArr, bArr2, str, bArr3));
    }

    /* renamed from: c */
    public static byte[] m28960c(byte[] bArr, byte[] bArr2, String str, byte[] bArr3) {
        return m28976a(bArr, bArr2, "DES", str, bArr3, true);
    }

    /* renamed from: d */
    public static byte[] m28954d(byte[] bArr, byte[] bArr2, String str, byte[] bArr3) {
        return m28948e(UtilsBridge.m29873g(bArr), bArr2, str, bArr3);
    }

    /* renamed from: a */
    public static byte[] m28983a(String str, byte[] bArr, String str2, byte[] bArr2) {
        return m28948e(UtilsBridge.m29886d(str), bArr, str2, bArr2);
    }

    /* renamed from: e */
    public static byte[] m28948e(byte[] bArr, byte[] bArr2, String str, byte[] bArr3) {
        return m28976a(bArr, bArr2, "DES", str, bArr3, false);
    }

    /* renamed from: f */
    public static byte[] m28943f(byte[] bArr, byte[] bArr2, String str, byte[] bArr3) {
        return UtilsBridge.m29877f(m28934h(bArr, bArr2, str, bArr3));
    }

    /* renamed from: g */
    public static String m28938g(byte[] bArr, byte[] bArr2, String str, byte[] bArr3) {
        return UtilsBridge.m29915a(m28934h(bArr, bArr2, str, bArr3));
    }

    /* renamed from: h */
    public static byte[] m28934h(byte[] bArr, byte[] bArr2, String str, byte[] bArr3) {
        return m28976a(bArr, bArr2, "DESede", str, bArr3, true);
    }

    /* renamed from: i */
    public static byte[] m28930i(byte[] bArr, byte[] bArr2, String str, byte[] bArr3) {
        return m28927j(UtilsBridge.m29873g(bArr), bArr2, str, bArr3);
    }

    /* renamed from: b */
    public static byte[] m28971b(String str, byte[] bArr, String str2, byte[] bArr2) {
        return m28927j(UtilsBridge.m29886d(str), bArr, str2, bArr2);
    }

    /* renamed from: j */
    public static byte[] m28927j(byte[] bArr, byte[] bArr2, String str, byte[] bArr3) {
        return m28976a(bArr, bArr2, "DESede", str, bArr3, false);
    }

    /* renamed from: k */
    public static byte[] m28924k(byte[] bArr, byte[] bArr2, String str, byte[] bArr3) {
        return UtilsBridge.m29877f(m28918m(bArr, bArr2, str, bArr3));
    }

    /* renamed from: l */
    public static String m28921l(byte[] bArr, byte[] bArr2, String str, byte[] bArr3) {
        return UtilsBridge.m29915a(m28918m(bArr, bArr2, str, bArr3));
    }

    /* renamed from: m */
    public static byte[] m28918m(byte[] bArr, byte[] bArr2, String str, byte[] bArr3) {
        return m28976a(bArr, bArr2, "AES", str, bArr3, true);
    }

    /* renamed from: n */
    public static byte[] m28915n(byte[] bArr, byte[] bArr2, String str, byte[] bArr3) {
        return m28913o(UtilsBridge.m29873g(bArr), bArr2, str, bArr3);
    }

    /* renamed from: c */
    public static byte[] m28964c(String str, byte[] bArr, String str2, byte[] bArr2) {
        return m28913o(UtilsBridge.m29886d(str), bArr, str2, bArr2);
    }

    /* renamed from: o */
    public static byte[] m28913o(byte[] bArr, byte[] bArr2, String str, byte[] bArr3) {
        return m28976a(bArr, bArr2, "AES", str, bArr3, false);
    }

    /* renamed from: a */
    private static byte[] m28976a(byte[] bArr, byte[] bArr2, String str, String str2, byte[] bArr3, boolean z) {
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
    public static byte[] m28979a(byte[] bArr, byte[] bArr2, int i, String str) {
        return UtilsBridge.m29877f(m28961c(bArr, bArr2, i, str));
    }

    /* renamed from: b */
    public static String m28968b(byte[] bArr, byte[] bArr2, int i, String str) {
        return UtilsBridge.m29915a(m28961c(bArr, bArr2, i, str));
    }

    /* renamed from: c */
    public static byte[] m28961c(byte[] bArr, byte[] bArr2, int i, String str) {
        return m28978a(bArr, bArr2, i, str, true);
    }

    /* renamed from: d */
    public static byte[] m28955d(byte[] bArr, byte[] bArr2, int i, String str) {
        return m28949e(UtilsBridge.m29873g(bArr), bArr2, i, str);
    }

    /* renamed from: a */
    public static byte[] m28984a(String str, byte[] bArr, int i, String str2) {
        return m28949e(UtilsBridge.m29886d(str), bArr, i, str2);
    }

    /* renamed from: e */
    public static byte[] m28949e(byte[] bArr, byte[] bArr2, int i, String str) {
        return m28978a(bArr, bArr2, i, str, false);
    }

    /* renamed from: a */
    private static byte[] m28978a(byte[] bArr, byte[] bArr2, int i, String str, boolean z) {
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
            byte[] bArr3 = new byte[i2];
            byte[] bArr4 = new byte[0];
            int i4 = 0;
            for (int i5 = 0; i5 < i3; i5++) {
                System.arraycopy(bArr, i4, bArr3, 0, i2);
                bArr4 = m28914o(bArr4, instance.doFinal(bArr3));
                i4 += i2;
            }
            if (i4 == length) {
                return bArr4;
            }
            int i6 = length - i4;
            byte[] bArr5 = new byte[i6];
            System.arraycopy(bArr, i4, bArr5, 0, i6);
            return m28914o(bArr4, instance.doFinal(bArr5));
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
    public static byte[] m28916n(byte[] bArr, byte[] bArr2) {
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
            byte b = bArr3[i2];
            bArr3[i2] = bArr3[i3];
            bArr3[i3] = b;
        }
        byte[] bArr5 = new byte[bArr.length];
        int i4 = 0;
        for (int i5 = 0; i5 < bArr.length; i5++) {
            i4 = (i4 + 1) & 255;
            i2 = (i2 + bArr3[i4]) & 255;
            byte b2 = bArr3[i2];
            bArr3[i2] = bArr3[i4];
            bArr3[i4] = b2;
            bArr5[i5] = (byte) (bArr3[(bArr3[i4] + bArr3[i2]) & 255] ^ bArr[i5]);
        }
        return bArr5;
    }

    /* renamed from: o */
    private static byte[] m28914o(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = new byte[bArr.length + bArr2.length];
        System.arraycopy(bArr, 0, bArr3, 0, bArr.length);
        System.arraycopy(bArr2, 0, bArr3, bArr.length, bArr2.length);
        return bArr3;
    }
}
