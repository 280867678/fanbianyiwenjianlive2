package p063c.p254o.p261b.p262a.p263a;

import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import p063c.p254o.p255a.p260f.C3202g;

/* renamed from: c.o.b.a.a.a */
/* loaded from: classes.dex */
public class C3206a {
    /* renamed from: a */
    private static byte[] m14815a() {
        return C3202g.m14826c(new byte[]{33, 83, -50, -89, -84, -114, 80, 99, 10, 63, 22, -65, -11, 30, 101, -118});
    }

    /* renamed from: b */
    private static byte[] m14814b(String str) {
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            bArr[i] = Integer.valueOf(str.substring(i2, i2 + 2), 16).byteValue();
        }
        return bArr;
    }

    /* renamed from: c */
    private static byte[] m14813c() {
        try {
            byte[] m14809b = C3207b.m14809b("IUQSvE6r1TfFPdPEjfklLw==".getBytes("UTF-8"), 2);
            if (m14809b != null) {
                return C3202g.m14826c(m14809b);
            }
        } catch (Exception unused) {
        }
        return new byte[16];
    }

    /* renamed from: d */
    private static byte[] m14812d(byte[] bArr, byte[] bArr2) {
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(2, secretKeySpec, new IvParameterSpec(m14813c()));
        return cipher.doFinal(bArr2);
    }

    /* renamed from: e */
    public static String m14811e(String str) {
        try {
            return new String(m14812d(m14815a(), m14814b(str)));
        } catch (Exception unused) {
            return null;
        }
    }
}
