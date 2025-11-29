package com.google.firebase.crashlytics.internal.send;

import com.google.android.datatransport.Transformer;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import java.nio.charset.Charset;

/* loaded from: classes2.dex */
public final /* synthetic */ class DataTransportCrashlyticsReportSender$$Lambda$2 implements Transformer {

    /* renamed from: a */
    public static final DataTransportCrashlyticsReportSender$$Lambda$2 f27414a = new DataTransportCrashlyticsReportSender$$Lambda$2();

    /* renamed from: a */
    public static Transformer m15705a() {
        return f27414a;
    }

    @Override // com.google.android.datatransport.Transformer
    public Object apply(Object obj) {
        byte[] bytes;
        bytes = DataTransportCrashlyticsReportSender.f27406a.m15929a((CrashlyticsReport) obj).getBytes(Charset.forName("UTF-8"));
        return bytes;
    }
}
