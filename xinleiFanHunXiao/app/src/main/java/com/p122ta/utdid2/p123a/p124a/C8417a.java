package com.p122ta.utdid2.p123a.p124a;

import com.amazonaws.services.p025s3.internal.crypto.JceEncryptionConstants;
import com.facebook.stetho.dumpapp.Framer;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import okio.Utf8;
import org.apache.commons.compress.archivers.tar.TarConstants;

/* renamed from: com.ta.utdid2.a.a.a */
/* loaded from: classes12.dex */
public class C8417a {
    /* renamed from: a */
    public static String m1304a(String str) {
        byte[] bArr;
        try {
            bArr = m1300a(m1305a(), str.getBytes());
        } catch (Exception unused) {
            bArr = null;
        }
        if (bArr != null) {
            return m1301a(bArr);
        }
        return null;
    }

    /* renamed from: b */
    public static String m1298b(String str) {
        try {
            return new String(m1297b(m1305a(), m1303a(str)));
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: a */
    private static byte[] m1305a() throws Exception {
        return C8425f.m1286a(new byte[]{Framer.ENTER_FRAME_PREFIX, TarConstants.LF_GNUTYPE_SPARSE, -50, -89, -84, -114, 80, 99, 10, Utf8.REPLACEMENT_BYTE, 22, -65, -11, 30, 101, -118});
    }

    /* renamed from: a */
    private static byte[] m1300a(byte[] bArr, byte[] bArr2) throws Exception {
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, JceEncryptionConstants.SYMMETRIC_KEY_ALGORITHM);
        Cipher cipher = Cipher.getInstance(JceEncryptionConstants.SYMMETRIC_CIPHER_METHOD);
        cipher.init(1, secretKeySpec, new IvParameterSpec(m1299b()));
        return cipher.doFinal(bArr2);
    }

    /* renamed from: b */
    private static byte[] m1297b(byte[] bArr, byte[] bArr2) throws Exception {
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, JceEncryptionConstants.SYMMETRIC_KEY_ALGORITHM);
        Cipher cipher = Cipher.getInstance(JceEncryptionConstants.SYMMETRIC_CIPHER_METHOD);
        cipher.init(2, secretKeySpec, new IvParameterSpec(m1299b()));
        return cipher.doFinal(bArr2);
    }

    /* renamed from: a */
    private static byte[] m1303a(String str) {
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            bArr[i] = Integer.valueOf(str.substring(i2, i2 + 2), 16).byteValue();
        }
        return bArr;
    }

    /* renamed from: a */
    private static String m1301a(byte[] bArr) {
        if (bArr == null) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer(bArr.length * 2);
        for (byte b : bArr) {
            m1302a(stringBuffer, b);
        }
        return stringBuffer.toString();
    }

    /* renamed from: a */
    private static void m1302a(StringBuffer stringBuffer, byte b) {
        stringBuffer.append("0123456789ABCDEF".charAt((b >> 4) & 15));
        stringBuffer.append("0123456789ABCDEF".charAt(b & 15));
    }

    /* renamed from: b */
    private static byte[] m1299b() {
        try {
            byte[] decode = C8418b.decode("IUQSvE6r1TfFPdPEjfklLw==".getBytes("UTF-8"), 2);
            if (decode != null) {
                return C8425f.m1286a(decode);
            }
        } catch (Exception unused) {
        }
        return new byte[16];
    }
}
