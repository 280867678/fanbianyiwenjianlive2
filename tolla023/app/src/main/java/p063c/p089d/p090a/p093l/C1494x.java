package p063c.p089d.p090a.p093l;

import java.security.MessageDigest;

/* renamed from: c.d.a.l.x */
/* loaded from: classes.dex */
public class C1494x {
    /* renamed from: a */
    public static String m21632a(String str) {
        try {
            byte[] digest = MessageDigest.getInstance("SHA").digest(str.getBytes("UTF-8"));
            StringBuffer stringBuffer = new StringBuffer();
            for (byte b : digest) {
                int i = b & 255;
                if (i < 16) {
                    stringBuffer.append("0");
                }
                stringBuffer.append(Integer.toHexString(i));
            }
            return stringBuffer.toString();
        } catch (Exception e) {
            System.out.println(e.toString());
            e.printStackTrace();
            return "";
        }
    }
}
