package com.google.firebase.crashlytics.internal.send;

import com.google.android.datatransport.TransportScheduleCallback;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.crashlytics.internal.common.CrashlyticsReportWithSessionId;

/* loaded from: classes2.dex */
public final /* synthetic */ class DataTransportCrashlyticsReportSender$$Lambda$1 implements TransportScheduleCallback {

    /* renamed from: a */
    public final TaskCompletionSource f27412a;

    /* renamed from: b */
    public final CrashlyticsReportWithSessionId f27413b;

    public DataTransportCrashlyticsReportSender$$Lambda$1(TaskCompletionSource taskCompletionSource, CrashlyticsReportWithSessionId crashlyticsReportWithSessionId) {
        this.f27412a = taskCompletionSource;
        this.f27413b = crashlyticsReportWithSessionId;
    }

    /* renamed from: a */
    public static TransportScheduleCallback m15707a(TaskCompletionSource taskCompletionSource, CrashlyticsReportWithSessionId crashlyticsReportWithSessionId) {
        return new DataTransportCrashlyticsReportSender$$Lambda$1(taskCompletionSource, crashlyticsReportWithSessionId);
    }

    @Override // com.google.android.datatransport.TransportScheduleCallback
    /* renamed from: a */
    public void mo15706a(Exception exc) {
        DataTransportCrashlyticsReportSender.m15711a(this.f27412a, this.f27413b, exc);
    }
}
