package com.google.android.datatransport.runtime.time;

import dagger.Module;
import dagger.Provides;

@Module
/* loaded from: classes.dex */
public abstract class TimeModule {
    @Provides
    @WallTime
    /* renamed from: a */
    public static Clock m30829a() {
        return new WallTimeClock();
    }

    @Provides
    @Monotonic
    /* renamed from: b */
    public static Clock m30828b() {
        return new UptimeClock();
    }
}
