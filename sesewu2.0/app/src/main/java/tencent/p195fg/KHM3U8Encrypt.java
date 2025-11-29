package tencent.p195fg;

import com.umeng.commonsdk.proguard.TType;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* renamed from: tencent.fg.b */
/* loaded from: classes.dex */
public class KHM3U8Encrypt {

    /* renamed from: a */
    public static final char[] f9278a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* renamed from: b */
    public static final char[] f9279b = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* renamed from: c */
    public static MessageDigest f9280c;

    static {
        try {
            f9280c = MessageDigest.getInstance("MD5");
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    public static byte[] m8567a(byte[]... bArr) {
        for (byte[] bArr2 : bArr) {
            if (bArr2 != null) {
                f9280c.update(bArr2);
            }
        }
        return f9280c.digest();
    }

    /* renamed from: b */
    public static String m8566b(String str) {
        byte[] bArr;
        Charset charset = StandardCharsets.UTF_8;
        if (str == null) {
            bArr = null;
        } else if (charset == null) {
            bArr = str.getBytes();
        } else {
            bArr = str.getBytes(charset);
        }
        byte[] a = m8567a(null, bArr);
        f9280c.reset();
        char[] cArr = f9278a;
        int length = a.length;
        char[] cArr2 = new char[length << 1];
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = i + 1;
            cArr2[i] = cArr[(a[i2] & 240) >>> 4];
            i = i3 + 1;
            cArr2[i3] = cArr[a[i2] & TType.f4285m];
        }
        return new String(cArr2);
    }
}
