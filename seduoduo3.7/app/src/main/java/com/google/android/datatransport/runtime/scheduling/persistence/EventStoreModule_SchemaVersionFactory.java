package com.google.android.datatransport.runtime.scheduling.persistence;

import dagger.internal.Factory;

/* loaded from: classes.dex */
public final class EventStoreModule_SchemaVersionFactory implements Factory<Integer> {

    /* renamed from: a */
    public static final EventStoreModule_SchemaVersionFactory f13636a = new EventStoreModule_SchemaVersionFactory();

    /* renamed from: a */
    public static EventStoreModule_SchemaVersionFactory m30914a() {
        return f13636a;
    }

    /* renamed from: b */
    public static int m30913b() {
        return EventStoreModule.m30918b();
    }

    @Override // javax.inject.Provider
    public Integer get() {
        return Integer.valueOf(m30913b());
    }
}
