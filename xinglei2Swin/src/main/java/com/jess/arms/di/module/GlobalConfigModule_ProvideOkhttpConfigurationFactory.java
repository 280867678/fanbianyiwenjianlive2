package com.jess.arms.di.module;

import androidx.annotation.Nullable;
import com.jess.arms.di.module.ClientModule.OkhttpConfiguration;
import dagger.internal.Factory;

public final class GlobalConfigModule_ProvideOkhttpConfigurationFactory implements Factory<OkhttpConfiguration> {
    private final GlobalConfigModule module;

    public GlobalConfigModule_ProvideOkhttpConfigurationFactory(GlobalConfigModule globalConfigModule) {
        this.module = globalConfigModule;
    }

    @Nullable
    public OkhttpConfiguration get() {
        return provideInstance(this.module);
    }

    @Nullable
    public static OkhttpConfiguration provideInstance(GlobalConfigModule globalConfigModule) {
        return proxyProvideOkhttpConfiguration(globalConfigModule);
    }

    public static GlobalConfigModule_ProvideOkhttpConfigurationFactory create(GlobalConfigModule globalConfigModule) {
        return new GlobalConfigModule_ProvideOkhttpConfigurationFactory(globalConfigModule);
    }

    @Nullable
    public static OkhttpConfiguration proxyProvideOkhttpConfiguration(GlobalConfigModule globalConfigModule) {
        return globalConfigModule.provideOkhttpConfiguration();
    }
}
