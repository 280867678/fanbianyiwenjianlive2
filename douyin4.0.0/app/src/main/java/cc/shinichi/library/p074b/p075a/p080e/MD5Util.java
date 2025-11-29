package cc.shinichi.library.p074b.p075a.p080e;

import com.niming.weipa.model.PayType;
import java.security.MessageDigest;

/* renamed from: cc.shinichi.library.b.a.e.a */
/* loaded from: classes.dex */
public class MD5Util {

    /* renamed from: a */
    private static final String[] f10142a = {"0", "1", "2", "3", PayType.TYPE_YUER, PayType.TYPE_DAICONG, "6", "7", "8", "9", "a", "b", "c", "d", "e", "f"};

    /* renamed from: a */
    public static String m34070a(String str) {
        return m34069a(str, "utf-8");
    }

    /* renamed from: a */
    public static String m34069a(String str, String str2) {
        MessageDigest instance;
        try {
            instance = MessageDigest.getInstance("MD5");
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (str2 != null && !"".equals(str2)) {
            str = m34068a(instance.digest(str.getBytes(str2)));
            return str;
        }
        str = m34068a(instance.digest(str.getBytes()));
        return str;
    }

    /* renamed from: a */
    public static String m34068a(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bArr) {
            sb.append(m34071a(b));
        }
        return sb.toString();
    }

    /* JADX WARN: Code restructure failed: missing block: B:0:?, code lost:
        r3 = r3;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String m34071a(byte r3) {
        /*
            if (r3 >= 0) goto L_0x0004
            int r3 = r3 + 256
        L_0x0004:
            int r0 = r3 / 16
            int r3 = r3 % 16
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String[] r2 = cc.shinichi.library.p074b.p075a.p080e.MD5Util.f10142a
            r0 = r2[r0]
            r1.append(r0)
            java.lang.String[] r0 = cc.shinichi.library.p074b.p075a.p080e.MD5Util.f10142a
            r3 = r0[r3]
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: cc.shinichi.library.p074b.p075a.p080e.MD5Util.m34071a(byte):java.lang.String");
    }
}
