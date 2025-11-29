package tencent.p684v9;

import com.umeng.analytics.pro.UContent;
import java.util.Objects;
import org.json.JSONObject;
import tencent.p467o9.SystemCurrentTimeProvider;
import tencent.p715w9.AppSettingsData;
import tencent.p715w9.FeaturesSettingsData;
import tencent.p715w9.SessionSettingsData;
import tencent.p715w9.SettingsData;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* renamed from: tencent.v9.b */
/* loaded from: classes.dex */
public class DefaultSettingsJsonTransform implements SettingsJsonTransform {
    /* renamed from: b */
    public static FeaturesSettingsData m2289b(JSONObject jSONObject) {
        return new FeaturesSettingsData(jSONObject.optBoolean("collect_reports", true), jSONObject.optBoolean("collect_anrs", false));
    }

    /* renamed from: c */
    public static long m2288c(SystemCurrentTimeProvider o0Var, long j, JSONObject jSONObject) {
        if (jSONObject.has("expires_at")) {
            return jSONObject.optLong("expires_at");
        }
        Objects.requireNonNull(o0Var);
        return (j * 1000) + System.currentTimeMillis();
    }

    @Override // tencent.p684v9.SettingsJsonTransform
    /* renamed from: a */
    public SettingsData mo2282a(SystemCurrentTimeProvider o0Var, JSONObject jSONObject) {
        int optInt = jSONObject.optInt("settings_version", 0);
        int optInt2 = jSONObject.optInt("cache_duration", 3600);
        JSONObject jSONObject2 = jSONObject.getJSONObject("app");
        return new SettingsData(m2288c(o0Var, optInt2, jSONObject), new AppSettingsData(jSONObject2.getString("status"), jSONObject2.getString(IjkMediaPlayer.OnNativeInvokeListener.ARG_URL), jSONObject2.getString("reports_url"), jSONObject2.getString("ndk_reports_url"), jSONObject2.optBoolean("update_required", false)), new SessionSettingsData(jSONObject.getJSONObject(UContent.f3519at).optInt("max_custom_exception_events", 8), 4), m2289b(jSONObject.getJSONObject("features")), optInt, optInt2);
    }
}
