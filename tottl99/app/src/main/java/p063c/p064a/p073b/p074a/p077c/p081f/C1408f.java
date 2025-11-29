package p063c.p064a.p073b.p074a.p077c.p081f;

import com.umeng.analytics.pro.C6510cb;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* renamed from: c.a.b.a.c.f.f */
/* loaded from: classes.dex */
public class C1408f {

    /* renamed from: a */
    public static char[] f6611a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* renamed from: a */
    public static byte[] m7310a(byte[] bArr) {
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
    public static String m7311b(byte[] bArr) {
        byte[] m7310a = m7310a(bArr);
        return m7310a != null ? m7312c(m7310a) : "0000000000000000";
    }

    /* renamed from: c */
    public static String m7312c(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (int i = 0; i < bArr.length; i++) {
            sb.append(f6611a[(bArr[i] & 240) >>> 4]);
            sb.append(f6611a[bArr[i] & C6510cb.f24269m]);
        }
        return sb.toString();
    }
}
