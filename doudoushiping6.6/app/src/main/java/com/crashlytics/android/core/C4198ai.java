package com.crashlytics.android.core;

import com.crashlytics.android.core.Report;
import io.fabric.sdk.android.C17558d;
import java.io.File;
import java.util.Map;

/* renamed from: com.crashlytics.android.core.ai */
/* loaded from: classes2.dex */
class C4198ai implements Report {

    /* renamed from: a */
    private final File f12303a;

    @Override // com.crashlytics.android.core.Report
    /* renamed from: a */
    public String mo56513a() {
        return null;
    }

    @Override // com.crashlytics.android.core.Report
    /* renamed from: c */
    public File mo56511c() {
        return null;
    }

    @Override // com.crashlytics.android.core.Report
    /* renamed from: e */
    public Map<String, String> mo56509e() {
        return null;
    }

    public C4198ai(File file) {
        this.f12303a = file;
    }

    @Override // com.crashlytics.android.core.Report
    /* renamed from: f */
    public void mo56508f() {
        File[] d;
        for (File file : mo56510d()) {
            C17558d.m18063i().mo18001a(C4287m.f12538a, "Removing native report file at " + file.getPath());
            file.delete();
        }
        C17558d.m18063i().mo18001a(C4287m.f12538a, "Removing native report directory at " + this.f12303a);
        this.f12303a.delete();
    }

    @Override // com.crashlytics.android.core.Report
    /* renamed from: b */
    public String mo56512b() {
        return this.f12303a.getName();
    }

    @Override // com.crashlytics.android.core.Report
    /* renamed from: d */
    public File[] mo56510d() {
        return this.f12303a.listFiles();
    }

    @Override // com.crashlytics.android.core.Report
    /* renamed from: g */
    public Report.Type mo56507g() {
        return Report.Type.NATIVE;
    }
}
