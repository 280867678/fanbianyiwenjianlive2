package com.youdao.sdk.app;

import android.content.Context;
import android.support.v4.app.NotificationCompat;
import android.text.TextUtils;
import android.util.Log;
import com.tomatolive.library.utils.DateUtils;
import com.tomatolive.library.utils.LogConstants;
import com.youdao.sdk.app.other.e;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class Stats {
    private static com.youdao.sdk.app.other.a AGENT;
    private static final SimpleDateFormat DATETIME_FORMAT = new SimpleDateFormat(DateUtils.C_TIME_PATTON_DEFAULT, Locale.US);
    private static e statistics;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void init(Context context) {
        try {
            if (statistics == null) {
                statistics = new e(context, "statistics");
            }
            if (AGENT == null) {
                AGENT = new com.youdao.sdk.app.other.a(context.getApplicationContext());
            }
            if (Utils.isFirstTime("init" + new com.youdao.sdk.app.other.a(context).a() + "stats", context)) {
                statistics.a();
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
            a aVar = new a();
            aVar.a(LogConstants.FOLLOW_OPERATION_TYPE, str4);
            aVar.a("query", str2);
            aVar.a(NotificationCompat.CATEGORY_MESSAGE, str3);
            aVar.a("from", language.getCode());
            aVar.a("to", language2.getCode());
            doStatistics(aVar.a());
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
            if (!TextUtils.isEmpty(AGENT.c())) {
                jSONObject.put("ssid", AGENT.c());
            }
            String d = AGENT.d();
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
            statistics.a(buildLogString);
            Log.i("Stats", String.format("doStatistics ----> %s", buildLogString));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void checkAndUpload() {
        e eVar = statistics;
        if (eVar != null) {
            eVar.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes4.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private Map<String, Object> f2008a;

        a() {
            this.f2008a = new HashMap();
            this.f2008a = new HashMap();
        }

        private a a(String str, Object obj) {
            if (obj instanceof String) {
                if (!TextUtils.isEmpty((String) obj)) {
                    this.f2008a.put(str, obj);
                }
            } else if (obj != null) {
                this.f2008a.put(str, obj);
            }
            return this;
        }

        a a(String str, String str2) {
            a(str, (Object) str2);
            return this;
        }

        public Map<String, Object> a() {
            return this.f2008a;
        }
    }
}
