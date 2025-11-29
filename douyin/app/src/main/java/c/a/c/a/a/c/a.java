package c.a.c.a.a.c;

import android.content.Context;
import c.a.c.a.a.a.a.c;
import c.a.c.a.a.a.b;
import java.util.HashMap;

/* loaded from: classes.dex */
public class a {
    public static String a(Context context, String str, String str2) {
        String a2;
        synchronized (a.class) {
            String str3 = null;
            if (context != null) {
                if (!b.a(str) && !b.a(str2)) {
                    try {
                        a2 = e.a(context, str, str2, "");
                    } catch (Throwable unused) {
                    }
                    if (b.a(a2)) {
                        return null;
                    }
                    str3 = c.b(c.a(), a2);
                    return str3;
                }
            }
            return null;
        }
    }

    public static void a(Context context, String str, String str2, String str3) {
        synchronized (a.class) {
            if (!b.a(str) && !b.a(str2) && context != null) {
                try {
                    String a2 = c.a(c.a(), str3);
                    HashMap hashMap = new HashMap();
                    hashMap.put(str2, a2);
                    e.a(context, str, hashMap);
                } catch (Throwable unused) {
                }
            }
        }
    }
}
