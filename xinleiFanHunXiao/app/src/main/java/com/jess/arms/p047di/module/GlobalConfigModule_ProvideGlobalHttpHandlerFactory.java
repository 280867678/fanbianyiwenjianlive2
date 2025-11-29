package com.jess.arms.p047di.module;

import androidx.annotation.Nullable;
import com.jess.arms.http.GlobalHttpHandler;
import dagger.internal.Factory;

/* renamed from: com.jess.arms.di.module.GlobalConfigModule_ProvideGlobalHttpHandlerFactory */
/* loaded from: classes7.dex */
public final class GlobalConfigModule_ProvideGlobalHttpHandlerFactory implements Factory<GlobalHttpHandler> {
    private final GlobalConfigModule module;

    public GlobalConfigModule_ProvideGlobalHttpHandlerFactory(GlobalConfigModule globalConfigModule) {
        this.module = globalConfigModule;
    }

    @Override // javax.inject.Provider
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
