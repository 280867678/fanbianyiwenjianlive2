package ren.yale.android.cachewebviewlib.p330b;

import java.security.MessageDigest;

/* renamed from: ren.yale.android.cachewebviewlib.b.c */
/* loaded from: classes2.dex */
public class MD5Utils {
    /* renamed from: a */
    public static String m561a(String str) {
        return m560a(str, true);
    }

    /* renamed from: a */
    public static String m560a(String str, boolean z) {
        try {
            return m559a(MessageDigest.getInstance("MD5").digest(str.getBytes()), z);
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    /* renamed from: a */
    public static String m559a(byte[] bArr, boolean z) {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i = 0; i < bArr.length; i++) {
            int i2 = bArr[i];
            if (i2 < 0) {
                i2 += 256;
            }
            if (i2 < 16) {
                stringBuffer.append("0");
            }
            stringBuffer.append(Integer.toHexString(i2));
        }
        if (z) {
            return stringBuffer.toString().toUpperCase();
        }
        return stringBuffer.toString().toLowerCase();
    }
}
