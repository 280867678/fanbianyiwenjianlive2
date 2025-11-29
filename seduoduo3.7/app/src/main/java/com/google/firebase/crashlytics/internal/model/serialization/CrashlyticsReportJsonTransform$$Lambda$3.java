package com.google.firebase.crashlytics.internal.model.serialization;

import android.util.JsonReader;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import com.google.firebase.crashlytics.internal.model.serialization.CrashlyticsReportJsonTransform;

/* loaded from: classes2.dex */
public final /* synthetic */ class CrashlyticsReportJsonTransform$$Lambda$3 implements CrashlyticsReportJsonTransform.ObjectParser {

    /* renamed from: a */
    public static final CrashlyticsReportJsonTransform$$Lambda$3 f27285a = new CrashlyticsReportJsonTransform$$Lambda$3();

    /* renamed from: a */
    public static CrashlyticsReportJsonTransform.ObjectParser m15899a() {
        return f27285a;
    }

    @Override // com.google.firebase.crashlytics.internal.model.serialization.CrashlyticsReportJsonTransform.ObjectParser
    /* renamed from: a */
    public Object mo15894a(JsonReader jsonReader) {
        CrashlyticsReport.CustomAttribute i;
        i = CrashlyticsReportJsonTransform.m15919i(jsonReader);
        return i;
    }
}
