package com.youdao.sdk.app;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.seven.movie.commonservice.api.ApiConstant;
import com.slzhibo.library.utils.DateUtils;
import com.youdao.sdk.app.other.e;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public class Stats {
    private static com.youdao.sdk.app.other.a AGENT = null;
    private static final SimpleDateFormat DATETIME_FORMAT = new SimpleDateFormat(DateUtils.C_TIME_PATTON_DEFAULT, Locale.US);
    private static final String TAG = "Stats";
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
            doStatistics(new a().a("action", split.length == 2 ? split[1] : "").a("query", str2).a("msg", str3).a(ApiConstant.FROM, language.getCode()).a("to", language2.getCode()).a());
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
            Log.i(TAG, String.format("doStatistics ----> %s", buildLogString));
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
    /* loaded from: classes14.dex */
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
            return a(str, (Object) str2);
        }

        public Map<String, Object> a() {
            return this.a;
        }
    }
}
