package com.blankj.utilcode.util;

import android.util.Base64;
import com.amazonaws.services.p092s3.internal.Constants;
import com.amazonaws.services.p092s3.internal.crypto.JceEncryptionConstants;
import com.umeng.commonsdk.proguard.C16075n;
import io.fabric.sdk.android.services.common.CommonUtils;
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
/* loaded from: classes2.dex */
public final class C3704u {

    /* renamed from: a */
    private static final char[] f11097a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    private C3704u() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    /* renamed from: a */
    public static String m58216a(String str) {
        return (str == null || str.length() == 0) ? "" : m58212a(str.getBytes());
    }

    /* renamed from: a */
    public static String m58212a(byte[] bArr) {
        return m58142o(m58200b(bArr));
    }

    /* renamed from: b */
    public static byte[] m58200b(byte[] bArr) {
        return m58211a(bArr, "MD2");
    }

    /* renamed from: b */
    public static String m58203b(String str) {
        return (str == null || str.length() == 0) ? "" : m58193c(str.getBytes());
    }

    /* renamed from: a */
    public static String m58215a(String str, String str2) {
        if (str == null && str2 == null) {
            return "";
        }
        if (str2 == null) {
            return m58142o(m58187d(str.getBytes()));
        }
        if (str == null) {
            return m58142o(m58187d(str2.getBytes()));
        }
        return m58142o(m58187d((str + str2).getBytes()));
    }

    /* renamed from: c */
    public static String m58193c(byte[] bArr) {
        return m58142o(m58187d(bArr));
    }

    /* renamed from: a */
    public static String m58210a(byte[] bArr, byte[] bArr2) {
        if (bArr == null && bArr2 == null) {
            return "";
        }
        if (bArr2 == null) {
            return m58142o(m58187d(bArr));
        }
        if (bArr == null) {
            return m58142o(m58187d(bArr2));
        }
        byte[] bArr3 = new byte[bArr.length + bArr2.length];
        System.arraycopy(bArr, 0, bArr3, 0, bArr.length);
        System.arraycopy(bArr2, 0, bArr3, bArr.length, bArr2.length);
        return m58142o(m58187d(bArr3));
    }

    /* renamed from: d */
    public static byte[] m58187d(byte[] bArr) {
        return m58211a(bArr, "MD5");
    }

    /* renamed from: c */
    public static String m58196c(String str) {
        return m58217a(m58155k(str) ? null : new File(str));
    }

    /* renamed from: d */
    public static byte[] m58189d(String str) {
        return m58204b(m58155k(str) ? null : new File(str));
    }

