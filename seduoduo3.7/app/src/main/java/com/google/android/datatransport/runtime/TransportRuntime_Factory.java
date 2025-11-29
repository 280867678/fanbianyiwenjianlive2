package com.google.android.datatransport.runtime;

import com.google.android.datatransport.runtime.scheduling.Scheduler;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.Uploader;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.WorkInitializer;
import com.google.android.datatransport.runtime.time.Clock;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes.dex */
public final class TransportRuntime_Factory implements Factory<TransportRuntime> {

    /* renamed from: a */
    public final Provider<Clock> f13502a;

    /* renamed from: b */
    public final Provider<Clock> f13503b;

    /* renamed from: c */
    public final Provider<Scheduler> f13504c;

    /* renamed from: d */
    public final Provider<Uploader> f13505d;

    /* renamed from: e */
    public final Provider<WorkInitializer> f13506e;

    public TransportRuntime_Factory(Provider<Clock> provider, Provider<Clock> provider2, Provider<Scheduler> provider3, Provider<Uploader> provider4, Provider<WorkInitializer> provider5) {
        this.f13502a = provider;
        this.f13503b = provider2;
        this.f13504c = provider3;
        this.f13505d = provider4;
        this.f13506e = provider5;
    }

    /* renamed from: a */
    public static TransportRuntime_Factory m31026a(Provider<Clock> provider, Provider<Clock> provider2, Provider<Scheduler> provider3, Provider<Uploader> provider4, Provider<WorkInitializer> provider5) {
        return new TransportRuntime_Factory(provider, provider2, provider3, provider4, provider5);
    }

    @Override // javax.inject.Provider
    public TransportRuntime get() {
        return new TransportRuntime(this.f13502a.get(), this.f13503b.get(), this.f13504c.get(), this.f13505d.get(), this.f13506e.get());
    }
}
