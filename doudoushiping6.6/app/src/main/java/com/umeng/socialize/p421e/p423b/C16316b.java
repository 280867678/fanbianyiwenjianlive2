package com.umeng.socialize.p421e.p423b;

import com.one.cucumber.constants.C8899c;
import com.umeng.commonsdk.proguard.C16075n;
import java.security.MessageDigest;

/* renamed from: com.umeng.socialize.e.b.b */
/* loaded from: classes5.dex */
public class C16316b {

    /* renamed from: a */
    private static final char[] f50934a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* renamed from: a */
    public static String m23250a(String str) {
        try {
            return m23249a(str.getBytes());
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public static String m23249a(byte[] bArr) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(bArr);
            byte[] digest = messageDigest.digest();
            char[] cArr = new char[32];
            int i = 0;
            for (int i2 = 0; i2 < 16; i2++) {
                byte b = digest[i2];
                int i3 = i + 1;
                cArr[i] = f50934a[(b >>> 4) & 15];
                i = i3 + 1;
                cArr[i3] = f50934a[b & C16075n.f50006m];
            }
            return new String(cArr);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public static void m23248a(String[] strArr) {
        System.out.println(m23250a(C8899c.C8901b.f28958c));
    }
}
