package com.google.firebase.crashlytics.internal.persistence;

import java.io.File;
import java.io.FilenameFilter;

/* loaded from: classes2.dex */
public final /* synthetic */ class CrashlyticsReportPersistence$$Lambda$1 implements FilenameFilter {

    /* renamed from: a */
    public final String f27322a;

    public CrashlyticsReportPersistence$$Lambda$1(String str) {
        this.f27322a = str;
    }

    /* renamed from: a */
    public static FilenameFilter m15830a(String str) {
        return new CrashlyticsReportPersistence$$Lambda$1(str);
    }

    @Override // java.io.FilenameFilter
    public boolean accept(File file, String str) {
        boolean startsWith;
        startsWith = str.startsWith(this.f27322a);
        return startsWith;
    }
}
