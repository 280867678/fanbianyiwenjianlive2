package com.google.android.datatransport.runtime.scheduling;

import com.google.android.datatransport.runtime.backends.BackendRegistry;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.WorkScheduler;
import com.google.android.datatransport.runtime.scheduling.persistence.EventStore;
import com.google.android.datatransport.runtime.synchronization.SynchronizationGuard;
import dagger.internal.Factory;
import java.util.concurrent.Executor;
import javax.inject.Provider;

/* loaded from: classes.dex */
public final class DefaultScheduler_Factory implements Factory<DefaultScheduler> {

    /* renamed from: a */
    public final Provider<Executor> f13547a;

    /* renamed from: b */
    public final Provider<BackendRegistry> f13548b;

    /* renamed from: c */
    public final Provider<WorkScheduler> f13549c;

    /* renamed from: d */
    public final Provider<EventStore> f13550d;

    /* renamed from: e */
    public final Provider<SynchronizationGuard> f13551e;

    public DefaultScheduler_Factory(Provider<Executor> provider, Provider<BackendRegistry> provider2, Provider<WorkScheduler> provider3, Provider<EventStore> provider4, Provider<SynchronizationGuard> provider5) {
        this.f13547a = provider;
        this.f13548b = provider2;
        this.f13549c = provider3;
        this.f13550d = provider4;
        this.f13551e = provider5;
    }

    /* renamed from: a */
    public static DefaultScheduler_Factory m30987a(Provider<Executor> provider, Provider<BackendRegistry> provider2, Provider<WorkScheduler> provider3, Provider<EventStore> provider4, Provider<SynchronizationGuard> provider5) {
        return new DefaultScheduler_Factory(provider, provider2, provider3, provider4, provider5);
    }

    @Override // javax.inject.Provider
    public DefaultScheduler get() {
        return new DefaultScheduler(this.f13547a.get(), this.f13548b.get(), this.f13549c.get(), this.f13550d.get(), this.f13551e.get());
    }
}
