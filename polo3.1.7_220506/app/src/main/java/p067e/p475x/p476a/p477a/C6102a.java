package p067e.p475x.p476a.p477a;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.slzhibo.library.utils.litepal.parser.LitePalParser;
import com.youdao.sdk.ydtranslate.TranslateSdk;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import org.json.JSONObject;
import p067e.p103c.p104a.p113k.EncryptManager;
import p067e.p475x.p476a.p477a.p478j.C6114b;
import p067e.p475x.p476a.p477a.p478j.C6125j;
import p067e.p475x.p476a.p479b.C6136e;
import p067e.p475x.p476a.p479b.C6137f;

/* renamed from: e.x.a.a.a */
/* loaded from: classes2.dex */
public class C6102a {
    /* renamed from: b */
    public static void m835b(Context context) {
        HashMap hashMap = new HashMap();
        String[] c = C6103b.m828c(m837a(context, ""));
        hashMap.put("s", c[0]);
        hashMap.put("et", c[1]);
        C6104c.m827a("http://updateinfo.youdao.com/update?", hashMap, new C6114b(context), 10000);
    }

    /* renamed from: a */
    public static long m838a(Context context) {
        Calendar instance = Calendar.getInstance();
        instance.setTime(new Date());
        instance.add(6, 30);
        long time = instance.getTime().getTime();
        C6125j.m763a(context, "offline_end_use_day", time + "");
        return time;
    }

    /* renamed from: a */
    public static String m837a(Context context, String str) {
        Map<String, String> b = m834b(context, str);
        StringBuilder sb = new StringBuilder("");
        for (Map.Entry<String, String> entry : b.entrySet()) {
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

    /* renamed from: b */
    public static void m833b(String str, Context context) {
        try {
            String a = C6103b.m831a(str);
            if (!TextUtils.isEmpty(a)) {
                JSONObject jSONObject = new JSONObject(a);
                String string = jSONObject.getString("errorCode");
                long j = jSONObject.getLong("timestamp");
                boolean z = Math.abs(System.currentTimeMillis() - j) < 600000;
                if (!"0".equalsIgnoreCase(string) || !z) {
                    C6125j.m763a(context, "offline_auth", C6103b.m829b("bad" + j));
                } else {
                    C6125j.m763a(context, "offline_auth", C6103b.m829b("good" + j));
                    m838a(context);
                }
            }
        } catch (Exception e) {
            C6137f.m723c("check auth exception:" + e.getMessage(), e);
            C6125j.m763a(context, "offline_auth", C6103b.m829b("good" + System.currentTimeMillis()));
        }
    }

    /* renamed from: a */
    public static final String m839a() {
        return C6112i.f20482b;
    }

    /* renamed from: b */
    public static Map<String, String> m834b(Context context, String str) {
        String a = m839a();
        C6136e eVar = new C6136e(context);
        eVar.m729r(a);
        Map<String, String> c = eVar.m734c();
        int nextInt = new Random().nextInt(1000);
        String sign = new TranslateSdk().sign(context, a, str, String.valueOf(nextInt));
        c.put(EncryptManager.f13051a, str);
        c.put("salt", String.valueOf(nextInt));
        c.put("signType", "v1");
        c.put("docType", "json");
        c.put("sign", sign);
        c.put("offline", "0");
        c.put(LitePalParser.NODE_VERSION, "v2");
        return c;
    }
}
