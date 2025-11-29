package com.youdao.sdk.app;

import android.content.Context;
import android.support.p002v4.app.NotificationCompat;
import android.text.TextUtils;
import android.util.Log;
import com.youdao.sdk.app.other.C4818a;
import com.youdao.sdk.app.other.C4822e;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import org.json.JSONObject;

public class Stats {
    private static C4818a AGENT;
    private static final SimpleDateFormat DATETIME_FORMAT = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US);
    private static C4822e statistics;

    static void init(Context context) {
        try {
            if (statistics == null) {
                statistics = new C4822e(context, "statistics");
            }
            if (AGENT == null) {
                AGENT = new C4818a(context.getApplicationContext());
            }
            if (Utils.isFirstTime("init" + new C4818a(context).mo53197a() + "stats", context)) {
                statistics.mo53209a();
            }
        } catch (Exception unused) {
        }
    }

    public static void doOtherStatistics(String str, String str2, String str3, Language language, Language language2) {
        if (str2 != null) {
            if (language == null || language2 == null) {
                if (Utils.hasChineseCharacter(str2)) {
                    language = Language.CHINESE;
                    language2 = Language.ENGLISH;
                } else {
                    language2 = Language.CHINESE;
                    language = Language.ENGLISH;
                }
            }
            String[] split = str.split("querysdk_");
            String str4 = split.length == 2 ? split[1] : "";
            C4817a aVar = new C4817a();
            aVar.mo53195a("action", str4);
            aVar.mo53195a("query", str2);
            aVar.mo53195a(NotificationCompat.CATEGORY_MESSAGE, str3);
            aVar.mo53195a("from", language.getCode());
            aVar.mo53195a("to", language2.getCode());
            doStatistics(aVar.mo53196a());
        }
    }

    private static String buildLogString(Map<String, ?> map) {
        JSONObject jSONObject = new JSONObject();
        try {
            for (Map.Entry<String, ?> entry : map.entrySet()) {
                if (!(entry.getKey() == null || entry.getValue() == null)) {
                    jSONObject.put(entry.getKey(), entry.getValue());
                }
            }
            if (!TextUtils.isEmpty(AGENT.mo53199c())) {
                jSONObject.put("ssid", AGENT.mo53199c());
            }
            String d = AGENT.mo53200d();
            if (!TextUtils.isEmpty(d)) {
                jSONObject.put("network", d);
            }
            jSONObject.put("date", DATETIME_FORMAT.format(new Date()));
            return jSONObject.toString();
        } catch (Exception unused) {
            return null;
        }
    }

    private static void doStatistics(Map<String, ? extends Object> map) {
        String buildLogString;
        if (statistics != null && (buildLogString = buildLogString(map)) != null) {
            statistics.mo53210a(buildLogString);
            Log.i("Stats", String.format("doStatistics ----> %s", buildLogString));
        }
    }

    static void checkAndUpload() {
        C4822e eVar = statistics;
        if (eVar != null) {
            eVar.mo53211b();
        }
    }

    /* renamed from: com.youdao.sdk.app.Stats$a */
    static class C4817a {

        /* renamed from: a */
        private Map<String, Object> f2895a;

        C4817a() {
            this.f2895a = new HashMap();
            this.f2895a = new HashMap();
        }

        /* renamed from: a */
        private C4817a m3145a(String str, Object obj) {
            if (obj instanceof String) {
                if (!TextUtils.isEmpty((String) obj)) {
                    this.f2895a.put(str, obj);
                }
            } else if (obj != null) {
                this.f2895a.put(str, obj);
            }
            return this;
        }

        /* access modifiers changed from: package-private */
        /* renamed from: a */
        public C4817a mo53195a(String str, String str2) {
            m3145a(str, (Object) str2);
            return this;
        }

        /* renamed from: a */
        public Map<String, Object> mo53196a() {
            return this.f2895a;
        }
    }
}
