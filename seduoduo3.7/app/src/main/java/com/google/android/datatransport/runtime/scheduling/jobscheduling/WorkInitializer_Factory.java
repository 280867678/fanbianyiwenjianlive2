package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import com.google.android.datatransport.runtime.scheduling.persistence.EventStore;
import com.google.android.datatransport.runtime.synchronization.SynchronizationGuard;
import dagger.internal.Factory;
import java.util.concurrent.Executor;
import javax.inject.Provider;

/* loaded from: classes.dex */
public final class WorkInitializer_Factory implements Factory<WorkInitializer> {

    /* renamed from: a */
    public final Provider<Executor> f13617a;

    /* renamed from: b */
    public final Provider<EventStore> f13618b;

    /* renamed from: c */
    public final Provider<WorkScheduler> f13619c;

    /* renamed from: d */
    public final Provider<SynchronizationGuard> f13620d;

    public WorkInitializer_Factory(Provider<Executor> provider, Provider<EventStore> provider2, Provider<WorkScheduler> provider3, Provider<SynchronizationGuard> provider4) {
        this.f13617a = provider;
        this.f13618b = provider2;
        this.f13619c = provider3;
        this.f13620d = provider4;
    }

    /* renamed from: a */
    public static WorkInitializer_Factory m30933a(Provider<Executor> provider, Provider<EventStore> provider2, Provider<WorkScheduler> provider3, Provider<SynchronizationGuard> provider4) {
        return new WorkInitializer_Factory(provider, provider2, provider3, provider4);
    }

    @Override // javax.inject.Provider
    public WorkInitializer get() {
        return new WorkInitializer(this.f13617a.get(), this.f13618b.get(), this.f13619c.get(), this.f13620d.get());
    }
}
