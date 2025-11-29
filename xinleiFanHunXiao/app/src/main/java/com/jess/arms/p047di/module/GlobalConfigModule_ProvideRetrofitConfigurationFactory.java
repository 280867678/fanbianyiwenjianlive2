package com.jess.arms.p047di.module;

import androidx.annotation.Nullable;
import com.jess.arms.p047di.module.ClientModule;
import dagger.internal.Factory;

/* renamed from: com.jess.arms.di.module.GlobalConfigModule_ProvideRetrofitConfigurationFactory */
/* loaded from: classes7.dex */
public final class GlobalConfigModule_ProvideRetrofitConfigurationFactory implements Factory<ClientModule.RetrofitConfiguration> {
    private final GlobalConfigModule module;

    public GlobalConfigModule_ProvideRetrofitConfigurationFactory(GlobalConfigModule globalConfigModule) {
        this.module = globalConfigModule;
    }

    @Override // javax.inject.Provider
    @Nullable
    public ClientModule.RetrofitConfiguration get() {
        return provideInstance(this.module);
    }

    @Nullable
    public static ClientModule.RetrofitConfiguration provideInstance(GlobalConfigModule globalConfigModule) {
        return proxyProvideRetrofitConfiguration(globalConfigModule);
    }

    public static GlobalConfigModule_ProvideRetrofitConfigurationFactory create(GlobalConfigModule globalConfigModule) {
        return new GlobalConfigModule_ProvideRetrofitConfigurationFactory(globalConfigModule);
    }

    @Nullable
    public static ClientModule.RetrofitConfiguration proxyProvideRetrofitConfiguration(GlobalConfigModule globalConfigModule) {
        return globalConfigModule.provideRetrofitConfiguration();
    }
}
