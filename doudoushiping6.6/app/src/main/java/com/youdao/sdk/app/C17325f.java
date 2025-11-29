package com.youdao.sdk.app;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.youdao.sdk.app.other.C17330a;
import com.youdao.sdk.app.other.C17334e;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: com.youdao.sdk.app.f */
/* loaded from: classes5.dex */
public class C17325f {

    /* renamed from: a */
    private static final SimpleDateFormat f55087a = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US);

    /* renamed from: b */
    private static final String f55088b = "Stats";

    /* renamed from: c */
    private static C17334e f55089c;

    /* renamed from: d */
    private static C17330a f55090d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m18751a(Context context) {
        try {
            if (f55089c == null) {
                f55089c = new C17334e(context, "statistics");
            }
            if (f55090d == null) {
                f55090d = new C17330a(context.getApplicationContext());
            }
            if (C17327g.m18742a("init" + new C17330a(context).m18721a() + "stats", context)) {
                f55089c.m18710a();
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    public static void m18750a(String str, String str2, String str3, Language language, Language language2) {
        if (str2 != null) {
            if (language == null || language2 == null) {
                if (C17327g.m18743a(str2)) {
                    language = Language.CHINESE;
                    language2 = Language.ENGLISH;
                } else {
                    language2 = Language.CHINESE;
                    language = Language.ENGLISH;
                }
            }
            String[] split = str.split("querysdk_");
            m18748b(new C17326a().m18745a("action", split.length == 2 ? split[1] : "").m18745a("query", str2).m18745a("msg", str3).m18745a("from", language.getCode()).m18745a("to", language2.getCode()).m18747a());
        }
    }

    /* renamed from: a */
    private static String m18749a(Map<String, ?> map) {
        JSONObject jSONObject = new JSONObject();
        try {
            for (Map.Entry<String, ?> entry : map.entrySet()) {
                if (!(entry.getKey() == null || entry.getValue() == null)) {
                    jSONObject.put(entry.getKey(), entry.getValue());
                }
            }
            if (!TextUtils.isEmpty(f55090d.m18719c())) {
                jSONObject.put("ssid", f55090d.m18719c());
            }
            String d = f55090d.m18718d();
            if (!TextUtils.isEmpty(d)) {
                jSONObject.put("network", d);
            }
            jSONObject.put("date", f55087a.format(new Date()));
            return jSONObject.toString();
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: b */
    private static void m18748b(Map<String, ? extends Object> map) {
        String a;
        if (f55089c != null && (a = m18749a(map)) != null) {
            f55089c.m18708a(a);
            Log.i(f55088b, String.format("doStatistics ----> %s", a));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m18752a() {
        C17334e eVar = f55089c;
        if (eVar != null) {
            eVar.m18706b();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.youdao.sdk.app.f$a */
    /* loaded from: classes5.dex */
    public static class C17326a {

        /* renamed from: a */
        private Map<String, Object> f55091a;

        C17326a() {
            this.f55091a = new HashMap();
            this.f55091a = new HashMap();
        }

        /* renamed from: a */
        private C17326a m18746a(String str, Object obj) {
            if (obj instanceof String) {
                if (!TextUtils.isEmpty((String) obj)) {
                    this.f55091a.put(str, obj);
                }
            } else if (obj != null) {
                this.f55091a.put(str, obj);
            }
            return this;
        }

        /* renamed from: a */
        C17326a m18745a(String str, String str2) {
            return m18746a(str, (Object) str2);
        }

        /* renamed from: a */
        public Map<String, Object> m18747a() {
            return this.f55091a;
        }
    }
}
