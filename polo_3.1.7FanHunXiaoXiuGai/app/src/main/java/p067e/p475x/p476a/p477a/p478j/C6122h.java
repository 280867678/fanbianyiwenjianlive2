package p067e.p475x.p476a.p477a.p478j;

import android.util.Base64;
import java.security.SecureRandom;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

/* renamed from: e.x.a.a.j.h */
/* loaded from: classes2.dex */
public class C6122h {
    /* renamed from: a */
    public static byte[] m771a(String str, String str2) {
        return m770a(str, str2.getBytes());
    }

    /* renamed from: b */
    public static byte[] m768b(String str, byte[] bArr) {
        try {
            new SecureRandom();
            SecretKey generateSecret = SecretKeyFactory.getInstance("DES").generateSecret(new DESKeySpec(str.getBytes()));
            Cipher instance = Cipher.getInstance("DES/CBC/PKCS5Padding");
            instance.init(2, generateSecret, new IvParameterSpec(str.getBytes()));
            return instance.doFinal(bArr);
        } catch (Exception e) {
            throw new Exception(e);
        }
    }

    /* renamed from: a */
    public static byte[] m770a(String str, byte[] bArr) {
        try {
            SecretKey generateSecret = SecretKeyFactory.getInstance("DES").generateSecret(new DESKeySpec(str.getBytes()));
            Cipher instance = Cipher.getInstance("DES/CBC/PKCS5Padding");
            instance.init(1, generateSecret, new IvParameterSpec(str.getBytes()));
            return instance.doFinal(bArr);
        } catch (Exception e) {
            throw new Exception(e);
        }
    }

    /* renamed from: b */
    public static String m769b(String str, String str2) {
        try {
            return new String(m768b(str, Base64.decode(str2.getBytes(), 0)));
        } catch (Exception unused) {
            return "";
        }
    }
}
