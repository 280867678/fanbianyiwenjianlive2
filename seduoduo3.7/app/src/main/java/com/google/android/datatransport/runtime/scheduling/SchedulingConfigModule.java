package com.google.android.datatransport.runtime.scheduling;

import com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig;
import com.google.android.datatransport.runtime.time.Clock;
import com.google.android.datatransport.runtime.time.WallTime;
import dagger.Module;
import dagger.Provides;

@Module
/* loaded from: classes.dex */
public abstract class SchedulingConfigModule {
    @Provides
    /* renamed from: a */
    public static SchedulerConfig m30985a(@WallTime Clock clock) {
        return SchedulerConfig.m30967a(clock);
    }
}
