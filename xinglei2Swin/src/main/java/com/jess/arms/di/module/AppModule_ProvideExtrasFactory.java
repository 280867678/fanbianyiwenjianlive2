package com.jess.arms.di.module;

import com.jess.arms.integration.cache.Cache;
import com.jess.arms.integration.cache.Cache$Factory;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

public final class AppModule_ProvideExtrasFactory implements Factory<Cache<String, Object>> {
    private final Provider<Cache$Factory> cacheFactoryProvider;

    public AppModule_ProvideExtrasFactory(Provider<Cache$Factory> provider) {
        this.cacheFactoryProvider = provider;
    }

    public Cache<String, Object> get() {
        return provideInstance(this.cacheFactoryProvider);
    }

    public static Cache<String, Object> provideInstance(Provider<Cache$Factory> provider) {
        return proxyProvideExtras((Cache$Factory) provider.get());
    }

    public static AppModule_ProvideExtrasFactory create(Provider<Cache$Factory> provider) {
        return new AppModule_ProvideExtrasFactory(provider);
    }

    public static Cache<String, Object> proxyProvideExtras(Cache$Factory cache$Factory) {
        return (Cache) Preconditions.checkNotNull(AppModule.provideExtras(cache$Factory), "Cannot return null from a non-@Nullable @Provides method");
    }
}