    /* renamed from: a */
    public static String m58217a(File file) {
        return m58142o(m58204b(file));
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x003f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static byte[] m58204b(java.io.File r4) {
        /*
            r0 = 0
            if (r4 != 0) goto L4
            return r0
        L4:
            java.io.FileInputStream r1 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L33 java.io.IOException -> L36 java.security.NoSuchAlgorithmException -> L38
            r1.<init>(r4)     // Catch: java.lang.Throwable -> L33 java.io.IOException -> L36 java.security.NoSuchAlgorithmException -> L38
            java.lang.String r4 = "MD5"
            java.security.MessageDigest r4 = java.security.MessageDigest.getInstance(r4)     // Catch: java.io.IOException -> L2f java.security.NoSuchAlgorithmException -> L31 java.lang.Throwable -> L48
            java.security.DigestInputStream r2 = new java.security.DigestInputStream     // Catch: java.io.IOException -> L2f java.security.NoSuchAlgorithmException -> L31 java.lang.Throwable -> L48
            r2.<init>(r1, r4)     // Catch: java.io.IOException -> L2f java.security.NoSuchAlgorithmException -> L31 java.lang.Throwable -> L48
            r4 = 262144(0x40000, float:3.67342E-40)
            byte[] r4 = new byte[r4]     // Catch: java.io.IOException -> L2f java.security.NoSuchAlgorithmException -> L31 java.lang.Throwable -> L48
        L18:
            int r3 = r2.read(r4)     // Catch: java.io.IOException -> L2f java.security.NoSuchAlgorithmException -> L31 java.lang.Throwable -> L48
            if (r3 > 0) goto L18
            java.security.MessageDigest r4 = r2.getMessageDigest()     // Catch: java.io.IOException -> L2f java.security.NoSuchAlgorithmException -> L31 java.lang.Throwable -> L48
            byte[] r4 = r4.digest()     // Catch: java.io.IOException -> L2f java.security.NoSuchAlgorithmException -> L31 java.lang.Throwable -> L48
            r1.close()     // Catch: java.io.IOException -> L2a
            goto L2e
        L2a:
            r0 = move-exception
            r0.printStackTrace()
        L2e:
            return r4
        L2f:
            r4 = move-exception
            goto L3a
        L31:
            r4 = move-exception
            goto L3a
        L33:
            r4 = move-exception
            r1 = r0
            goto L49
        L36:
            r4 = move-exception
            goto L39
        L38:
            r4 = move-exception
        L39:
            r1 = r0
        L3a:
            r4.printStackTrace()     // Catch: java.lang.Throwable -> L48
            if (r1 == 0) goto L47
            r1.close()     // Catch: java.io.IOException -> L43
            goto L47
        L43:
            r4 = move-exception
            r4.printStackTrace()
        L47:
            return r0
        L48:
            r4 = move-exception
        L49:
            if (r1 == 0) goto L53
            r1.close()     // Catch: java.io.IOException -> L4f
            goto L53
        L4f:
            r0 = move-exception
            r0.printStackTrace()
        L53:
            goto L55
        L54:
            throw r4
        L55:
            goto L54
        */
        throw new UnsupportedOperationException("Method not decompiled: com.blankj.utilcode.util.C3704u.m58204b(java.io.File):byte[]");
    }

    /* renamed from: e */
    public static String m58183e(String str) {
        return (str == null || str.length() == 0) ? "" : m58181e(str.getBytes());
    }

    /* renamed from: e */
    public static String m58181e(byte[] bArr) {
        return m58142o(m58175f(bArr));
    }

    /* renamed from: f */
    public static byte[] m58175f(byte[] bArr) {
        return m58211a(bArr, CommonUtils.f55850a);
    }

    /* renamed from: f */
    public static String m58177f(String str) {
        return (str == null || str.length() == 0) ? "" : m58170g(str.getBytes());
    }

    /* renamed from: g */
    public static String m58170g(byte[] bArr) {
        return m58142o(m58166h(bArr));
    }

    /* renamed from: h */
    public static byte[] m58166h(byte[] bArr) {
        return m58211a(bArr, "SHA224");
    }

    /* renamed from: g */
    public static String m58172g(String str) {
        return (str == null || str.length() == 0) ? "" : m58162i(str.getBytes());
    }

    /* renamed from: i */
    public static String m58162i(byte[] bArr) {
        return m58142o(m58158j(bArr));
    }

    /* renamed from: j */
    public static byte[] m58158j(byte[] bArr) {
        return m58211a(bArr, CommonUtils.f55851b);
    }

    /* renamed from: h */
    public static String m58167h(String str) {
        return (str == null || str.length() == 0) ? "" : m58154k(str.getBytes());
    }

    /* renamed from: k */
    public static String m58154k(byte[] bArr) {
        return m58142o(m58151l(bArr));
    }

    /* renamed from: l */
    public static byte[] m58151l(byte[] bArr) {
        return m58211a(bArr, "SHA-384");
    }

    /* renamed from: i */
    public static String m58163i(String str) {
        return (str == null || str.length() == 0) ? "" : m58148m(str.getBytes());
    }

    /* renamed from: m */
    public static String m58148m(byte[] bArr) {
        return m58142o(m58145n(bArr));
    }

    /* renamed from: n */
    public static byte[] m58145n(byte[] bArr) {
        return m58211a(bArr, "SHA-512");
    }

    /* renamed from: a */
    private static byte[] m58211a(byte[] bArr, String str) {
        if (bArr != null && bArr.length > 0) {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance(str);
                messageDigest.update(bArr);
                return messageDigest.digest();
            } catch (NoSuchAlgorithmException e) {
                e.printStackTrace();
            }
        }
        return null;
    }

    /* renamed from: b */
    public static String m58202b(String str, String str2) {
        return (str == null || str.length() == 0 || str2 == null || str2.length() == 0) ? "" : m58199b(str.getBytes(), str2.getBytes());
    }

    /* renamed from: b */
    public static String m58199b(byte[] bArr, byte[] bArr2) {
        return m58142o(m58192c(bArr, bArr2));
    }

