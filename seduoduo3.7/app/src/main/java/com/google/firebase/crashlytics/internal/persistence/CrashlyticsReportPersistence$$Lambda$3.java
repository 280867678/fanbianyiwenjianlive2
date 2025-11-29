package com.google.firebase.crashlytics.internal.persistence;

import java.io.File;
import java.io.FilenameFilter;

/* loaded from: classes2.dex */
public final /* synthetic */ class CrashlyticsReportPersistence$$Lambda$3 implements FilenameFilter {

    /* renamed from: a */
    public static final CrashlyticsReportPersistence$$Lambda$3 f27324a = new CrashlyticsReportPersistence$$Lambda$3();

    /* renamed from: a */
    public static FilenameFilter m15828a() {
        return f27324a;
    }

    @Override // java.io.FilenameFilter
    public boolean accept(File file, String str) {
        boolean b;
        b = CrashlyticsReportPersistence.m15844b(file, str);
        return b;
    }
}
