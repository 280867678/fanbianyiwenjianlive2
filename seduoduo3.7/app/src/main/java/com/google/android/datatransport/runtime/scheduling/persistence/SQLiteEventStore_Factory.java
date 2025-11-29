package com.google.android.datatransport.runtime.scheduling.persistence;

import com.google.android.datatransport.runtime.time.Clock;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes.dex */
public final class SQLiteEventStore_Factory implements Factory<SQLiteEventStore> {

    /* renamed from: a */
    public final Provider<Clock> f13671a;

    /* renamed from: b */
    public final Provider<Clock> f13672b;

    /* renamed from: c */
    public final Provider<EventStoreConfig> f13673c;

    /* renamed from: d */
    public final Provider<SchemaManager> f13674d;

    public SQLiteEventStore_Factory(Provider<Clock> provider, Provider<Clock> provider2, Provider<EventStoreConfig> provider3, Provider<SchemaManager> provider4) {
        this.f13671a = provider;
        this.f13672b = provider2;
        this.f13673c = provider3;
        this.f13674d = provider4;
    }

    /* renamed from: a */
    public static SQLiteEventStore_Factory m30844a(Provider<Clock> provider, Provider<Clock> provider2, Provider<EventStoreConfig> provider3, Provider<SchemaManager> provider4) {
        return new SQLiteEventStore_Factory(provider, provider2, provider3, provider4);
    }

    @Override // javax.inject.Provider
    public SQLiteEventStore get() {
        return new SQLiteEventStore(this.f13671a.get(), this.f13672b.get(), this.f13673c.get(), this.f13674d.get());
    }
}
