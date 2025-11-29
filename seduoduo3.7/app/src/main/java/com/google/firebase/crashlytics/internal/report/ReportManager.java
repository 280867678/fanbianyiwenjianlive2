package com.google.firebase.crashlytics.internal.report;

import com.google.firebase.crashlytics.internal.Logger;
import com.google.firebase.crashlytics.internal.report.ReportUploader;
import com.google.firebase.crashlytics.internal.report.model.NativeSessionReport;
import com.google.firebase.crashlytics.internal.report.model.Report;
import com.google.firebase.crashlytics.internal.report.model.SessionReport;
import java.io.File;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes2.dex */
public class ReportManager {

    /* renamed from: a */
    public final ReportUploader.ReportFilesProvider f27379a;

    public ReportManager(ReportUploader.ReportFilesProvider reportFilesProvider) {
        this.f27379a = reportFilesProvider;
    }

    /* renamed from: a */
    public boolean m15736a() {
        File[] b = this.f27379a.mo15724b();
        File[] a = this.f27379a.mo15725a();
        if (b == null || b.length <= 0) {
            return a != null && a.length > 0;
        }
        return true;
    }

    /* renamed from: b */
    public List<Report> m15733b() {
        Logger.m16548a().m16546a("Checking for crash reports...");
        File[] b = this.f27379a.mo15724b();
        File[] a = this.f27379a.mo15725a();
        LinkedList linkedList = new LinkedList();
        if (b != null) {
            for (File file : b) {
                Logger.m16548a().m16546a("Found crash report " + file.getPath());
                linkedList.add(new SessionReport(file));
            }
        }
        if (a != null) {
            for (File file2 : a) {
                linkedList.add(new NativeSessionReport(file2));
            }
        }
        if (linkedList.isEmpty()) {
            Logger.m16548a().m16546a("No reports found.");
        }
        return linkedList;
    }

    /* renamed from: a */
    public void m15735a(Report report) {
        report.remove();
    }

    /* renamed from: a */
    public void m15734a(List<Report> list) {
        for (Report report : list) {
            m15735a(report);
        }
    }
}
