package com.google.firebase.crashlytics.internal.report.model;

import com.google.firebase.crashlytics.internal.Logger;
import com.google.firebase.crashlytics.internal.report.model.Report;
import java.io.File;
import java.util.Map;

/* loaded from: classes2.dex */
public class NativeSessionReport implements Report {

    /* renamed from: a */
    public final File f27394a;

    public NativeSessionReport(File file) {
        this.f27394a = file;
    }

    @Override // com.google.firebase.crashlytics.internal.report.model.Report
    /* renamed from: a */
    public Map<String, String> mo15721a() {
        return null;
    }

    @Override // com.google.firebase.crashlytics.internal.report.model.Report
    /* renamed from: b */
    public String mo15720b() {
        return this.f27394a.getName();
    }

    @Override // com.google.firebase.crashlytics.internal.report.model.Report
    /* renamed from: c */
    public File mo15719c() {
        return null;
    }

    @Override // com.google.firebase.crashlytics.internal.report.model.Report
    /* renamed from: d */
    public File[] mo15718d() {
        return this.f27394a.listFiles();
    }

    @Override // com.google.firebase.crashlytics.internal.report.model.Report
    public String getFileName() {
        return null;
    }

    @Override // com.google.firebase.crashlytics.internal.report.model.Report
    public Report.Type getType() {
        return Report.Type.NATIVE;
    }

    @Override // com.google.firebase.crashlytics.internal.report.model.Report
    public void remove() {
        File[] d;
        for (File file : mo15718d()) {
            Logger.m16548a().m16546a("Removing native report file at " + file.getPath());
            file.delete();
        }
        Logger.m16548a().m16546a("Removing native report directory at " + this.f27394a);
        this.f27394a.delete();
    }
}
