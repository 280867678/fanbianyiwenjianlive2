package com.p100ta.utdid2.p101a.p102a;

import com.bumptech.glide.load.Key;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: com.ta.utdid2.a.a.a */
public class C4539a {
    /* renamed from: a */
    public static String m2183a(String str) {
        byte[] bArr;
        try {
            bArr = m2188a(m2186a(), str.getBytes());
        } catch (Exception unused) {
            bArr = null;
        }
        if (bArr != null) {
            return m2184a(bArr);
        }
        return null;
    }

    /* renamed from: b */
    public static String m2189b(String str) {
        try {
            return new String(m2191b(m2186a(), m2187a(str)));
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: a */
    private static byte[] m2186a() throws Exception {
        return C4547f.m2202a(new byte[]{33, 83, -50, -89, -84, -114, 80, 99, 10, 63, 22, -65, -11, 30, 101, -118});
    }

    /* renamed from: a */
    private static byte[] m2188a(byte[] bArr, byte[] bArr2) throws Exception {
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
        Cipher instance = Cipher.getInstance("AES/CBC/PKCS5Padding");
        instance.init(1, secretKeySpec, new IvParameterSpec(m2190b()));
        return instance.doFinal(bArr2);
    }

    /* renamed from: b */
    private static byte[] m2191b(byte[] bArr, byte[] bArr2) throws Exception {
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
        Cipher instance = Cipher.getInstance("AES/CBC/PKCS5Padding");
        instance.init(2, secretKeySpec, new IvParameterSpec(m2190b()));
        return instance.doFinal(bArr2);
    }

    /* renamed from: a */
    private static byte[] m2187a(String str) {
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            bArr[i] = Integer.valueOf(str.substring(i2, i2 + 2), 16).byteValue();
        }
        return bArr;
    }

    /* renamed from: a */
    private static String m2184a(byte[] bArr) {
        if (bArr == null) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer(bArr.length * 2);
        for (byte b : bArr) {
            m2185a(stringBuffer, b);
        }
        return stringBuffer.toString();
    }

    /* renamed from: a */
    private static void m2185a(StringBuffer stringBuffer, byte b) {
        stringBuffer.append("0123456789ABCDEF".charAt((b >> 4) & 15));
        stringBuffer.append("0123456789ABCDEF".charAt(b & 15));
    }

    /* renamed from: b */
    private static byte[] m2190b() {
        try {
            byte[] decode = C4540b.decode("IUQSvE6r1TfFPdPEjfklLw==".getBytes(Key.STRING_CHARSET_NAME), 2);
            if (decode != null) {
                return C4547f.m2202a(decode);
            }
        } catch (Exception unused) {
        }
        return new byte[16];
    }
}
