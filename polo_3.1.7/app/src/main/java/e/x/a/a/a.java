package e.x.a.a;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.slzhibo.library.utils.litepal.parser.LitePalParser;
import com.youdao.sdk.ydtranslate.TranslateSdk;
import e.c.a.k.q;
import e.x.a.a.j.b;
import e.x.a.a.j.j;
import e.x.a.b.e;
import e.x.a.b.f;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class a {
    public static void b(Context context) {
        HashMap hashMap = new HashMap();
        String[] c2 = b.c(a(context, ""));
        hashMap.put("s", c2[0]);
        hashMap.put("et", c2[1]);
        c.a("http://updateinfo.youdao.com/update?", hashMap, new b(context), 10000);
    }

    public static long a(Context context) {
        Calendar instance = Calendar.getInstance();
        instance.setTime(new Date());
        instance.add(6, 30);
        long time = instance.getTime().getTime();
        j.a(context, "offline_end_use_day", time + "");
        return time;
    }

    public static String a(Context context, String str) {
        Map<String, String> b2 = b(context, str);
        StringBuilder sb = new StringBuilder("");
        for (Map.Entry<String, String> entry : b2.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (!TextUtils.isEmpty(value)) {
                sb.append(key);
                sb.append("=");
                sb.append(Uri.encode(value));
                sb.append("&");
            }
        }
        return sb.toString();
    }

    public static void b(String str, Context context) {
        try {
            String a2 = b.a(str);
            if (!TextUtils.isEmpty(a2)) {
                JSONObject jSONObject = new JSONObject(a2);
                String string = jSONObject.getString("errorCode");
                long j = jSONObject.getLong("timestamp");
                boolean z = Math.abs(System.currentTimeMillis() - j) < 600000;
                if (!"0".equalsIgnoreCase(string) || !z) {
                    j.a(context, "offline_auth", b.b("bad" + j));
                } else {
                    j.a(context, "offline_auth", b.b("good" + j));
                    a(context);
                }
            }
        } catch (Exception e2) {
            f.c("check auth exception:" + e2.getMessage(), e2);
            j.a(context, "offline_auth", b.b("good" + System.currentTimeMillis()));
        }
    }

    public static final String a() {
        return i.f14219b;
    }

    public static Map<String, String> b(Context context, String str) {
        String a2 = a();
        e eVar = new e(context);
        eVar.r(a2);
        Map<String, String> c2 = eVar.c();
        int nextInt = new Random().nextInt(1000);
        String sign = new TranslateSdk().sign(context, a2, str, String.valueOf(nextInt));
        c2.put(q.f8590a, str);
        c2.put("salt", String.valueOf(nextInt));
        c2.put("signType", "v1");
        c2.put("docType", "json");
        c2.put("sign", sign);
        c2.put("offline", "0");
        c2.put(LitePalParser.NODE_VERSION, "v2");
        return c2;
    }
}
