package com.jess.arms.p047di.module;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import java.util.concurrent.ExecutorService;

/* renamed from: com.jess.arms.di.module.GlobalConfigModule_ProvideExecutorServiceFactory */
/* loaded from: classes7.dex */
public final class GlobalConfigModule_ProvideExecutorServiceFactory implements Factory<ExecutorService> {
    private final GlobalConfigModule module;

    public GlobalConfigModule_ProvideExecutorServiceFactory(GlobalConfigModule globalConfigModule) {
        this.module = globalConfigModule;
    }

    @Override // javax.inject.Provider
    public ExecutorService get() {
        return provideInstance(this.module);
    }

    public static ExecutorService provideInstance(GlobalConfigModule globalConfigModule) {
        return proxyProvideExecutorService(globalConfigModule);
    }

    public static GlobalConfigModule_ProvideExecutorServiceFactory create(GlobalConfigModule globalConfigModule) {
        return new GlobalConfigModule_ProvideExecutorServiceFactory(globalConfigModule);
    }

    public static ExecutorService proxyProvideExecutorService(GlobalConfigModule globalConfigModule) {
        return (ExecutorService) Preconditions.checkNotNull(globalConfigModule.provideExecutorService(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
