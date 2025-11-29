package d.c.c.c.m;

import android.text.TextUtils;
import com.ali.auth.third.login.LoginConstants;
import d.c.c.c.e.a;
import d.c.c.c.e.b;
import d.c.c.c.f;
import d.c.c.c.o;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: PackUtil.java */
/* loaded from: classes.dex */
public final class k {
    public static void a(a aVar, b bVar, f fVar) {
        if (aVar != null && aVar.a() != null && fVar != null) {
            JSONObject a2 = aVar.a();
            long optLong = a2.optLong("crash_time");
            int b2 = b(a("aid"));
            String a3 = o.c().a();
            if (optLong > 0 && b2 > 0 && !TextUtils.isEmpty(a3) && !"0".equals(a3) && !TextUtils.isEmpty(fVar.a())) {
                try {
                    String str = "android_" + b2 + LoginConstants.UNDER_LINE + a3 + LoginConstants.UNDER_LINE + optLong + LoginConstants.UNDER_LINE + fVar;
                    if (bVar != null) {
                        JSONObject a4 = bVar.a();
                        if (a4 != null) {
                            a4.put("unique_key", str);
                        }
                    } else {
                        a2.put("unique_key", str);
                    }
                } catch (JSONException e2) {
                    e2.printStackTrace();
                }
            }
        }
    }

    public static int b(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException e2) {
            j.b(e2);
            return 0;
        }
    }

    public static String a(String str) {
        Map<String, Object> a2;
        if (o.a() == null || (a2 = o.a().a()) == null) {
            return null;
        }
        Object obj = a2.get(str);
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }
}
