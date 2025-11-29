package com.google.android.datatransport.runtime.scheduling.persistence;

import dagger.Module;
import dagger.Provides;

@Module
/* loaded from: classes.dex */
public abstract class EventStoreModule {
    @Provides
    /* renamed from: a */
    public static String m30919a() {
        return "com.google.android.datatransport.events";
    }

    @Provides
    /* renamed from: b */
    public static int m30918b() {
        return SchemaManager.f13675a;
    }

    @Provides
    /* renamed from: c */
    public static EventStoreConfig m30917c() {
        return EventStoreConfig.f13634a;
    }
}
