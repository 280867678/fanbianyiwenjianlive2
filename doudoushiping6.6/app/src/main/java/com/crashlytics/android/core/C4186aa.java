package com.crashlytics.android.core;

import com.crashlytics.android.core.Report;
import io.fabric.sdk.android.C17558d;
import java.io.File;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.crashlytics.android.core.aa */
/* loaded from: classes2.dex */
class C4186aa implements Report {

    /* renamed from: a */
    private final File[] f12264a;

    /* renamed from: b */
    private final Map<String, String> f12265b = new HashMap(C4208aq.f12324a);

    /* renamed from: c */
    private final String f12266c;

    public C4186aa(String str, File[] fileArr) {
        this.f12264a = fileArr;
        this.f12266c = str;
    }

    @Override // com.crashlytics.android.core.Report
    /* renamed from: a */
    public String mo56513a() {
        return this.f12264a[0].getName();
    }

    @Override // com.crashlytics.android.core.Report
    /* renamed from: b */
    public String mo56512b() {
        return this.f12266c;
    }

    @Override // com.crashlytics.android.core.Report
    /* renamed from: c */
    public File mo56511c() {
        return this.f12264a[0];
    }

    @Override // com.crashlytics.android.core.Report
    /* renamed from: d */
    public File[] mo56510d() {
        return this.f12264a;
    }

    @Override // com.crashlytics.android.core.Report
    /* renamed from: e */
    public Map<String, String> mo56509e() {
        return Collections.unmodifiableMap(this.f12265b);
    }

    @Override // com.crashlytics.android.core.Report
    /* renamed from: f */
    public void mo56508f() {
        File[] fileArr;
        for (File file : this.f12264a) {
            C17558d.m18063i().mo18001a(C4287m.f12538a, "Removing invalid report file at " + file.getPath());
            file.delete();
        }
    }

    @Override // com.crashlytics.android.core.Report
    /* renamed from: g */
    public Report.Type mo56507g() {
        return Report.Type.JAVA;
    }
}
