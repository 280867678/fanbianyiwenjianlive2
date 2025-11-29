package com.google.android.datatransport.runtime.scheduling;

import com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig;
import com.google.android.datatransport.runtime.time.Clock;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* loaded from: classes.dex */
public final class SchedulingConfigModule_ConfigFactory implements Factory<SchedulerConfig> {

    /* renamed from: a */
    public final Provider<Clock> f13552a;

    public SchedulingConfigModule_ConfigFactory(Provider<Clock> provider) {
        this.f13552a = provider;
    }

    /* renamed from: a */
    public static SchedulingConfigModule_ConfigFactory m30983a(Provider<Clock> provider) {
        return new SchedulingConfigModule_ConfigFactory(provider);
    }

    /* renamed from: a */
    public static SchedulerConfig m30984a(Clock clock) {
        SchedulerConfig a = SchedulingConfigModule.m30985a(clock);
        Preconditions.m6125a(a, "Cannot return null from a non-@Nullable @Provides method");
        return a;
    }

    @Override // javax.inject.Provider
    public SchedulerConfig get() {
        return m30984a(this.f13552a.get());
    }
}
