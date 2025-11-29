package com.crashlytics.android.core;

import com.crashlytics.android.core.Report;
import io.fabric.sdk.android.AbstractC17571l;
import io.fabric.sdk.android.C17558d;
import java.io.File;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.crashlytics.android.core.as */
/* loaded from: classes2.dex */
class C4215as implements Report {

    /* renamed from: a */
    private final File f12338a;

    /* renamed from: b */
    private final File[] f12339b;

    /* renamed from: c */
    private final Map<String, String> f12340c;

    public C4215as(File file) {
        this(file, Collections.emptyMap());
    }

    public C4215as(File file, Map<String, String> map) {
        this.f12338a = file;
        this.f12339b = new File[]{file};
        this.f12340c = new HashMap(map);
        if (this.f12338a.length() == 0) {
            this.f12340c.putAll(C4208aq.f12324a);
        }
    }

    @Override // com.crashlytics.android.core.Report
    /* renamed from: c */
    public File mo56511c() {
        return this.f12338a;
    }

    @Override // com.crashlytics.android.core.Report
    /* renamed from: d */
    public File[] mo56510d() {
        return this.f12339b;
    }

    @Override // com.crashlytics.android.core.Report
    /* renamed from: a */
    public String mo56513a() {
        return mo56511c().getName();
    }

    @Override // com.crashlytics.android.core.Report
    /* renamed from: b */
    public String mo56512b() {
        String a = mo56513a();
        return a.substring(0, a.lastIndexOf(46));
    }

    @Override // com.crashlytics.android.core.Report
    /* renamed from: e */
    public Map<String, String> mo56509e() {
        return Collections.unmodifiableMap(this.f12340c);
    }

    @Override // com.crashlytics.android.core.Report
    /* renamed from: f */
    public void mo56508f() {
        AbstractC17571l i = C17558d.m18063i();
        i.mo18001a(C4287m.f12538a, "Removing report at " + this.f12338a.getPath());
        this.f12338a.delete();
    }

    @Override // com.crashlytics.android.core.Report
    /* renamed from: g */
    public Report.Type mo56507g() {
        return Report.Type.JAVA;
    }
}
