package com.google.firebase.crashlytics.internal.common;

import androidx.annotation.NonNull;
import com.google.firebase.crashlytics.internal.settings.model.AppSettingsData;

/* loaded from: classes2.dex */
public enum DataTransportState {
    NONE,
    JAVA_ONLY,
    ALL;

    @NonNull
    /* renamed from: a */
    public static DataTransportState m16287a(boolean z, boolean z2) {
        if (!z) {
            return NONE;
        }
        if (!z2) {
            return JAVA_ONLY;
        }
        return ALL;
    }

    @NonNull
    /* renamed from: a */
    public static DataTransportState m16288a(@NonNull AppSettingsData appSettingsData) {
        boolean z = true;
        boolean z2 = appSettingsData.f27447h == 2;
        if (appSettingsData.f27448i != 2) {
            z = false;
        }
        return m16287a(z2, z);
    }
}
