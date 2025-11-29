package com.google.android.datatransport.runtime.scheduling.persistence;

import android.content.Context;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes.dex */
public final class SchemaManager_Factory implements Factory<SchemaManager> {

    /* renamed from: a */
    public final Provider<Context> f13687a;

    /* renamed from: b */
    public final Provider<String> f13688b;

    /* renamed from: c */
    public final Provider<Integer> f13689c;

    public SchemaManager_Factory(Provider<Context> provider, Provider<String> provider2, Provider<Integer> provider3) {
        this.f13687a = provider;
        this.f13688b = provider2;
        this.f13689c = provider3;
    }

    /* renamed from: a */
    public static SchemaManager_Factory m30831a(Provider<Context> provider, Provider<String> provider2, Provider<Integer> provider3) {
        return new SchemaManager_Factory(provider, provider2, provider3);
    }

    @Override // javax.inject.Provider
    public SchemaManager get() {
        return new SchemaManager(this.f13687a.get(), this.f13688b.get(), this.f13689c.get().intValue());
    }
}
