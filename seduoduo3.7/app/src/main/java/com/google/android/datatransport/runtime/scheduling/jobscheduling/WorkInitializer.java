package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import com.google.android.datatransport.runtime.TransportContext;
import com.google.android.datatransport.runtime.scheduling.persistence.EventStore;
import com.google.android.datatransport.runtime.synchronization.SynchronizationGuard;
import java.util.concurrent.Executor;
import javax.inject.Inject;

/* loaded from: classes.dex */
public class WorkInitializer {

    /* renamed from: a */
    public final Executor f13611a;

    /* renamed from: b */
    public final EventStore f13612b;

    /* renamed from: c */
    public final WorkScheduler f13613c;

    /* renamed from: d */
    public final SynchronizationGuard f13614d;

    @Inject
    public WorkInitializer(Executor executor, EventStore eventStore, WorkScheduler workScheduler, SynchronizationGuard synchronizationGuard) {
        this.f13611a = executor;
        this.f13612b = eventStore;
        this.f13613c = workScheduler;
        this.f13614d = synchronizationGuard;
    }

    /* renamed from: a */
    public void m30938a() {
        this.f13611a.execute(WorkInitializer$$Lambda$1.m30935a(this));
    }

    /* renamed from: a */
    public static /* synthetic */ Object m30937a(WorkInitializer workInitializer) {
        for (TransportContext transportContext : workInitializer.f13612b.mo30905Q()) {
            workInitializer.f13613c.mo30932a(transportContext, 1);
        }
        return null;
    }
}
