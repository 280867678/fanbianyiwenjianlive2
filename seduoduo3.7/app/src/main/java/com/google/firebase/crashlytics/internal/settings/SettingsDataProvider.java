package com.google.firebase.crashlytics.internal.settings;

import com.google.android.gms.tasks.Task;
import com.google.firebase.crashlytics.internal.settings.model.AppSettingsData;
import com.google.firebase.crashlytics.internal.settings.model.Settings;

/* loaded from: classes2.dex */
public interface SettingsDataProvider {
    /* renamed from: a */
    Task<AppSettingsData> mo15678a();

    Settings getSettings();
}
