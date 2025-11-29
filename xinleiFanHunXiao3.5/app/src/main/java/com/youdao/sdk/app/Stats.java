package com.youdao.sdk.app;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.seven.movie.commonservice.api.ApiConstant;
import com.slzhibo.library.utils.DateUtils;
import com.youdao.sdk.app.other.C8930a;
import com.youdao.sdk.app.other.C8934e;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class Stats {
    private static C8930a AGENT = null;
    private static final SimpleDateFormat DATETIME_FORMAT = new SimpleDateFormat(DateUtils.C_TIME_PATTON_DEFAULT, Locale.US);
    private static final String TAG = "Stats";
    private static C8934e statistics;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void init(Context context) {
        try {
            if (statistics == null) {
                statistics = new C8934e(context, "statistics");
            }
            if (AGENT == null) {
                AGENT = new C8930a(context.getApplicationContext());
            }
            if (Utils.isFirstTime("init" + new C8930a(context).m231a() + "stats", context)) {
                statistics.m220a();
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
            doStatistics(new C8929a().m232a("action", split.length == 2 ? split[1] : "").m232a("query", str2).m232a("msg", str3).m232a(ApiConstant.FROM, language.getCode()).m232a("to", language2.getCode()).m234a());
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
            if (!TextUtils.isEmpty(AGENT.m229c())) {
                jSONObject.put("ssid", AGENT.m229c());
            }
            String d = AGENT.m228d();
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
            statistics.m218a(buildLogString);
            Log.i(TAG, String.format("doStatistics ----> %s", buildLogString));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void checkAndUpload() {
        C8934e eVar = statistics;
        if (eVar != null) {
            eVar.m216b();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.youdao.sdk.app.Stats$a */
    /* loaded from: classes10.dex */
    public static class C8929a {

        /* renamed from: a */
        private Map<String, Object> f4164a;

        C8929a() {
            this.f4164a = new HashMap();
            this.f4164a = new HashMap();
        }

        /* renamed from: a */
        private C8929a m233a(String str, Object obj) {
            if (obj instanceof String) {
                if (!TextUtils.isEmpty((String) obj)) {
                    this.f4164a.put(str, obj);
                }
            } else if (obj != null) {
                this.f4164a.put(str, obj);
            }
            return this;
        }

        /* renamed from: a */
        C8929a m232a(String str, String str2) {
            return m233a(str, (Object) str2);
        }

        /* renamed from: a */
        public Map<String, Object> m234a() {
            return this.f4164a;
        }
    }
}
