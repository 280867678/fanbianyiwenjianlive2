package tencent.p684v9;

import java.util.Locale;
import java.util.Objects;
import org.json.JSONObject;
import tencent.p467o9.SystemCurrentTimeProvider;
import tencent.p715w9.AppSettingsData;
import tencent.p715w9.FeaturesSettingsData;
import tencent.p715w9.SessionSettingsData;
import tencent.p715w9.SettingsData;

/* renamed from: tencent.v9.i */
/* loaded from: classes.dex */
public class SettingsV3JsonTransform implements SettingsJsonTransform {
    @Override // tencent.p684v9.SettingsJsonTransform
    /* renamed from: a */
    public SettingsData mo2282a(SystemCurrentTimeProvider o0Var, JSONObject jSONObject) {
        long j;
        int optInt = jSONObject.optInt("settings_version", 0);
        int optInt2 = jSONObject.optInt("cache_duration", 3600);
        JSONObject jSONObject2 = jSONObject.getJSONObject("fabric");
        JSONObject jSONObject3 = jSONObject.getJSONObject("app");
        String string = jSONObject3.getString("status");
        boolean equals = "new".equals(string);
        String string2 = jSONObject2.getString("bundle_id");
        String string3 = jSONObject2.getString("org_id");
        String format = equals ? "https://update.crashlytics.com/spi/v1/platforms/android/apps" : String.format(Locale.US, "https://update.crashlytics.com/spi/v1/platforms/android/apps/%s", string2);
        Locale locale = Locale.US;
        AppSettingsData aVar = new AppSettingsData(string, format, String.format(locale, "https://reports.crashlytics.com/spi/v1/platforms/android/apps/%s/reports", string2), String.format(locale, "https://reports.crashlytics.com/sdk-api/v1/platforms/android/apps/%s/minidumps", string2), string2, string3, jSONObject3.optBoolean("update_required", false), jSONObject3.optInt("report_upload_variant", 0), jSONObject3.optInt("native_report_upload_variant", 0));
        SessionSettingsData cVar = new SessionSettingsData(8, 4);
        JSONObject jSONObject4 = jSONObject.getJSONObject("features");
        FeaturesSettingsData bVar = new FeaturesSettingsData(jSONObject4.optBoolean("collect_reports", true), jSONObject4.optBoolean("collect_anrs", false));
        long j2 = optInt2;
        if (jSONObject.has("expires_at")) {
            j = jSONObject.optLong("expires_at");
        } else {
            Objects.requireNonNull(o0Var);
            j = (j2 * 1000) + System.currentTimeMillis();
        }
        return new SettingsData(j, aVar, cVar, bVar, optInt, optInt2);
    }
}
