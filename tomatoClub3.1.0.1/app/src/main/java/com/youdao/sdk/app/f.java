package com.youdao.sdk.app;

import android.content.Context;
import android.support.v4.app.NotificationCompat;
import android.text.TextUtils;
import android.util.Log;
import com.tomatolive.library.utils.DateUtils;
import com.youdao.sdk.app.other.e;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class f {
    private static final SimpleDateFormat a = new SimpleDateFormat(DateUtils.C_TIME_PATTON_DEFAULT, Locale.US);
    private static e b;
    private static com.youdao.sdk.app.other.a c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(Context context) {
        try {
            if (b == null) {
                b = new e(context, "statistics");
            }
            if (c == null) {
                c = new com.youdao.sdk.app.other.a(context.getApplicationContext());
            }
            if (g.a("init" + new com.youdao.sdk.app.other.a(context).a() + "stats", context)) {
                b.a();
            }
        } catch (Exception unused) {
        }
    }

    private static void b(Map<String, ? extends Object> map) {
        String a2;
        if (b != null && (a2 = a(map)) != null) {
            b.a(a2);
            Log.i("Stats", String.format("doStatistics ----> %s", a2));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static class a {
        private Map<String, Object> a;

        a() {
            this.a = new HashMap();
            this.a = new HashMap();
        }

        private a a(String str, Object obj) {
            if (obj instanceof String) {
                if (!TextUtils.isEmpty((String) obj)) {
                    this.a.put(str, obj);
                }
            } else if (obj != null) {
                this.a.put(str, obj);
            }
            return this;
        }

        a a(String str, String str2) {
            a(str, (Object) str2);
            return this;
        }

        public Map<String, Object> a() {
            return this.a;
        }
    }

    public static void a(String str, String str2, String str3, Language language, Language language2) {
        if (str2 != null) {
            if (language == null || language2 == null) {
                if (g.a(str2)) {
                    language = Language.CHINESE;
                    language2 = Language.ENGLISH;
                } else {
                    language2 = Language.CHINESE;
                    language = Language.ENGLISH;
                }
            }
            String[] split = str.split("querysdk_");
            String str4 = split.length == 2 ? split[1] : "";
            a aVar = new a();
            aVar.a("action", str4);
            aVar.a("query", str2);
            aVar.a(NotificationCompat.CATEGORY_MESSAGE, str3);
            aVar.a("from", language.getCode());
            aVar.a("to", language2.getCode());
            b(aVar.a());
        }
    }

    private static String a(Map<String, ?> map) {
        JSONObject jSONObject = new JSONObject();
        try {
            for (Map.Entry<String, ?> entry : map.entrySet()) {
                if (!(entry.getKey() == null || entry.getValue() == null)) {
                    jSONObject.put(entry.getKey(), entry.getValue());
                }
            }
            if (!TextUtils.isEmpty(c.c())) {
                jSONObject.put("ssid", c.c());
            }
            String d = c.d();
            if (!TextUtils.isEmpty(d)) {
                jSONObject.put("network", d);
            }
            jSONObject.put("date", a.format(new Date()));
            return jSONObject.toString();
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a() {
        e eVar = b;
        if (eVar != null) {
            eVar.b();
        }
    }
}
