package com.google.firebase.crashlytics.internal.settings;

import com.google.firebase.crashlytics.internal.common.CurrentTimeProvider;
import com.google.firebase.crashlytics.internal.settings.model.AppSettingsData;
import com.google.firebase.crashlytics.internal.settings.model.FeaturesSettingsData;
import com.google.firebase.crashlytics.internal.settings.model.SessionSettingsData;
import com.google.firebase.crashlytics.internal.settings.model.Settings;
import com.google.firebase.crashlytics.internal.settings.model.SettingsData;
import com.lody.virtual.client.ipc.ServiceManagerNative;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class DefaultSettingsJsonTransform implements SettingsJsonTransform {
    /* renamed from: b */
    public static FeaturesSettingsData m15698b(JSONObject jSONObject) {
        return new FeaturesSettingsData(jSONObject.optBoolean("collect_reports", true));
    }

    /* renamed from: c */
    public static SessionSettingsData m15697c(JSONObject jSONObject) {
        return new SessionSettingsData(jSONObject.optInt("max_custom_exception_events", 8), 4);
    }

    @Override // com.google.firebase.crashlytics.internal.settings.SettingsJsonTransform
    /* renamed from: a */
    public SettingsData mo15673a(CurrentTimeProvider currentTimeProvider, JSONObject jSONObject) throws JSONException {
        int optInt = jSONObject.optInt("settings_version", 0);
        int optInt2 = jSONObject.optInt("cache_duration", 3600);
        return new SettingsData(m15700a(currentTimeProvider, optInt2, jSONObject), m15699a(jSONObject.getJSONObject(ServiceManagerNative.APP)), m15697c(jSONObject.getJSONObject("session")), m15698b(jSONObject.getJSONObject("features")), optInt, optInt2);
    }

    /* renamed from: a */
    public static Settings m15701a(CurrentTimeProvider currentTimeProvider) {
        JSONObject jSONObject = new JSONObject();
        return new SettingsData(m15700a(currentTimeProvider, 3600L, jSONObject), null, m15697c(jSONObject), m15698b(jSONObject), 0, 3600);
    }

    /* renamed from: a */
    public static AppSettingsData m15699a(JSONObject jSONObject) throws JSONException {
        return new AppSettingsData(jSONObject.getString("status"), jSONObject.getString("url"), jSONObject.getString("reports_url"), jSONObject.getString("ndk_reports_url"), jSONObject.optBoolean("update_required", false));
    }

    /* renamed from: a */
    public static long m15700a(CurrentTimeProvider currentTimeProvider, long j, JSONObject jSONObject) {
        if (jSONObject.has("expires_at")) {
            return jSONObject.optLong("expires_at");
        }
        return currentTimeProvider.mo16236a() + (j * 1000);
    }
}
