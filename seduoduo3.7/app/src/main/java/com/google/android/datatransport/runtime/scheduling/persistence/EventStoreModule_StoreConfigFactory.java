package com.google.android.datatransport.runtime.scheduling.persistence;

import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* loaded from: classes.dex */
public final class EventStoreModule_StoreConfigFactory implements Factory<EventStoreConfig> {

    /* renamed from: a */
    public static final EventStoreModule_StoreConfigFactory f13637a = new EventStoreModule_StoreConfigFactory();

    /* renamed from: a */
    public static EventStoreModule_StoreConfigFactory m30912a() {
        return f13637a;
    }

    /* renamed from: b */
    public static EventStoreConfig m30911b() {
        EventStoreConfig c = EventStoreModule.m30917c();
        Preconditions.m6125a(c, "Cannot return null from a non-@Nullable @Provides method");
        return c;
    }

    @Override // javax.inject.Provider
    public EventStoreConfig get() {
        return m30911b();
    }
}
