package com.google.android.datatransport.runtime.scheduling;

import android.content.Context;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.WorkScheduler;
import com.google.android.datatransport.runtime.scheduling.persistence.EventStore;
import com.google.android.datatransport.runtime.time.Clock;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* loaded from: classes.dex */
public final class SchedulingModule_WorkSchedulerFactory implements Factory<WorkScheduler> {

    /* renamed from: a */
    public final Provider<Context> f13553a;

    /* renamed from: b */
    public final Provider<EventStore> f13554b;

    /* renamed from: c */
    public final Provider<SchedulerConfig> f13555c;

    /* renamed from: d */
    public final Provider<Clock> f13556d;

    public SchedulingModule_WorkSchedulerFactory(Provider<Context> provider, Provider<EventStore> provider2, Provider<SchedulerConfig> provider3, Provider<Clock> provider4) {
        this.f13553a = provider;
        this.f13554b = provider2;
        this.f13555c = provider3;
        this.f13556d = provider4;
    }

    /* renamed from: a */
    public static SchedulingModule_WorkSchedulerFactory m30980a(Provider<Context> provider, Provider<EventStore> provider2, Provider<SchedulerConfig> provider3, Provider<Clock> provider4) {
        return new SchedulingModule_WorkSchedulerFactory(provider, provider2, provider3, provider4);
    }

    /* renamed from: a */
    public static WorkScheduler m30981a(Context context, EventStore eventStore, SchedulerConfig schedulerConfig, Clock clock) {
        WorkScheduler a = SchedulingModule.m30982a(context, eventStore, schedulerConfig, clock);
        Preconditions.m6125a(a, "Cannot return null from a non-@Nullable @Provides method");
        return a;
    }

    @Override // javax.inject.Provider
    public WorkScheduler get() {
        return m30981a(this.f13553a.get(), this.f13554b.get(), this.f13555c.get(), this.f13556d.get());
    }
}
