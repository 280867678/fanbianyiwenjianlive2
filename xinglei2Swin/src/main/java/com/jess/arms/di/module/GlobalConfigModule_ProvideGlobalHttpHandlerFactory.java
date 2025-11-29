package com.jess.arms.di.module;

import androidx.annotation.Nullable;
import com.jess.arms.http.GlobalHttpHandler;
import dagger.internal.Factory;

public final class GlobalConfigModule_ProvideGlobalHttpHandlerFactory implements Factory<GlobalHttpHandler> {
    private final GlobalConfigModule module;

    public GlobalConfigModule_ProvideGlobalHttpHandlerFactory(GlobalConfigModule globalConfigModule) {
        this.module = globalConfigModule;
    }

    @Nullable
    public GlobalHttpHandler get() {
        return provideInstance(this.module);
    }

    @Nullable
    public static GlobalHttpHandler provideInstance(GlobalConfigModule globalConfigModule) {
        return proxyProvideGlobalHttpHandler(globalConfigModule);
    }

    public static GlobalConfigModule_ProvideGlobalHttpHandlerFactory create(GlobalConfigModule globalConfigModule) {
        return new GlobalConfigModule_ProvideGlobalHttpHandlerFactory(globalConfigModule);
    }

    @Nullable
    public static GlobalHttpHandler proxyProvideGlobalHttpHandler(GlobalConfigModule globalConfigModule) {
        return globalConfigModule.provideGlobalHttpHandler();
    }
}
