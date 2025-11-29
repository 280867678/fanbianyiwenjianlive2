package com.p232b;

import java.io.ByteArrayOutputStream;
import java.security.KeyFactory;
import java.security.PrivateKey;
import java.security.spec.PKCS8EncodedKeySpec;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* compiled from: Encrypt.java */
/* renamed from: com.b.ca */
/* loaded from: classes.dex */
public final class C2591ca {

    /* renamed from: a */
    private static final char[] f12743a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* renamed from: b */
    private static final byte[] f12744b = {0, 1, 1, 2, 3, 5, 8, 13, 8, 7, 6, 5, 4, 3, 2, 1};

    /* renamed from: c */
    private static final IvParameterSpec f12745c = new IvParameterSpec(f12744b);

    /* renamed from: a */
    public static String m12269a(String str) {
        if (str != null) {
            try {
                if (str.length() != 0) {
                    String a = m12268a("SHA1", str);
                    return m12268a("MD5", a + str);
                }
            } catch (Throwable th) {
                C2607cm.m12093a(th, "Encrypt", "generatorKey");
            }
        }
        return null;
    }

    /* renamed from: a */
    public static String m12268a(String str, String str2) {
        if (str2 == null) {
            return null;
        }
        try {
            byte[] a = C2647dk.m11769a(str2.getBytes("UTF-8"), str);
            int length = a.length;
            StringBuilder sb = new StringBuilder(length * 2);
            for (int i = 0; i < length; i++) {
                sb.append(f12743a[(a[i] >> 4) & 15]);
                sb.append(f12743a[a[i] & 15]);
            }
            return sb.toString();
        } catch (Throwable th) {
            C2607cm.m12093a(th, "Encrypt", "encode");
            return null;
        }
    }

    /* renamed from: a */
    public static byte[] m12267a(byte[] bArr) {
        int i = 0;
        try {
            byte[] bArr2 = new byte[16];
            byte[] bArr3 = new byte[bArr.length - 16];
            System.arraycopy(bArr, 0, bArr2, 0, 16);
            System.arraycopy(bArr, 16, bArr3, 0, bArr.length - 16);
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArr2, "AES");
            Cipher instance = Cipher.getInstance("AES/CBC/PKCS5Padding");
            instance.init(2, secretKeySpec, new IvParameterSpec(C2653do.m11712d()));
            return instance.doFinal(bArr3);
        } catch (Throwable th) {
            if (bArr != null) {
                i = bArr.length;
            }
            C2607cm.m12093a(th, "Encrypt", "decryptRsponse length = " + i);
            return null;
        }
    }

    /* renamed from: a */
    public static synchronized byte[] m12266a(byte[] bArr, String str) throws Exception {
        byte[] byteArray;
        synchronized (C2591ca.class) {
            PrivateKey generatePrivate = KeyFactory.getInstance("RSA").generatePrivate(new PKCS8EncodedKeySpec(C2643di.m11789b(str)));
            Cipher instance = Cipher.getInstance("RSA/ECB/PKCS1Padding");
            instance.init(1, generatePrivate);
            int length = bArr.length;
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            int i = 0;
            int i2 = 0;
            while (true) {
                int i3 = length - i;
                if (i3 > 0) {
                    byte[] doFinal = i3 > 245 ? instance.doFinal(bArr, i, 245) : instance.doFinal(bArr, i, i3);
                    byteArrayOutputStream.write(doFinal, 0, doFinal.length);
                    i2++;
                    i = i2 * 245;
                } else {
                    byteArray = byteArrayOutputStream.toByteArray();
                    byteArrayOutputStream.close();
                }
            }
        }
        return byteArray;
    }

    /* renamed from: a */
    public static byte[] m12265a(byte[] bArr, byte[] bArr2) throws Exception {
        Cipher instance = Cipher.getInstance("AES/CBC/PKCS5Padding");
        instance.init(2, new SecretKeySpec(bArr, "AES"), f12745c);
        return instance.doFinal(bArr2);
    }

    /* renamed from: b */
    private static SecretKeySpec m12264b(String str) {
        byte[] bArr;
        if (str == null) {
            str = "";
        }
        StringBuffer stringBuffer = new StringBuffer(16);
        while (true) {
            stringBuffer.append(str);
            if (stringBuffer.length() >= 16) {
                break;
            }
            str = "0";
        }
        if (stringBuffer.length() > 16) {
            stringBuffer.setLength(16);
        }
        try {
            bArr = stringBuffer.toString().getBytes("UTF-8");
        } catch (Throwable th) {
            C2607cm.m12093a(th, "Encrypt", "createKey");
            bArr = null;
        }
        return new SecretKeySpec(bArr, "AES");
    }

    /* renamed from: b */
    public static synchronized byte[] m12263b(byte[] bArr, String str) throws Exception {
        byte[] byteArray;
        synchronized (C2591ca.class) {
            PrivateKey generatePrivate = KeyFactory.getInstance("RSA").generatePrivate(new PKCS8EncodedKeySpec(C2643di.m11789b(str)));
            Cipher instance = Cipher.getInstance("RSA/ECB/PKCS1Padding");
            instance.init(2, generatePrivate);
            int length = bArr.length;
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            int i = 0;
            int i2 = 0;
            while (true) {
                int i3 = length - i;
                if (i3 > 0) {
                    byte[] doFinal = i3 > 256 ? instance.doFinal(bArr, i, 256) : instance.doFinal(bArr, i, i3);
                    byteArrayOutputStream.write(doFinal, 0, doFinal.length);
                    i2++;
                    i = i2 * 256;
                } else {
                    byteArray = byteArrayOutputStream.toByteArray();
                    byteArrayOutputStream.close();
                }
            }
        }
        return byteArray;
    }

    /* renamed from: c */
    public static byte[] m12262c(byte[] bArr, String str) {
        try {
            SecretKeySpec b = m12264b(str);
            IvParameterSpec ivParameterSpec = new IvParameterSpec(C2653do.m11712d());
            Cipher instance = Cipher.getInstance("AES/CBC/PKCS5Padding");
            instance.init(1, b, ivParameterSpec);
            return instance.doFinal(bArr);
        } catch (Throwable th) {
            C2607cm.m12093a(th, "Encrypt", "aesEncrypt");
            return null;
        }
    }

    /* renamed from: d */
    public static byte[] m12261d(byte[] bArr, String str) {
        try {
            SecretKeySpec b = m12264b(str);
            IvParameterSpec ivParameterSpec = new IvParameterSpec(C2653do.m11712d());
            Cipher instance = Cipher.getInstance("AES/CBC/PKCS5Padding");
            instance.init(2, b, ivParameterSpec);
            return instance.doFinal(bArr);
        } catch (Throwable th) {
            C2607cm.m12093a(th, "Encrypt", "aesDecrypt");
            return null;
        }
    }
}
