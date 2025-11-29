package com.p122ta.utdid2.p123a.p124a;

import com.amazonaws.services.p025s3.internal.crypto.JceEncryptionConstants;
import com.facebook.stetho.dumpapp.Framer;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import okio.Utf8;
import org.apache.commons.compress.archivers.tar.TarConstants;

/* renamed from: com.ta.utdid2.a.a.a */
/* loaded from: classes9.dex */
public class C8423a {
    /* renamed from: a */
    public static String m1177a(String str) {
        byte[] bArr;
        try {
            bArr = m1173a(m1178a(), str.getBytes());
        } catch (Exception unused) {
            bArr = null;
        }
        if (bArr != null) {
            return m1174a(bArr);
        }
        return null;
    }

    /* renamed from: b */
    public static String m1171b(String str) {
        try {
            return new String(m1170b(m1178a(), m1176a(str)));
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: a */
    private static byte[] m1178a() throws Exception {
        return C8431f.m1159a(new byte[]{Framer.ENTER_FRAME_PREFIX, TarConstants.LF_GNUTYPE_SPARSE, -50, -89, -84, -114, 80, 99, 10, Utf8.REPLACEMENT_BYTE, 22, -65, -11, 30, 101, -118});
    }

    /* renamed from: a */
    private static byte[] m1173a(byte[] bArr, byte[] bArr2) throws Exception {
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, JceEncryptionConstants.SYMMETRIC_KEY_ALGORITHM);
        Cipher instance = Cipher.getInstance(JceEncryptionConstants.SYMMETRIC_CIPHER_METHOD);
        instance.init(1, secretKeySpec, new IvParameterSpec(m1172b()));
        return instance.doFinal(bArr2);
    }

    /* renamed from: b */
    private static byte[] m1170b(byte[] bArr, byte[] bArr2) throws Exception {
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, JceEncryptionConstants.SYMMETRIC_KEY_ALGORITHM);
        Cipher instance = Cipher.getInstance(JceEncryptionConstants.SYMMETRIC_CIPHER_METHOD);
        instance.init(2, secretKeySpec, new IvParameterSpec(m1172b()));
        return instance.doFinal(bArr2);
    }

    /* renamed from: a */
    private static byte[] m1176a(String str) {
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            bArr[i] = Integer.valueOf(str.substring(i2, i2 + 2), 16).byteValue();
        }
        return bArr;
    }

    /* renamed from: a */
    private static String m1174a(byte[] bArr) {
        if (bArr == null) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer(bArr.length * 2);
        for (byte b : bArr) {
            m1175a(stringBuffer, b);
        }
        return stringBuffer.toString();
    }

    /* renamed from: a */
    private static void m1175a(StringBuffer stringBuffer, byte b) {
        stringBuffer.append("0123456789ABCDEF".charAt((b >> 4) & 15));
        stringBuffer.append("0123456789ABCDEF".charAt(b & 15));
    }

    /* renamed from: b */
    private static byte[] m1172b() {
        try {
            byte[] decode = C8424b.decode("IUQSvE6r1TfFPdPEjfklLw==".getBytes("UTF-8"), 2);
            if (decode != null) {
                return C8431f.m1159a(decode);
            }
        } catch (Exception unused) {
        }
        return new byte[16];
    }
}
