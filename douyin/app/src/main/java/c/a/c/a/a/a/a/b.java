package c.a.c.a.a.a.a;

import java.security.MessageDigest;

/* loaded from: classes.dex */
public final class b {
    public static String a(String str) {
        try {
            if (c.a.c.a.a.a.b.a(str)) {
                return null;
            }
            MessageDigest instance = MessageDigest.getInstance("SHA-1");
            instance.update(str.getBytes("UTF-8"));
            byte[] digest = instance.digest();
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < digest.length; i++) {
                sb.append(String.format("%02x", Byte.valueOf(digest[i])));
            }
            return sb.toString();
        } catch (Exception unused) {
            return null;
        }
    }
}
