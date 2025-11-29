package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import com.google.android.datatransport.runtime.synchronization.SynchronizationGuard;

/* loaded from: classes.dex */
public final /* synthetic */ class WorkInitializer$$Lambda$2 implements SynchronizationGuard.CriticalSection {

    /* renamed from: a */
    public final WorkInitializer f13616a;

    public WorkInitializer$$Lambda$2(WorkInitializer workInitializer) {
        this.f13616a = workInitializer;
    }

    /* renamed from: a */
    public static SynchronizationGuard.CriticalSection m30934a(WorkInitializer workInitializer) {
        return new WorkInitializer$$Lambda$2(workInitializer);
    }

    @Override // com.google.android.datatransport.runtime.synchronization.SynchronizationGuard.CriticalSection
    public Object execute() {
        return WorkInitializer.m30937a(this.f13616a);
    }
}
