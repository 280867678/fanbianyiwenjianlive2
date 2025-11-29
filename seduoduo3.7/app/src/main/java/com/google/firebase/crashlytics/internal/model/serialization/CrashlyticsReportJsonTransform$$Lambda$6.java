package com.google.firebase.crashlytics.internal.model.serialization;

import android.util.JsonReader;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import com.google.firebase.crashlytics.internal.model.serialization.CrashlyticsReportJsonTransform;

/* loaded from: classes2.dex */
public final /* synthetic */ class CrashlyticsReportJsonTransform$$Lambda$6 implements CrashlyticsReportJsonTransform.ObjectParser {

    /* renamed from: a */
    public static final CrashlyticsReportJsonTransform$$Lambda$6 f27288a = new CrashlyticsReportJsonTransform$$Lambda$6();

    /* renamed from: a */
    public static CrashlyticsReportJsonTransform.ObjectParser m15896a() {
        return f27288a;
    }

    @Override // com.google.firebase.crashlytics.internal.model.serialization.CrashlyticsReportJsonTransform.ObjectParser
    /* renamed from: a */
    public Object mo15894a(JsonReader jsonReader) {
        CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame q;
        q = CrashlyticsReportJsonTransform.m15911q(jsonReader);
        return q;
    }
}
