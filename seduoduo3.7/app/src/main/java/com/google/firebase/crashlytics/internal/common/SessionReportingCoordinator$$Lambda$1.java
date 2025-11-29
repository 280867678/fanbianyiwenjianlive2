package com.google.firebase.crashlytics.internal.common;

import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;

/* loaded from: classes2.dex */
public final /* synthetic */ class SessionReportingCoordinator$$Lambda$1 implements Continuation {

    /* renamed from: a */
    public final SessionReportingCoordinator f27050a;

    public SessionReportingCoordinator$$Lambda$1(SessionReportingCoordinator sessionReportingCoordinator) {
        this.f27050a = sessionReportingCoordinator;
    }

    /* renamed from: a */
    public static Continuation m16238a(SessionReportingCoordinator sessionReportingCoordinator) {
        return new SessionReportingCoordinator$$Lambda$1(sessionReportingCoordinator);
    }

    @Override // com.google.android.gms.tasks.Continuation
    /* renamed from: a */
    public Object mo16221a(Task task) {
        boolean a;
        a = this.f27050a.m16250a(task);
        return Boolean.valueOf(a);
    }
}
