package com.jess.arms.di.module;

import androidx.annotation.Nullable;
import com.jess.arms.di.module.ClientModule.RetrofitConfiguration;
import dagger.internal.Factory;

public final class GlobalConfigModule_ProvideRetrofitConfigurationFactory implements Factory<RetrofitConfiguration> {
    private final GlobalConfigModule module;

    public GlobalConfigModule_ProvideRetrofitConfigurationFactory(GlobalConfigModule globalConfigModule) {
        this.module = globalConfigModule;
    }

    @Nullable
    public RetrofitConfiguration get() {
        return provideInstance(this.module);
    }

    @Nullable
    public static RetrofitConfiguration provideInstance(GlobalConfigModule globalConfigModule) {
        return proxyProvideRetrofitConfiguration(globalConfigModule);
    }

    public static GlobalConfigModule_ProvideRetrofitConfigurationFactory create(GlobalConfigModule globalConfigModule) {
        return new GlobalConfigModule_ProvideRetrofitConfigurationFactory(globalConfigModule);
    }

    @Nullable
    public static RetrofitConfiguration proxyProvideRetrofitConfiguration(GlobalConfigModule globalConfigModule) {
        return globalConfigModule.provideRetrofitConfiguration();
    }
}
