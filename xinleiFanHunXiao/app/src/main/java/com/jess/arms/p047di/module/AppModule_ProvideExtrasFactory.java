package com.jess.arms.p047di.module;

import com.jess.arms.integration.cache.Cache;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* renamed from: com.jess.arms.di.module.AppModule_ProvideExtrasFactory */
/* loaded from: classes7.dex */
public final class AppModule_ProvideExtrasFactory implements Factory<Cache<String, Object>> {
    private final Provider<Cache.Factory> cacheFactoryProvider;

    public AppModule_ProvideExtrasFactory(Provider<Cache.Factory> provider) {
        this.cacheFactoryProvider = provider;
    }

    @Override // javax.inject.Provider
    public Cache<String, Object> get() {
        return provideInstance(this.cacheFactoryProvider);
    }

    public static Cache<String, Object> provideInstance(Provider<Cache.Factory> provider) {
        return proxyProvideExtras(provider.get());
    }

    public static AppModule_ProvideExtrasFactory create(Provider<Cache.Factory> provider) {
        return new AppModule_ProvideExtrasFactory(provider);
    }

    public static Cache<String, Object> proxyProvideExtras(Cache.Factory factory) {
        return (Cache) Preconditions.checkNotNull(AppModule.provideExtras(factory), "Cannot return null from a non-@Nullable @Provides method");
    }
}
