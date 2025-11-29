package cc.shinichi.library.b.a.e;

import com.niming.weipa.model.PayType;
import java.security.MessageDigest;

/* compiled from: MD5Util.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private static final String[] f2850a = {"0", "1", "2", "3", PayType.TYPE_YUER, PayType.TYPE_DAICONG, "6", "7", "8", "9", "a", "b", "c", "d", "e", "f"};

    public static String a(String str) {
        return a(str, "utf-8");
    }

    public static String a(String str, String str2) {
        MessageDigest instance;
        try {
            instance = MessageDigest.getInstance("MD5");
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (str2 != null && !"".equals(str2)) {
            str = a(instance.digest(str.getBytes(str2)));
            return str;
        }
        str = a(instance.digest(str.getBytes()));
        return str;
    }

    public static String a(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        for (byte b2 : bArr) {
            sb.append(a(b2));
        }
        return sb.toString();
    }

    /* JADX WARN: Code restructure failed: missing block: B:0:?, code lost:
        r3 = r3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String a(byte r3) {
        /*
            if (r3 >= 0) goto L_0x0004
            int r3 = r3 + 256
        L_0x0004:
            int r0 = r3 / 16
            int r3 = r3 % 16
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String[] r2 = cc.shinichi.library.b.a.e.a.f2850a
            r0 = r2[r0]
            r1.append(r0)
            java.lang.String[] r0 = cc.shinichi.library.b.a.e.a.f2850a
            r3 = r0[r3]
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: cc.shinichi.library.b.a.e.a.a(byte):java.lang.String");
    }
}
