package com.seven.movie.lvideo.p092di.module;

import com.seven.movie.lvideo.mvp.contract.LevelCenterContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* renamed from: com.seven.movie.lvideo.di.module.LevelCenterModule_ProvideLevelCenterViewFactory */
/* loaded from: classes14.dex */
public final class LevelCenterModule_ProvideLevelCenterViewFactory implements Factory<LevelCenterContract.View> {
    private final LevelCenterModule module;

    public LevelCenterModule_ProvideLevelCenterViewFactory(LevelCenterModule levelCenterModule) {
        this.module = levelCenterModule;
    }

    @Override // javax.inject.Provider
    public LevelCenterContract.View get() {
        return provideInstance(this.module);
    }

    public static LevelCenterContract.View provideInstance(LevelCenterModule levelCenterModule) {
        return proxyProvideLevelCenterView(levelCenterModule);
    }

    public static LevelCenterModule_ProvideLevelCenterViewFactory create(LevelCenterModule levelCenterModule) {
        return new LevelCenterModule_ProvideLevelCenterViewFactory(levelCenterModule);
    }

    public static LevelCenterContract.View proxyProvideLevelCenterView(LevelCenterModule levelCenterModule) {
        return (LevelCenterContract.View) Preconditions.checkNotNull(levelCenterModule.provideLevelCenterView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
