package com.jess.arms.p047di.module;

import androidx.annotation.Nullable;
import com.jess.arms.p047di.module.ClientModule;
import dagger.internal.Factory;

/* renamed from: com.jess.arms.di.module.GlobalConfigModule_ProvideRxCacheConfigurationFactory */
/* loaded from: classes7.dex */
public final class GlobalConfigModule_ProvideRxCacheConfigurationFactory implements Factory<ClientModule.RxCacheConfiguration> {
    private final GlobalConfigModule module;

    public GlobalConfigModule_ProvideRxCacheConfigurationFactory(GlobalConfigModule globalConfigModule) {
        this.module = globalConfigModule;
    }

    @Override // javax.inject.Provider
    @Nullable
    public ClientModule.RxCacheConfiguration get() {
        return provideInstance(this.module);
    }

    @Nullable
    public static ClientModule.RxCacheConfiguration provideInstance(GlobalConfigModule globalConfigModule) {
        return proxyProvideRxCacheConfiguration(globalConfigModule);
    }

    public static GlobalConfigModule_ProvideRxCacheConfigurationFactory create(GlobalConfigModule globalConfigModule) {
        return new GlobalConfigModule_ProvideRxCacheConfigurationFactory(globalConfigModule);
    }

    @Nullable
    public static ClientModule.RxCacheConfiguration proxyProvideRxCacheConfiguration(GlobalConfigModule globalConfigModule) {
        return globalConfigModule.provideRxCacheConfiguration();
    }
}
