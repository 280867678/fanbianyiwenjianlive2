package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.content.Context;
import com.google.android.datatransport.runtime.backends.BackendRegistry;
import com.google.android.datatransport.runtime.scheduling.persistence.EventStore;
import com.google.android.datatransport.runtime.synchronization.SynchronizationGuard;
import com.google.android.datatransport.runtime.time.Clock;
import dagger.internal.Factory;
import java.util.concurrent.Executor;
import javax.inject.Provider;

/* loaded from: classes.dex */
public final class Uploader_Factory implements Factory<Uploader> {

    /* renamed from: a */
    public final Provider<Context> f13604a;

    /* renamed from: b */
    public final Provider<BackendRegistry> f13605b;

    /* renamed from: c */
    public final Provider<EventStore> f13606c;

    /* renamed from: d */
    public final Provider<WorkScheduler> f13607d;

    /* renamed from: e */
    public final Provider<Executor> f13608e;

    /* renamed from: f */
    public final Provider<SynchronizationGuard> f13609f;

    /* renamed from: g */
    public final Provider<Clock> f13610g;

    public Uploader_Factory(Provider<Context> provider, Provider<BackendRegistry> provider2, Provider<EventStore> provider3, Provider<WorkScheduler> provider4, Provider<Executor> provider5, Provider<SynchronizationGuard> provider6, Provider<Clock> provider7) {
        this.f13604a = provider;
        this.f13605b = provider2;
        this.f13606c = provider3;
        this.f13607d = provider4;
        this.f13608e = provider5;
        this.f13609f = provider6;
        this.f13610g = provider7;
    }

    /* renamed from: a */
    public static Uploader_Factory m30939a(Provider<Context> provider, Provider<BackendRegistry> provider2, Provider<EventStore> provider3, Provider<WorkScheduler> provider4, Provider<Executor> provider5, Provider<SynchronizationGuard> provider6, Provider<Clock> provider7) {
        return new Uploader_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    @Override // javax.inject.Provider
    public Uploader get() {
        return new Uploader(this.f13604a.get(), this.f13605b.get(), this.f13606c.get(), this.f13607d.get(), this.f13608e.get(), this.f13609f.get(), this.f13610g.get());
    }
}
