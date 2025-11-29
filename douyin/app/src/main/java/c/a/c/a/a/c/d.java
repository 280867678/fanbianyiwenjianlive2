package c.a.c.a.a.c;

import android.content.Context;
import c.a.c.a.a.a.a.c;
import c.a.c.a.a.a.b;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class d {
    public static synchronized void a(Context context, String str, String str2, String str3) {
        synchronized (d.class) {
            if (!b.a(str)) {
                if (!b.a(str2) && context != null) {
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
}
