package d.l.c;

import android.content.Context;
import android.text.TextUtils;
import com.heytap.mcssdk.n.d;
import d.l.a.a.a.c;
import java.util.HashMap;

/* loaded from: classes.dex */
public class l3 {
    public static void a(Context context, String str, int i2, String str2) {
        j.a(context).a(new m3(context, str, i2, str2));
    }

    private static void a(Context context, HashMap<String, String> hashMap) {
        t3 a2 = p3.a(context).m5874a();
        if (a2 != null) {
            a2.a(context, hashMap);
        }
    }

    private static void b(Context context, HashMap<String, String> hashMap) {
        t3 a2 = p3.a(context).m5874a();
        if (a2 != null) {
            a2.b(context, hashMap);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void c(Context context, String str, int i2, String str2) {
        if (context != null && !TextUtils.isEmpty(str)) {
            try {
                HashMap hashMap = new HashMap();
                hashMap.put("awake_info", str);
                hashMap.put("event_type", String.valueOf(i2));
                hashMap.put(d.DESCRIPTION, str2);
                int a2 = p3.a(context).a();
                if (a2 != 1) {
                    if (a2 != 2) {
                        if (a2 == 3) {
                            a(context, hashMap);
                        }
                    }
                    c(context, hashMap);
                } else {
                    a(context, hashMap);
                }
                b(context, hashMap);
            } catch (Exception e2) {
                c.a(e2);
            }
        }
    }

    private static void c(Context context, HashMap<String, String> hashMap) {
        t3 a2 = p3.a(context).m5874a();
        if (a2 != null) {
            a2.c(context, hashMap);
        }
    }
}
