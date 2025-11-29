package com.google.firebase.crashlytics.internal.model.serialization;

import android.util.JsonReader;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import com.google.firebase.crashlytics.internal.model.serialization.CrashlyticsReportJsonTransform;

/* loaded from: classes2.dex */
public final /* synthetic */ class CrashlyticsReportJsonTransform$$Lambda$1 implements CrashlyticsReportJsonTransform.ObjectParser {

    /* renamed from: a */
    public static final CrashlyticsReportJsonTransform$$Lambda$1 f27283a = new CrashlyticsReportJsonTransform$$Lambda$1();

    /* renamed from: a */
    public static CrashlyticsReportJsonTransform.ObjectParser m15901a() {
        return f27283a;
    }

    @Override // com.google.firebase.crashlytics.internal.model.serialization.CrashlyticsReportJsonTransform.ObjectParser
    /* renamed from: a */
    public Object mo15894a(JsonReader jsonReader) {
        CrashlyticsReport.Session.Event k;
        k = CrashlyticsReportJsonTransform.m15917k(jsonReader);
        return k;
    }
}
