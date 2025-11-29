package com.google.firebase.crashlytics.internal.persistence;

import java.io.File;
import java.util.Comparator;

/* loaded from: classes2.dex */
public final /* synthetic */ class CrashlyticsReportPersistence$$Lambda$5 implements Comparator {

    /* renamed from: a */
    public static final CrashlyticsReportPersistence$$Lambda$5 f27326a = new CrashlyticsReportPersistence$$Lambda$5();

    /* renamed from: a */
    public static Comparator m15826a() {
        return f27326a;
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        int compareTo;
        compareTo = ((File) obj2).getName().compareTo(((File) obj).getName());
        return compareTo;
    }
}
