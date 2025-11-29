package com.google.firebase.crashlytics.internal.common;

import androidx.annotation.NonNull;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;

/* loaded from: classes2.dex */
public abstract class CrashlyticsReportWithSessionId {
    @NonNull
    /* renamed from: a */
    public static CrashlyticsReportWithSessionId m16300a(CrashlyticsReport crashlyticsReport, String str) {
        return new AutoValue_CrashlyticsReportWithSessionId(crashlyticsReport, str);
    }

    /* renamed from: a */
    public abstract CrashlyticsReport mo16301a();

    /* renamed from: b */
    public abstract String mo16299b();
}
