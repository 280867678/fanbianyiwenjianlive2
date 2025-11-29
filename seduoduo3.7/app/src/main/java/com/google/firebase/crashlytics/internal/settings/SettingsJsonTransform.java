package com.google.firebase.crashlytics.internal.settings;

import com.google.firebase.crashlytics.internal.common.CurrentTimeProvider;
import com.google.firebase.crashlytics.internal.settings.model.SettingsData;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public interface SettingsJsonTransform {
    /* renamed from: a */
    SettingsData mo15673a(CurrentTimeProvider currentTimeProvider, JSONObject jSONObject) throws JSONException;
}
