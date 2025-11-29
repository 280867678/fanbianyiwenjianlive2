package com.google.firebase.crashlytics.internal.report;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.firebase.crashlytics.internal.Logger;
import com.google.firebase.crashlytics.internal.common.BackgroundPriorityRunnable;
import com.google.firebase.crashlytics.internal.common.DataTransportState;
import com.google.firebase.crashlytics.internal.report.model.Report;
import com.google.firebase.crashlytics.internal.report.network.CreateReportSpiCall;
import com.google.firebase.crashlytics.internal.settings.model.AppSettingsData;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class ReportUploader {

    /* renamed from: a */
    public static final short[] f27380a = {10, 20, 30, 60, 120, 300};

    /* renamed from: b */
    public final CreateReportSpiCall f27381b;
    @Nullable

    /* renamed from: c */
    public final String f27382c;

    /* renamed from: d */
    public final String f27383d;

    /* renamed from: e */
    public final DataTransportState f27384e;

    /* renamed from: f */
    public final ReportManager f27385f;

    /* renamed from: g */
    public final HandlingExceptionCheck f27386g;

    /* renamed from: h */
    public Thread f27387h;

    /* loaded from: classes2.dex */
    public interface HandlingExceptionCheck {
        /* renamed from: a */
        boolean mo15727a();
    }

    /* loaded from: classes2.dex */
    public interface Provider {
        /* renamed from: a */
        ReportUploader mo15726a(@NonNull AppSettingsData appSettingsData);
    }

    /* loaded from: classes2.dex */
    public interface ReportFilesProvider {
        /* renamed from: a */
        File[] mo15725a();

        /* renamed from: b */
        File[] mo15724b();
    }

    public ReportUploader(@Nullable String str, String str2, DataTransportState dataTransportState, ReportManager reportManager, CreateReportSpiCall createReportSpiCall, HandlingExceptionCheck handlingExceptionCheck) {
        if (createReportSpiCall != null) {
            this.f27381b = createReportSpiCall;
            this.f27382c = str;
            this.f27383d = str2;
            this.f27384e = dataTransportState;
            this.f27385f = reportManager;
            this.f27386g = handlingExceptionCheck;
            return;
        }
        throw new IllegalArgumentException("createReportCall must not be null.");
    }

    /* loaded from: classes2.dex */
    private class Worker extends BackgroundPriorityRunnable {

        /* renamed from: a */
        public final List<Report> f27388a;

        /* renamed from: b */
        public final boolean f27389b;

        /* renamed from: c */
        public final float f27390c;

        public Worker(List<Report> list, boolean z, float f) {
            this.f27388a = list;
            this.f27389b = z;
            this.f27390c = f;
        }

        @Override // com.google.firebase.crashlytics.internal.common.BackgroundPriorityRunnable
        /* renamed from: a */
        public void mo15723a() {
            try {
                m15722a(this.f27388a, this.f27389b);
            } catch (Exception e) {
                Logger.m16548a().m16543b("An unexpected error occurred while attempting to upload crash reports.", e);
            }
            ReportUploader.this.f27387h = null;
        }

        /* renamed from: a */
        public final void m15722a(List<Report> list, boolean z) {
            float f;
            Logger.m16548a().m16546a("Starting report processing in " + this.f27390c + " second(s)...");
            if (this.f27390c > 0.0f) {
                try {
                    Thread.sleep(f * 1000.0f);
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }
            if (!ReportUploader.this.f27386g.mo15727a()) {
                int i = 0;
                while (list.size() > 0 && !ReportUploader.this.f27386g.mo15727a()) {
                    Logger.m16548a().m16546a("Attempting to send " + list.size() + " report(s)");
                    ArrayList arrayList = new ArrayList();
                    for (Report report : list) {
                        if (!ReportUploader.this.m15729a(report, z)) {
                            arrayList.add(report);
                        }
                    }
                    if (arrayList.size() > 0) {
                        i++;
                        long j = ReportUploader.f27380a[Math.min(i, ReportUploader.f27380a.length - 1)];
                        Logger.m16548a().m16546a("Report submission: scheduling delayed retry in " + j + " seconds");
                        try {
                            Thread.sleep(j * 1000);
                        } catch (InterruptedException unused2) {
                            Thread.currentThread().interrupt();
                            return;
                        }
                    }
                    list = arrayList;
                }
            }
        }
    }

    /* renamed from: a */
    public synchronized void m15728a(List<Report> list, boolean z, float f) {
        if (this.f27387h != null) {
            Logger.m16548a().m16546a("Report upload has already been started.");
            return;
        }
        this.f27387h = new Thread(new Worker(list, z, f), "Crashlytics Report Uploader");
        this.f27387h.start();
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0062 A[Catch: Exception -> 0x0069, TRY_LEAVE, TryCatch #0 {Exception -> 0x0069, blocks: (B:3:0x0001, B:5:0x0011, B:6:0x001b, B:8:0x0021, B:10:0x0029, B:12:0x0034, B:16:0x004f, B:18:0x0062), top: B:23:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean m15729a(com.google.firebase.crashlytics.internal.report.model.Report r6, boolean r7) {
        /*
            r5 = this;
            r0 = 0
            com.google.firebase.crashlytics.internal.report.model.CreateReportRequest r1 = new com.google.firebase.crashlytics.internal.report.model.CreateReportRequest     // Catch: java.lang.Exception -> L69
            java.lang.String r2 = r5.f27382c     // Catch: java.lang.Exception -> L69
            java.lang.String r3 = r5.f27383d     // Catch: java.lang.Exception -> L69
            r1.<init>(r2, r3, r6)     // Catch: java.lang.Exception -> L69
            com.google.firebase.crashlytics.internal.common.DataTransportState r2 = r5.f27384e     // Catch: java.lang.Exception -> L69
            com.google.firebase.crashlytics.internal.common.DataTransportState r3 = com.google.firebase.crashlytics.internal.common.DataTransportState.ALL     // Catch: java.lang.Exception -> L69
            r4 = 1
            if (r2 != r3) goto L1b
            com.google.firebase.crashlytics.internal.Logger r7 = com.google.firebase.crashlytics.internal.Logger.m16548a()     // Catch: java.lang.Exception -> L69
            java.lang.String r1 = "Send to Reports Endpoint disabled. Removing Reports Endpoint report."
            r7.m16546a(r1)     // Catch: java.lang.Exception -> L69
            goto L32
        L1b:
            com.google.firebase.crashlytics.internal.common.DataTransportState r2 = r5.f27384e     // Catch: java.lang.Exception -> L69
            com.google.firebase.crashlytics.internal.common.DataTransportState r3 = com.google.firebase.crashlytics.internal.common.DataTransportState.JAVA_ONLY     // Catch: java.lang.Exception -> L69
            if (r2 != r3) goto L34
            com.google.firebase.crashlytics.internal.report.model.Report$Type r2 = r6.getType()     // Catch: java.lang.Exception -> L69
            com.google.firebase.crashlytics.internal.report.model.Report$Type r3 = com.google.firebase.crashlytics.internal.report.model.Report.Type.JAVA     // Catch: java.lang.Exception -> L69
            if (r2 != r3) goto L34
            com.google.firebase.crashlytics.internal.Logger r7 = com.google.firebase.crashlytics.internal.Logger.m16548a()     // Catch: java.lang.Exception -> L69
            java.lang.String r1 = "Send to Reports Endpoint for non-native reports disabled. Removing Reports Uploader report."
            r7.m16546a(r1)     // Catch: java.lang.Exception -> L69
        L32:
            r7 = 1
            goto L60
        L34:
            com.google.firebase.crashlytics.internal.report.network.CreateReportSpiCall r2 = r5.f27381b     // Catch: java.lang.Exception -> L69
            boolean r7 = r2.mo15713a(r1, r7)     // Catch: java.lang.Exception -> L69
            com.google.firebase.crashlytics.internal.Logger r1 = com.google.firebase.crashlytics.internal.Logger.m16548a()     // Catch: java.lang.Exception -> L69
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L69
            r2.<init>()     // Catch: java.lang.Exception -> L69
            java.lang.String r3 = "Crashlytics Reports Endpoint upload "
            r2.append(r3)     // Catch: java.lang.Exception -> L69
            if (r7 == 0) goto L4d
            java.lang.String r3 = "complete: "
            goto L4f
        L4d:
            java.lang.String r3 = "FAILED: "
        L4f:
            r2.append(r3)     // Catch: java.lang.Exception -> L69
            java.lang.String r3 = r6.mo15720b()     // Catch: java.lang.Exception -> L69
            r2.append(r3)     // Catch: java.lang.Exception -> L69
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Exception -> L69
            r1.m16542c(r2)     // Catch: java.lang.Exception -> L69
        L60:
            if (r7 == 0) goto L82
            com.google.firebase.crashlytics.internal.report.ReportManager r7 = r5.f27385f     // Catch: java.lang.Exception -> L69
            r7.m15735a(r6)     // Catch: java.lang.Exception -> L69
            r0 = 1
            goto L82
        L69:
            r7 = move-exception
            com.google.firebase.crashlytics.internal.Logger r1 = com.google.firebase.crashlytics.internal.Logger.m16548a()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "Error occurred sending report "
            r2.append(r3)
            r2.append(r6)
            java.lang.String r6 = r2.toString()
            r1.m16543b(r6, r7)
        L82:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.crashlytics.internal.report.ReportUploader.m15729a(com.google.firebase.crashlytics.internal.report.model.Report, boolean):boolean");
    }
}
