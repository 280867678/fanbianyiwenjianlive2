package com.jess.arms.di.module;

import androidx.annotation.Nullable;
import com.jess.arms.di.module.AppModule;
import dagger.internal.Factory;

/* loaded from: classes7.dex */
public final class GlobalConfigModule_ProvideGsonConfigurationFactory implements Factory<AppModule.GsonConfiguration> {
    private final GlobalConfigModule module;

    public GlobalConfigModule_ProvideGsonConfigurationFactory(GlobalConfigModule globalConfigModule) {
        this.module = globalConfigModule;
    }

    @Override // javax.inject.Provider
    @Nullable
    public AppModule.GsonConfiguration get() {
        return provideInstance(this.module);
    }

    @Nullable
    public static AppModule.GsonConfiguration provideInstance(GlobalConfigModule globalConfigModule) {
        return proxyProvideGsonConfiguration(globalConfigModule);
    }

    public static GlobalConfigModule_ProvideGsonConfigurationFactory create(GlobalConfigModule globalConfigModule) {
        return new GlobalConfigModule_ProvideGsonConfigurationFactory(globalConfigModule);
    }

    @Nullable
    public static AppModule.GsonConfiguration proxyProvideGsonConfiguration(GlobalConfigModule globalConfigModule) {
        return globalConfigModule.provideGsonConfiguration();
    }
}
