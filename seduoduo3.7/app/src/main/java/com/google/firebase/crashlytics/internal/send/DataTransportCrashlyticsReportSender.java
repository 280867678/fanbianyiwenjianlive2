package com.google.firebase.crashlytics.internal.send;

import android.content.Context;
import androidx.annotation.NonNull;
import com.google.android.datatransport.Encoding;
import com.google.android.datatransport.Event;
import com.google.android.datatransport.Transformer;
import com.google.android.datatransport.Transport;
import com.google.android.datatransport.cct.CCTDestination;
import com.google.android.datatransport.runtime.TransportRuntime;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.crashlytics.internal.common.CrashlyticsReportWithSessionId;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import com.google.firebase.crashlytics.internal.model.serialization.CrashlyticsReportJsonTransform;

/* loaded from: classes2.dex */
public class DataTransportCrashlyticsReportSender {

    /* renamed from: a */
    public static final CrashlyticsReportJsonTransform f27406a = new CrashlyticsReportJsonTransform();

    /* renamed from: b */
    public static final String f27407b = m15708a("hts/cahyiseot-agolai.o/1frlglgc/aclg", "tp:/rsltcrprsp.ogepscmv/ieo/eaybtho");

    /* renamed from: c */
    public static final String f27408c = m15708a("AzSBpY4F0rHiHFdinTvM", "IayrSTFL9eJ69YeSUO2");

    /* renamed from: d */
    public static final Transformer<CrashlyticsReport, byte[]> f27409d = DataTransportCrashlyticsReportSender$$Lambda$2.m15705a();

    /* renamed from: e */
    public final Transport<CrashlyticsReport> f27410e;

    /* renamed from: f */
    public final Transformer<CrashlyticsReport, byte[]> f27411f;

    public DataTransportCrashlyticsReportSender(Transport<CrashlyticsReport> transport, Transformer<CrashlyticsReport, byte[]> transformer) {
        this.f27410e = transport;
        this.f27411f = transformer;
    }

    /* renamed from: a */
    public static DataTransportCrashlyticsReportSender m15712a(Context context) {
        TransportRuntime.m31035a(context);
        return new DataTransportCrashlyticsReportSender(TransportRuntime.m31036a().m31030b(new CCTDestination(f27407b, f27408c)).mo31039a("FIREBASE_CRASHLYTICS_REPORT", CrashlyticsReport.class, Encoding.m31182a("json"), f27409d), f27409d);
    }

    @NonNull
    /* renamed from: a */
    public Task<CrashlyticsReportWithSessionId> m15710a(@NonNull CrashlyticsReportWithSessionId crashlyticsReportWithSessionId) {
        CrashlyticsReport a = crashlyticsReportWithSessionId.mo16301a();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.f27410e.mo31038a(Event.m31180a(a), DataTransportCrashlyticsReportSender$$Lambda$1.m15707a(taskCompletionSource, crashlyticsReportWithSessionId));
        return taskCompletionSource.m21889a();
    }

    /* renamed from: a */
    public static /* synthetic */ void m15711a(TaskCompletionSource taskCompletionSource, CrashlyticsReportWithSessionId crashlyticsReportWithSessionId, Exception exc) {
        if (exc != null) {
            taskCompletionSource.m21885b(exc);
        } else {
            taskCompletionSource.m21884b((TaskCompletionSource) crashlyticsReportWithSessionId);
        }
    }

    /* renamed from: a */
    public static String m15708a(String str, String str2) {
        int length = str.length() - str2.length();
        if (length < 0 || length > 1) {
            throw new IllegalArgumentException("Invalid input received");
        }
        StringBuilder sb = new StringBuilder(str.length() + str2.length());
        for (int i = 0; i < str.length(); i++) {
            sb.append(str.charAt(i));
            if (str2.length() > i) {
                sb.append(str2.charAt(i));
            }
        }
        return sb.toString();
    }
}