    /* renamed from: c */
    public static byte[] m58192c(byte[] bArr, byte[] bArr2) {
        return m58209a(bArr, bArr2, "HmacMD5");
    }

    /* renamed from: c */
    public static String m58195c(String str, String str2) {
        return (str == null || str.length() == 0 || str2 == null || str2.length() == 0) ? "" : m58186d(str.getBytes(), str2.getBytes());
    }

    /* renamed from: d */
    public static String m58186d(byte[] bArr, byte[] bArr2) {
        return m58142o(m58180e(bArr, bArr2));
    }

    /* renamed from: e */
    public static byte[] m58180e(byte[] bArr, byte[] bArr2) {
        return m58209a(bArr, bArr2, Constants.f8359l);
    }

    /* renamed from: d */
    public static String m58188d(String str, String str2) {
        return (str == null || str.length() == 0 || str2 == null || str2.length() == 0) ? "" : m58174f(str.getBytes(), str2.getBytes());
    }

    /* renamed from: f */
    public static String m58174f(byte[] bArr, byte[] bArr2) {
        return m58142o(m58169g(bArr, bArr2));
    }

    /* renamed from: g */
    public static byte[] m58169g(byte[] bArr, byte[] bArr2) {
        return m58209a(bArr, bArr2, "HmacSHA224");
    }

    /* renamed from: e */
    public static String m58182e(String str, String str2) {
        return (str == null || str.length() == 0 || str2 == null || str2.length() == 0) ? "" : m58165h(str.getBytes(), str2.getBytes());
    }

    /* renamed from: h */
    public static String m58165h(byte[] bArr, byte[] bArr2) {
        return m58142o(m58161i(bArr, bArr2));
    }

    /* renamed from: i */
    public static byte[] m58161i(byte[] bArr, byte[] bArr2) {
        return m58209a(bArr, bArr2, "HmacSHA256");
    }

    /* renamed from: f */
    public static String m58176f(String str, String str2) {
        return (str == null || str.length() == 0 || str2 == null || str2.length() == 0) ? "" : m58157j(str.getBytes(), str2.getBytes());
    }

    /* renamed from: j */
    public static String m58157j(byte[] bArr, byte[] bArr2) {
        return m58142o(m58153k(bArr, bArr2));
    }

    /* renamed from: k */
    public static byte[] m58153k(byte[] bArr, byte[] bArr2) {
        return m58209a(bArr, bArr2, "HmacSHA384");
    }

    /* renamed from: g */
    public static String m58171g(String str, String str2) {
        return (str == null || str.length() == 0 || str2 == null || str2.length() == 0) ? "" : m58150l(str.getBytes(), str2.getBytes());
    }

    /* renamed from: l */
    public static String m58150l(byte[] bArr, byte[] bArr2) {
        return m58142o(m58147m(bArr, bArr2));
    }

    /* renamed from: m */
    public static byte[] m58147m(byte[] bArr, byte[] bArr2) {
        return m58209a(bArr, bArr2, "HmacSHA512");
    }

    /* renamed from: a */
    private static byte[] m58209a(byte[] bArr, byte[] bArr2, String str) {
        if (!(bArr == null || bArr.length == 0 || bArr2 == null || bArr2.length == 0)) {
            try {
                SecretKeySpec secretKeySpec = new SecretKeySpec(bArr2, str);
                Mac mac = Mac.getInstance(str);
                mac.init(secretKeySpec);
                return mac.doFinal(bArr);
            } catch (InvalidKeyException | NoSuchAlgorithmException e) {
                e.printStackTrace();
            }
        }
        return null;
    }

    /* renamed from: a */
    public static byte[] m58207a(byte[] bArr, byte[] bArr2, String str, byte[] bArr3) {
        return m58140p(m58191c(bArr, bArr2, str, bArr3));
    }

    /* renamed from: b */
    public static String m58198b(byte[] bArr, byte[] bArr2, String str, byte[] bArr3) {
        return m58142o(m58191c(bArr, bArr2, str, bArr3));
    }

    /* renamed from: c */
    public static byte[] m58191c(byte[] bArr, byte[] bArr2, String str, byte[] bArr3) {
        return m58208a(bArr, bArr2, "DES", str, bArr3, true);
    }

    /* renamed from: d */
    public static byte[] m58185d(byte[] bArr, byte[] bArr2, String str, byte[] bArr3) {
        return m58179e(m58139q(bArr), bArr2, str, bArr3);
    }

