package com.google.firebase.crashlytics.internal.report.model;

import com.google.firebase.crashlytics.internal.Logger;
import com.google.firebase.crashlytics.internal.report.model.Report;
import java.io.File;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public class SessionReport implements Report {

    /* renamed from: a */
    public final File f27398a;

    /* renamed from: b */
    public final File[] f27399b;

    /* renamed from: c */
    public final Map<String, String> f27400c;

    public SessionReport(File file) {
        this(file, Collections.emptyMap());
    }

    @Override // com.google.firebase.crashlytics.internal.report.model.Report
    /* renamed from: a */
    public Map<String, String> mo15721a() {
        return Collections.unmodifiableMap(this.f27400c);
    }

    @Override // com.google.firebase.crashlytics.internal.report.model.Report
    /* renamed from: b */
    public String mo15720b() {
        String fileName = getFileName();
        return fileName.substring(0, fileName.lastIndexOf(46));
    }

    @Override // com.google.firebase.crashlytics.internal.report.model.Report
    /* renamed from: c */
    public File mo15719c() {
        return this.f27398a;
    }

    @Override // com.google.firebase.crashlytics.internal.report.model.Report
    /* renamed from: d */
    public File[] mo15718d() {
        return this.f27399b;
    }

    @Override // com.google.firebase.crashlytics.internal.report.model.Report
    public String getFileName() {
        return mo15719c().getName();
    }

    @Override // com.google.firebase.crashlytics.internal.report.model.Report
    public Report.Type getType() {
        return Report.Type.JAVA;
    }

    @Override // com.google.firebase.crashlytics.internal.report.model.Report
    public void remove() {
        Logger a = Logger.m16548a();
        a.m16546a("Removing report at " + this.f27398a.getPath());
        this.f27398a.delete();
    }

    public SessionReport(File file, Map<String, String> map) {
        this.f27398a = file;
        this.f27399b = new File[]{file};
        this.f27400c = new HashMap(map);
    }
}
