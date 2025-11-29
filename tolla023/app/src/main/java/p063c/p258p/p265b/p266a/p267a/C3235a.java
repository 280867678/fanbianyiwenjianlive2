package p063c.p258p.p265b.p266a.p267a;

import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import p063c.p258p.p259a.p264f.C3231g;

/* renamed from: c.p.b.a.a.a */
/* loaded from: classes.dex */
public class C3235a {
    /* renamed from: a */
    private static byte[] m15802a() {
        return C3231g.m15813c(new byte[]{33, 83, -50, -89, -84, -114, 80, 99, 10, 63, 22, -65, -11, 30, 101, -118});
    }

    /* renamed from: b */
    private static byte[] m15801b(String str) {
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            bArr[i] = Integer.valueOf(str.substring(i2, i2 + 2), 16).byteValue();
        }
        return bArr;
    }

    /* renamed from: c */
    private static byte[] m15800c() {
        try {
            byte[] m15796b = C3236b.m15796b("IUQSvE6r1TfFPdPEjfklLw==".getBytes("UTF-8"), 2);
            if (m15796b != null) {
                return C3231g.m15813c(m15796b);
            }
        } catch (Exception unused) {
        }
        return new byte[16];
    }

    /* renamed from: d */
    private static byte[] m15799d(byte[] bArr, byte[] bArr2) {
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(2, secretKeySpec, new IvParameterSpec(m15800c()));
        return cipher.doFinal(bArr2);
    }

    /* renamed from: e */
    public static String m15798e(String str) {
        try {
            return new String(m15799d(m15802a(), m15801b(str)));
        } catch (Exception unused) {
            return null;
        }
    }
}
