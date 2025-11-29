package com.jess.arms.p047di.module;

import android.app.Application;
import com.jess.arms.integration.cache.Cache;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* renamed from: com.jess.arms.di.module.GlobalConfigModule_ProvideCacheFactoryFactory */
/* loaded from: classes7.dex */
public final class GlobalConfigModule_ProvideCacheFactoryFactory implements Factory<Cache.Factory> {
    private final Provider<Application> applicationProvider;
    private final GlobalConfigModule module;

    public GlobalConfigModule_ProvideCacheFactoryFactory(GlobalConfigModule globalConfigModule, Provider<Application> provider) {
        this.module = globalConfigModule;
        this.applicationProvider = provider;
    }

    @Override // javax.inject.Provider
    public Cache.Factory get() {
        return provideInstance(this.module, this.applicationProvider);
    }

    public static Cache.Factory provideInstance(GlobalConfigModule globalConfigModule, Provider<Application> provider) {
        return proxyProvideCacheFactory(globalConfigModule, provider.get());
    }

    public static GlobalConfigModule_ProvideCacheFactoryFactory create(GlobalConfigModule globalConfigModule, Provider<Application> provider) {
        return new GlobalConfigModule_ProvideCacheFactoryFactory(globalConfigModule, provider);
    }

    public static Cache.Factory proxyProvideCacheFactory(GlobalConfigModule globalConfigModule, Application application) {
        return (Cache.Factory) Preconditions.checkNotNull(globalConfigModule.provideCacheFactory(application), "Cannot return null from a non-@Nullable @Provides method");
    }
}
