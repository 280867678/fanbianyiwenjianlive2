package com.p339ta.utdid2.p340a.p341a;

import com.amazonaws.services.p092s3.internal.crypto.JceEncryptionConstants;
import com.fasterxml.jackson.core.p165d.C4782a;
import com.one.cucumber.entity.event.WatchPreEvent;
import com.umeng.commonsdk.proguard.C16075n;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: com.ta.utdid2.a.a.a */
/* loaded from: classes5.dex */
public class C12076a {
    /* renamed from: a */
    public static String m31474a(String str) {
        byte[] bArr;
        try {
            bArr = m31470a(m31475a(), str.getBytes());
        } catch (Exception unused) {
            bArr = null;
        }
        if (bArr != null) {
            return m31471a(bArr);
        }
        return null;
    }

    /* renamed from: b */
    public static String m31468b(String str) {
        try {
            return new String(m31467b(m31475a(), m31473a(str)));
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: a */
    private static byte[] m31475a() throws Exception {
        return C12084f.m31456a(new byte[]{33, 83, -50, -89, -84, -114, 80, 99, 10, 63, 22, C4782a.f14069c, -11, WatchPreEvent.CHIOCE, 101, -118});
    }

    /* renamed from: a */
    private static byte[] m31470a(byte[] bArr, byte[] bArr2) throws Exception {
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, JceEncryptionConstants.f8529a);
        Cipher cipher = Cipher.getInstance(JceEncryptionConstants.f8530b);
        cipher.init(1, secretKeySpec, new IvParameterSpec(m31469b()));
        return cipher.doFinal(bArr2);
    }

    /* renamed from: b */
    private static byte[] m31467b(byte[] bArr, byte[] bArr2) throws Exception {
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, JceEncryptionConstants.f8529a);
        Cipher cipher = Cipher.getInstance(JceEncryptionConstants.f8530b);
        cipher.init(2, secretKeySpec, new IvParameterSpec(m31469b()));
        return cipher.doFinal(bArr2);
    }

    /* renamed from: a */
    private static byte[] m31473a(String str) {
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            bArr[i] = Integer.valueOf(str.substring(i2, i2 + 2), 16).byteValue();
        }
        return bArr;
    }

    /* renamed from: a */
    private static String m31471a(byte[] bArr) {
        if (bArr == null) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer(bArr.length * 2);
        for (byte b : bArr) {
            m31472a(stringBuffer, b);
        }
        return stringBuffer.toString();
    }

    /* renamed from: a */
    private static void m31472a(StringBuffer stringBuffer, byte b) {
        stringBuffer.append("0123456789ABCDEF".charAt((b >> 4) & 15));
        stringBuffer.append("0123456789ABCDEF".charAt(b & C16075n.f50006m));
    }

    /* renamed from: b */
    private static byte[] m31469b() {
        try {
            byte[] decode = C12077b.decode("IUQSvE6r1TfFPdPEjfklLw==".getBytes("UTF-8"), 2);
            if (decode != null) {
                return C12084f.m31456a(decode);
            }
        } catch (Exception unused) {
        }
        return new byte[16];
    }
}
