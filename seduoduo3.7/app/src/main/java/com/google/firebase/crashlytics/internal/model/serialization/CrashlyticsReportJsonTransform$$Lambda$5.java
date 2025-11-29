package com.google.firebase.crashlytics.internal.model.serialization;

import android.util.JsonReader;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import com.google.firebase.crashlytics.internal.model.serialization.CrashlyticsReportJsonTransform;

/* loaded from: classes2.dex */
public final /* synthetic */ class CrashlyticsReportJsonTransform$$Lambda$5 implements CrashlyticsReportJsonTransform.ObjectParser {

    /* renamed from: a */
    public static final CrashlyticsReportJsonTransform$$Lambda$5 f27287a = new CrashlyticsReportJsonTransform$$Lambda$5();

    /* renamed from: a */
    public static CrashlyticsReportJsonTransform.ObjectParser m15897a() {
        return f27287a;
    }

    @Override // com.google.firebase.crashlytics.internal.model.serialization.CrashlyticsReportJsonTransform.ObjectParser
    /* renamed from: a */
    public Object mo15894a(JsonReader jsonReader) {
        CrashlyticsReport.Session.Event.Application.Execution.BinaryImage m;
        m = CrashlyticsReportJsonTransform.m15915m(jsonReader);
        return m;
    }
}
