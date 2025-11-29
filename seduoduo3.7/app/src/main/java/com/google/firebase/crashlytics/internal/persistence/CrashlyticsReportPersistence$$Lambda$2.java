package com.google.firebase.crashlytics.internal.persistence;

import java.io.File;
import java.io.FileFilter;

/* loaded from: classes2.dex */
public final /* synthetic */ class CrashlyticsReportPersistence$$Lambda$2 implements FileFilter {

    /* renamed from: a */
    public final String f27323a;

    public CrashlyticsReportPersistence$$Lambda$2(String str) {
        this.f27323a = str;
    }

    /* renamed from: a */
    public static FileFilter m15829a(String str) {
        return new CrashlyticsReportPersistence$$Lambda$2(str);
    }

    @Override // java.io.FileFilter
    public boolean accept(File file) {
        return CrashlyticsReportPersistence.m15852a(this.f27323a, file);
    }
}
