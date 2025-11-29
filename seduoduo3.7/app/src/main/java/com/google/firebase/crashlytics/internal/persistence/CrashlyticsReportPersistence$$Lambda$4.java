package com.google.firebase.crashlytics.internal.persistence;

import java.io.File;
import java.util.Comparator;

/* loaded from: classes2.dex */
public final /* synthetic */ class CrashlyticsReportPersistence$$Lambda$4 implements Comparator {

    /* renamed from: a */
    public static final CrashlyticsReportPersistence$$Lambda$4 f27325a = new CrashlyticsReportPersistence$$Lambda$4();

    /* renamed from: a */
    public static Comparator m15827a() {
        return f27325a;
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        int c;
        c = CrashlyticsReportPersistence.m15839c((File) obj, (File) obj2);
        return c;
    }
}