    /* renamed from: a */
    public static byte[] m58214a(String str, byte[] bArr, String str2, byte[] bArr2) {
        return m58179e(m58159j(str), bArr, str2, bArr2);
    }

    /* renamed from: e */
    public static byte[] m58179e(byte[] bArr, byte[] bArr2, String str, byte[] bArr3) {
        return m58208a(bArr, bArr2, "DES", str, bArr3, false);
    }

    /* renamed from: f */
    public static byte[] m58173f(byte[] bArr, byte[] bArr2, String str, byte[] bArr3) {
        return m58140p(m58164h(bArr, bArr2, str, bArr3));
    }

    /* renamed from: g */
    public static String m58168g(byte[] bArr, byte[] bArr2, String str, byte[] bArr3) {
        return m58142o(m58164h(bArr, bArr2, str, bArr3));
    }

    /* renamed from: h */
    public static byte[] m58164h(byte[] bArr, byte[] bArr2, String str, byte[] bArr3) {
        return m58208a(bArr, bArr2, "DESede", str, bArr3, true);
    }

    /* renamed from: i */
    public static byte[] m58160i(byte[] bArr, byte[] bArr2, String str, byte[] bArr3) {
        return m58156j(m58139q(bArr), bArr2, str, bArr3);
    }

    /* renamed from: b */
    public static byte[] m58201b(String str, byte[] bArr, String str2, byte[] bArr2) {
        return m58156j(m58159j(str), bArr, str2, bArr2);
    }

    /* renamed from: j */
    public static byte[] m58156j(byte[] bArr, byte[] bArr2, String str, byte[] bArr3) {
        return m58208a(bArr, bArr2, "DESede", str, bArr3, false);
    }

    /* renamed from: k */
    public static byte[] m58152k(byte[] bArr, byte[] bArr2, String str, byte[] bArr3) {
        return m58140p(m58146m(bArr, bArr2, str, bArr3));
    }

    /* renamed from: l */
    public static String m58149l(byte[] bArr, byte[] bArr2, String str, byte[] bArr3) {
        return m58142o(m58146m(bArr, bArr2, str, bArr3));
    }

    /* renamed from: m */
    public static byte[] m58146m(byte[] bArr, byte[] bArr2, String str, byte[] bArr3) {
        return m58208a(bArr, bArr2, JceEncryptionConstants.f8529a, str, bArr3, true);
    }

    /* renamed from: n */
    public static byte[] m58143n(byte[] bArr, byte[] bArr2, String str, byte[] bArr3) {
        return m58141o(m58139q(bArr), bArr2, str, bArr3);
    }

    /* renamed from: c */
    public static byte[] m58194c(String str, byte[] bArr, String str2, byte[] bArr2) {
        return m58141o(m58159j(str), bArr, str2, bArr2);
    }

    /* renamed from: o */
    public static byte[] m58141o(byte[] bArr, byte[] bArr2, String str, byte[] bArr3) {
        return m58208a(bArr, bArr2, JceEncryptionConstants.f8529a, str, bArr3, false);
    }

