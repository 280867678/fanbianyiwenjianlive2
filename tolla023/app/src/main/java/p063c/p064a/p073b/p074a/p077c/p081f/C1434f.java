package p063c.p064a.p073b.p074a.p077c.p081f;

import com.umeng.analytics.pro.C6879cb;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* renamed from: c.a.b.a.c.f.f */
/* loaded from: classes.dex */
public class C1434f {

    /* renamed from: a */
    public static char[] f6604a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* renamed from: a */
    public static byte[] m21769a(byte[] bArr) {
        if (bArr != null) {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                messageDigest.update(bArr);
                return messageDigest.digest();
            } catch (NoSuchAlgorithmException e) {
                e.printStackTrace();
                return null;
            }
        }
        return null;
    }

    /* renamed from: b */
    public static String m21768b(byte[] bArr) {
        byte[] m21769a = m21769a(bArr);
        return m21769a != null ? m21767c(m21769a) : "0000000000000000";
    }

    /* renamed from: c */
    public static String m21767c(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (int i = 0; i < bArr.length; i++) {
            sb.append(f6604a[(bArr[i] & 240) >>> 4]);
            sb.append(f6604a[bArr[i] & C6879cb.f27188m]);
        }
        return sb.toString();
    }
}
