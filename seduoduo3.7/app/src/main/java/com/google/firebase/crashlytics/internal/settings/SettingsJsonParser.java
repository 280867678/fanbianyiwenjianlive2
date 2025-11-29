package com.google.firebase.crashlytics.internal.settings;

import com.google.firebase.crashlytics.internal.common.CurrentTimeProvider;
import com.google.firebase.crashlytics.internal.settings.model.SettingsData;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class SettingsJsonParser {

    /* renamed from: a */
    public final CurrentTimeProvider f27429a;

    public SettingsJsonParser(CurrentTimeProvider currentTimeProvider) {
        this.f27429a = currentTimeProvider;
    }

    /* renamed from: a */
    public SettingsData m15676a(JSONObject jSONObject) throws JSONException {
        return m15677a(jSONObject.getInt("settings_version")).mo15673a(this.f27429a, jSONObject);
    }

    /* renamed from: a */
    public static SettingsJsonTransform m15677a(int i) {
        if (i != 3) {
            return new DefaultSettingsJsonTransform();
        }
        return new SettingsV3JsonTransform();
    }
}