    /* renamed from: a */
    private static byte[] m58208a(byte[] bArr, byte[] bArr2, String str, String str2, byte[] bArr3, boolean z) {
        SecretKey secretKey;
        if (!(bArr == null || bArr.length == 0 || bArr2 == null || bArr2.length == 0)) {
            try {
                if ("DES".equals(str)) {
                    secretKey = SecretKeyFactory.getInstance(str).generateSecret(new DESKeySpec(bArr2));
                } else {
                    secretKey = new SecretKeySpec(bArr2, str);
                }
                Cipher cipher = Cipher.getInstance(str2);
                int i = 1;
                if (!(bArr3 == null || bArr3.length == 0)) {
                    IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr3);
                    if (!z) {
                        i = 2;
                    }
                    cipher.init(i, secretKey, ivParameterSpec);
                    return cipher.doFinal(bArr);
                }
                i = 2;
                cipher.init(i, secretKey);
                return cipher.doFinal(bArr);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return null;
    }

    /* renamed from: a */
    public static byte[] m58206a(byte[] bArr, byte[] bArr2, boolean z, String str) {
        return m58140p(m58190c(bArr, bArr2, z, str));
    }

    /* renamed from: b */
    public static String m58197b(byte[] bArr, byte[] bArr2, boolean z, String str) {
        return m58142o(m58190c(bArr, bArr2, z, str));
    }

    /* renamed from: c */
    public static byte[] m58190c(byte[] bArr, byte[] bArr2, boolean z, String str) {
        return m58205a(bArr, bArr2, z, str, true);
    }

    /* renamed from: d */
    public static byte[] m58184d(byte[] bArr, byte[] bArr2, boolean z, String str) {
        return m58178e(m58139q(bArr), bArr2, z, str);
    }

    /* renamed from: a */
    public static byte[] m58213a(String str, byte[] bArr, boolean z, String str2) {
        return m58178e(m58159j(str), bArr, z, str2);
    }

    /* renamed from: e */
    public static byte[] m58178e(byte[] bArr, byte[] bArr2, boolean z, String str) {
        return m58205a(bArr, bArr2, z, str, false);
    }

    /* renamed from: a */
    private static byte[] m58205a(byte[] bArr, byte[] bArr2, boolean z, String str, boolean z2) {
        Key key;
        if (!(bArr == null || bArr.length == 0 || bArr2 == null || bArr2.length == 0)) {
            try {
                if (z) {
                    key = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(bArr2));
                } else {
                    key = KeyFactory.getInstance("RSA").generatePrivate(new PKCS8EncodedKeySpec(bArr2));
                }
                if (key == null) {
                    return null;
                }
                Cipher cipher = Cipher.getInstance(str);
                cipher.init(z2 ? 1 : 2, key);
                int length = bArr.length;
                int i = z2 ? 117 : 128;
                int i2 = length / i;
                if (i2 <= 0) {
                    return cipher.doFinal(bArr);
                }
                byte[] bArr3 = new byte[i];
                byte[] bArr4 = new byte[0];
                int i3 = 0;
                for (int i4 = 0; i4 < i2; i4++) {
                    System.arraycopy(bArr, i3, bArr3, 0, i);
                    bArr4 = m58144n(bArr4, cipher.doFinal(bArr3));
                    i3 += i;
                }
                if (i3 == length) {
                    return bArr4;
                }
                int i5 = length - i3;
                byte[] bArr5 = new byte[i5];
                System.arraycopy(bArr, i3, bArr5, 0, i5);
                return m58144n(bArr4, cipher.doFinal(bArr5));
            } catch (InvalidKeyException e) {
                e.printStackTrace();
            } catch (NoSuchAlgorithmException e2) {
                e2.printStackTrace();
            } catch (InvalidKeySpecException e3) {
                e3.printStackTrace();
            } catch (BadPaddingException e4) {
                e4.printStackTrace();
            } catch (IllegalBlockSizeException e5) {
                e5.printStackTrace();
            } catch (NoSuchPaddingException e6) {
                e6.printStackTrace();
            }
        }
        return null;
    }

    /* renamed from: n */
    private static byte[] m58144n(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = new byte[bArr.length + bArr2.length];
        System.arraycopy(bArr, 0, bArr3, 0, bArr.length);
        System.arraycopy(bArr2, 0, bArr3, bArr.length, bArr2.length);
        return bArr3;
    }

    /* renamed from: o */
    private static String m58142o(byte[] bArr) {
        int length;
        if (bArr == null || (length = bArr.length) <= 0) {
            return "";
        }
        char[] cArr = new char[length << 1];
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = i + 1;
            char[] cArr2 = f11097a;
            cArr[i] = cArr2[(bArr[i2] >> 4) & 15];
            i = i3 + 1;
            cArr[i3] = cArr2[bArr[i2] & C16075n.f50006m];
        }
        return new String(cArr);
    }

    /* renamed from: j */
    private static byte[] m58159j(String str) {
        if (m58155k(str)) {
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
            bArr[i >> 1] = (byte) ((m58218a(charArray[i]) << 4) | m58218a(charArray[i + 1]));
        }
        return bArr;
    }

    /* renamed from: a */
    private static int m58218a(char c) {
        if (c >= '0' && c <= '9') {
            return c - '0';
        }
        if (c >= 'A' && c <= 'F') {
            return (c - 'A') + 10;
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: p */
    private static byte[] m58140p(byte[] bArr) {
        return Base64.encode(bArr, 2);
    }

    /* renamed from: q */
    private static byte[] m58139q(byte[] bArr) {
        return Base64.decode(bArr, 2);
    }

    /* renamed from: k */
    private static boolean m58155k(String str) {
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
