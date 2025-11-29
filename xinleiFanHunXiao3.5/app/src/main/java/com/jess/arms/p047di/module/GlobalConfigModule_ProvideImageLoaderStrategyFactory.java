package com.jess.arms.p047di.module;

import androidx.annotation.Nullable;
import com.jess.arms.http.imageloader.BaseImageLoaderStrategy;
import dagger.internal.Factory;

/* renamed from: com.jess.arms.di.module.GlobalConfigModule_ProvideImageLoaderStrategyFactory */
/* loaded from: classes7.dex */
public final class GlobalConfigModule_ProvideImageLoaderStrategyFactory implements Factory<BaseImageLoaderStrategy> {
    private final GlobalConfigModule module;

    public GlobalConfigModule_ProvideImageLoaderStrategyFactory(GlobalConfigModule globalConfigModule) {
        this.module = globalConfigModule;
    }

    @Override // javax.inject.Provider
    @Nullable
    public BaseImageLoaderStrategy get() {
        return provideInstance(this.module);
    }

    @Nullable
    public static BaseImageLoaderStrategy provideInstance(GlobalConfigModule globalConfigModule) {
        return proxyProvideImageLoaderStrategy(globalConfigModule);
    }

    public static GlobalConfigModule_ProvideImageLoaderStrategyFactory create(GlobalConfigModule globalConfigModule) {
        return new GlobalConfigModule_ProvideImageLoaderStrategyFactory(globalConfigModule);
    }

    @Nullable
    public static BaseImageLoaderStrategy proxyProvideImageLoaderStrategy(GlobalConfigModule globalConfigModule) {
        return globalConfigModule.provideImageLoaderStrategy();
    }
}
