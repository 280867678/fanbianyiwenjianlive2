package com.google.firebase.crashlytics.internal.common;

import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import java.util.Comparator;

/* loaded from: classes2.dex */
public final /* synthetic */ class SessionReportingCoordinator$$Lambda$2 implements Comparator {

    /* renamed from: a */
    public static final SessionReportingCoordinator$$Lambda$2 f27051a = new SessionReportingCoordinator$$Lambda$2();

    /* renamed from: a */
    public static Comparator m16237a() {
        return f27051a;
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        int compareTo;
        compareTo = ((CrashlyticsReport.CustomAttribute) obj).mo16130b().compareTo(((CrashlyticsReport.CustomAttribute) obj2).mo16130b());
        return compareTo;
    }
}
