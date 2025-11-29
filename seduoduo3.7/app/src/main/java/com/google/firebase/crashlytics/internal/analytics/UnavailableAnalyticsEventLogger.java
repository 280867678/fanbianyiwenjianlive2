package com.google.firebase.crashlytics.internal.analytics;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.firebase.crashlytics.internal.Logger;

/* loaded from: classes2.dex */
public class UnavailableAnalyticsEventLogger implements AnalyticsEventLogger {
    @Override // com.google.firebase.crashlytics.internal.analytics.AnalyticsEventLogger
    /* renamed from: a */
    public void mo16508a(@NonNull String str, @Nullable Bundle bundle) {
        Logger.m16548a().m16546a("Skipping logging Crashlytics event to Firebase, no Firebase Analytics");
    }
}
