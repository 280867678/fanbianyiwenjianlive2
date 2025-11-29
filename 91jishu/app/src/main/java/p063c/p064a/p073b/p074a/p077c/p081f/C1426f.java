package p063c.p064a.p073b.p074a.p077c.p081f;

import com.umeng.analytics.pro.C6537cb;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* renamed from: c.a.b.a.c.f.f */
/* loaded from: classes.dex */
public class C1426f {

    /* renamed from: a */
    public static char[] f6617a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* renamed from: a */
    public static byte[] m20724a(byte[] bArr) {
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
    public static String m20723b(byte[] bArr) {
        byte[] m20724a = m20724a(bArr);
        return m20724a != null ? m20722c(m20724a) : "0000000000000000";
    }

    /* renamed from: c */
    public static String m20722c(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (int i = 0; i < bArr.length; i++) {
            sb.append(f6617a[(bArr[i] & 240) >>> 4]);
            sb.append(f6617a[bArr[i] & C6537cb.f26430m]);
        }
        return sb.toString();
    }
}
