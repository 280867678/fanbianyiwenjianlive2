package com.google.firebase.crashlytics.internal.persistence;

import java.io.File;
import java.io.FilenameFilter;

/* loaded from: classes2.dex */
public final /* synthetic */ class CrashlyticsReportPersistence$$Lambda$6 implements FilenameFilter {

    /* renamed from: a */
    public static final CrashlyticsReportPersistence$$Lambda$6 f27327a = new CrashlyticsReportPersistence$$Lambda$6();

    /* renamed from: a */
    public static FilenameFilter m15825a() {
        return f27327a;
    }

    @Override // java.io.FilenameFilter
    public boolean accept(File file, String str) {
        boolean startsWith;
        startsWith = str.startsWith("event");
        return startsWith;
    }
}
