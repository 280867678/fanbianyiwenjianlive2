package com.p373ta.utdid2.p374a.p375a;

import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: com.ta.utdid2.a.a.a */
/* loaded from: classes2.dex */
public class C4702a {
    /* renamed from: a */
    public static String m8322a(String str) {
        byte[] bArr;
        try {
            bArr = m8318a(m8323a(), str.getBytes());
        } catch (Exception unused) {
            bArr = null;
        }
        if (bArr != null) {
            return m8319a(bArr);
        }
        return null;
    }

    /* renamed from: b */
    public static String m8316b(String str) {
        try {
            return new String(m8315b(m8323a(), m8321a(str)));
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: a */
    public static byte[] m8323a() throws Exception {
        return C4710f.m8304a(new byte[]{33, 83, -50, -89, -84, -114, 80, 99, 10, 63, 22, -65, -11, 30, 101, -118});
    }

    /* renamed from: b */
    public static byte[] m8315b(byte[] bArr, byte[] bArr2) throws Exception {
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(2, secretKeySpec, new IvParameterSpec(m8317b()));
        return cipher.doFinal(bArr2);
    }

    /* renamed from: a */
    public static byte[] m8318a(byte[] bArr, byte[] bArr2) throws Exception {
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(1, secretKeySpec, new IvParameterSpec(m8317b()));
        return cipher.doFinal(bArr2);
    }

    /* renamed from: b */
    public static byte[] m8317b() {
        try {
            byte[] decode = C4703b.decode("IUQSvE6r1TfFPdPEjfklLw==".getBytes("UTF-8"), 2);
            if (decode != null) {
                return C4710f.m8304a(decode);
            }
        } catch (Exception unused) {
        }
        return new byte[16];
    }

    /* renamed from: a */
    public static byte[] m8321a(String str) {
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            bArr[i] = Integer.valueOf(str.substring(i2, i2 + 2), 16).byteValue();
        }
        return bArr;
    }

    /* renamed from: a */
    public static String m8319a(byte[] bArr) {
        if (bArr == null) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer(bArr.length * 2);
        for (byte b : bArr) {
            m8320a(stringBuffer, b);
        }
        return stringBuffer.toString();
    }

    /* renamed from: a */
    public static void m8320a(StringBuffer stringBuffer, byte b) {
        stringBuffer.append("0123456789ABCDEF".charAt((b >> 4) & 15));
        stringBuffer.append("0123456789ABCDEF".charAt(b & 15));
    }
}
