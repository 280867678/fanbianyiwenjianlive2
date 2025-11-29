package cc.shinichi.library.p029b.p034e;

import com.one.cucumber.constants.AbstractC8888a;
import com.one.cucumber.constants.C8899c;
import java.security.MessageDigest;

/* renamed from: cc.shinichi.library.b.e.a */
/* loaded from: classes2.dex */
public class C1035a {

    /* renamed from: a */
    private static final String[] f3050a = {"0", "1", "2", "3", "4", "5", AbstractC8888a.f28876f, "7", AbstractC8888a.f28878h, AbstractC8888a.f28879i, "a", "b", C8899c.C8901b.f28958c, "d", C8899c.C8901b.f28960e, C8899c.C8901b.f28961f};

    /* renamed from: a */
    public static String m70120a(String str) {
        return m70119a(str, "utf-8");
    }

    /* renamed from: a */
    public static String m70119a(String str, String str2) {
        MessageDigest messageDigest;
        try {
            messageDigest = MessageDigest.getInstance("MD5");
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (str2 != null && !"".equals(str2)) {
            str = m70118a(messageDigest.digest(str.getBytes(str2)));
            return str;
        }
        str = m70118a(messageDigest.digest(str.getBytes()));
        return str;
    }

    /* renamed from: a */
    public static String m70118a(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bArr) {
            sb.append(m70121a(b));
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
    public static java.lang.String m70121a(byte r3) {
        /*
            if (r3 >= 0) goto L4
            int r3 = r3 + 256
        L4:
            int r0 = r3 / 16
            int r3 = r3 % 16
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String[] r2 = cc.shinichi.library.p029b.p034e.C1035a.f3050a
            r0 = r2[r0]
            r1.append(r0)
            java.lang.String[] r0 = cc.shinichi.library.p029b.p034e.C1035a.f3050a
            r3 = r0[r3]
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: cc.shinichi.library.p029b.p034e.C1035a.m70121a(byte):java.lang.String");
    }
}
