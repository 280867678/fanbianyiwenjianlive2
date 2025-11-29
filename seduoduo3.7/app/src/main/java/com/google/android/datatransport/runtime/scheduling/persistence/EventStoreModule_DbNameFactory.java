package com.google.android.datatransport.runtime.scheduling.persistence;

import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* loaded from: classes.dex */
public final class EventStoreModule_DbNameFactory implements Factory<String> {

    /* renamed from: a */
    public static final EventStoreModule_DbNameFactory f13635a = new EventStoreModule_DbNameFactory();

    /* renamed from: a */
    public static EventStoreModule_DbNameFactory m30916a() {
        return f13635a;
    }

    /* renamed from: b */
    public static String m30915b() {
        String a = EventStoreModule.m30919a();
        Preconditions.m6125a(a, "Cannot return null from a non-@Nullable @Provides method");
        return a;
    }

    @Override // javax.inject.Provider
    public String get() {
        return m30915b();
    }
}
