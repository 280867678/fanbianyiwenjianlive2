package com.google.android.datatransport.runtime.backends;

import android.content.Context;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes.dex */
public final class MetadataBackendRegistry_Factory implements Factory<MetadataBackendRegistry> {

    /* renamed from: a */
    public final Provider<Context> f13532a;

    /* renamed from: b */
    public final Provider<CreationContextFactory> f13533b;

    public MetadataBackendRegistry_Factory(Provider<Context> provider, Provider<CreationContextFactory> provider2) {
        this.f13532a = provider;
        this.f13533b = provider2;
    }

    /* renamed from: a */
    public static MetadataBackendRegistry_Factory m31002a(Provider<Context> provider, Provider<CreationContextFactory> provider2) {
        return new MetadataBackendRegistry_Factory(provider, provider2);
    }

    @Override // javax.inject.Provider
    public MetadataBackendRegistry get() {
        return new MetadataBackendRegistry(this.f13532a.get(), this.f13533b.get());
    }
}
