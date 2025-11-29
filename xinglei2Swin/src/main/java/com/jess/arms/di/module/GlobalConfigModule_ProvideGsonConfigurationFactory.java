package com.jess.arms.di.module;

import androidx.annotation.Nullable;
import com.jess.arms.di.module.AppModule.GsonConfiguration;
import dagger.internal.Factory;

public final class GlobalConfigModule_ProvideGsonConfigurationFactory implements Factory<GsonConfiguration> {
    private final GlobalConfigModule module;

    public GlobalConfigModule_ProvideGsonConfigurationFactory(GlobalConfigModule globalConfigModule) {
        this.module = globalConfigModule;
    }

    @Nullable
    public GsonConfiguration get() {
        return provideInstance(this.module);
    }

    @Nullable
    public static GsonConfiguration provideInstance(GlobalConfigModule globalConfigModule) {
        return proxyProvideGsonConfiguration(globalConfigModule);
    }

    public static GlobalConfigModule_ProvideGsonConfigurationFactory create(GlobalConfigModule globalConfigModule) {
        return new GlobalConfigModule_ProvideGsonConfigurationFactory(globalConfigModule);
    }

    @Nullable
    public static GsonConfiguration proxyProvideGsonConfiguration(GlobalConfigModule globalConfigModule) {
        return globalConfigModule.provideGsonConfiguration();
    }
}
