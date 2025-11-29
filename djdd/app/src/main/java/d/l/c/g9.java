package d.l.c;

import d.l.a.a.a.c;

/* loaded from: classes.dex */
public class g9 {
    public static String a(String str, String str2) {
        try {
            return (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, str, str2);
        } catch (Exception e2) {
            c.m5604a("SystemProperties.get: " + e2);
            return str2;
        }
    }
}
