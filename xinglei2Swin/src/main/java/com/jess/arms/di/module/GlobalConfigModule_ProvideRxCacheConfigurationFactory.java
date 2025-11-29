package com.jess.arms.di.module;

import androidx.annotation.Nullable;
import com.jess.arms.di.module.ClientModule.RxCacheConfiguration;
import dagger.internal.Factory;

public final class GlobalConfigModule_ProvideRxCacheConfigurationFactory implements Factory<RxCacheConfiguration> {
    private final GlobalConfigModule module;

    public GlobalConfigModule_ProvideRxCacheConfigurationFactory(GlobalConfigModule globalConfigModule) {
        this.module = globalConfigModule;
    }

    @Nullable
    public RxCacheConfiguration get() {
        return provideInstance(this.module);
    }

    @Nullable
    public static RxCacheConfiguration provideInstance(GlobalConfigModule globalConfigModule) {
        return proxyProvideRxCacheConfiguration(globalConfigModule);
    }

    public static GlobalConfigModule_ProvideRxCacheConfigurationFactory create(GlobalConfigModule globalConfigModule) {
        return new GlobalConfigModule_ProvideRxCacheConfigurationFactory(globalConfigModule);
    }

    @Nullable
    public static RxCacheConfiguration proxyProvideRxCacheConfiguration(GlobalConfigModule globalConfigModule) {
        return globalConfigModule.provideRxCacheConfiguration();
    }
}
