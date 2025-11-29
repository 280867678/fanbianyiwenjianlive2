package p067e.p475x.p476a.p477a.p478j;

import java.security.MessageDigest;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: e.x.a.a.j.p */
/* loaded from: classes2.dex */
public class C6131p {
    static {
        new AtomicLong(1L);
    }

    /* renamed from: a */
    public static String m738a(String str) {
        StringBuilder sb = new StringBuilder();
        try {
            MessageDigest instance = MessageDigest.getInstance("SHA-1");
            byte[] bytes = str.getBytes("UTF-8");
            instance.update(bytes, 0, bytes.length);
            byte[] digest = instance.digest();
            int length = digest.length;
            for (int i = 0; i < length; i++) {
                sb.append(String.format("%02X", Byte.valueOf(digest[i])));
            }
            return sb.toString().toLowerCase();
        } catch (Exception unused) {
            return "";
        }
    }
}
