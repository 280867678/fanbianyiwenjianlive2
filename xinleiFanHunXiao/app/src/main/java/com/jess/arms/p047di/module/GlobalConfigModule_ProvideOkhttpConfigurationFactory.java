package com.jess.arms.p047di.module;

import androidx.annotation.Nullable;
import com.jess.arms.p047di.module.ClientModule;
import dagger.internal.Factory;

/* renamed from: com.jess.arms.di.module.GlobalConfigModule_ProvideOkhttpConfigurationFactory */
/* loaded from: classes7.dex */
public final class GlobalConfigModule_ProvideOkhttpConfigurationFactory implements Factory<ClientModule.OkhttpConfiguration> {
    private final GlobalConfigModule module;

    public GlobalConfigModule_ProvideOkhttpConfigurationFactory(GlobalConfigModule globalConfigModule) {
        this.module = globalConfigModule;
    }

    @Override // javax.inject.Provider
    @Nullable
    public ClientModule.OkhttpConfiguration get() {
        return provideInstance(this.module);
    }

    @Nullable
    public static ClientModule.OkhttpConfiguration provideInstance(GlobalConfigModule globalConfigModule) {
        return proxyProvideOkhttpConfiguration(globalConfigModule);
    }

    public static GlobalConfigModule_ProvideOkhttpConfigurationFactory create(GlobalConfigModule globalConfigModule) {
        return new GlobalConfigModule_ProvideOkhttpConfigurationFactory(globalConfigModule);
    }

    @Nullable
    public static ClientModule.OkhttpConfiguration proxyProvideOkhttpConfiguration(GlobalConfigModule globalConfigModule) {
        return globalConfigModule.provideOkhttpConfiguration();
    }
}
