package com.google.firebase.crashlytics.internal.model.serialization;

import android.util.JsonReader;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import com.google.firebase.crashlytics.internal.model.serialization.CrashlyticsReportJsonTransform;

/* loaded from: classes2.dex */
public final /* synthetic */ class CrashlyticsReportJsonTransform$$Lambda$4 implements CrashlyticsReportJsonTransform.ObjectParser {

    /* renamed from: a */
    public static final CrashlyticsReportJsonTransform$$Lambda$4 f27286a = new CrashlyticsReportJsonTransform$$Lambda$4();

    /* renamed from: a */
    public static CrashlyticsReportJsonTransform.ObjectParser m15898a() {
        return f27286a;
    }

    @Override // com.google.firebase.crashlytics.internal.model.serialization.CrashlyticsReportJsonTransform.ObjectParser
    /* renamed from: a */
    public Object mo15894a(JsonReader jsonReader) {
        CrashlyticsReport.Session.Event.Application.Execution.Thread t;
        t = CrashlyticsReportJsonTransform.m15908t(jsonReader);
        return t;
    }
}
