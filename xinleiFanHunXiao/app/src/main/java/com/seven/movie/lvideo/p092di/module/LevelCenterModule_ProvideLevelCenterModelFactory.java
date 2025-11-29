package com.seven.movie.lvideo.p092di.module;

import com.seven.movie.lvideo.mvp.contract.LevelCenterContract;
import com.seven.movie.lvideo.mvp.model.LevelCenterModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* renamed from: com.seven.movie.lvideo.di.module.LevelCenterModule_ProvideLevelCenterModelFactory */
/* loaded from: classes14.dex */
public final class LevelCenterModule_ProvideLevelCenterModelFactory implements Factory<LevelCenterContract.Model> {
    private final Provider<LevelCenterModel> modelProvider;
    private final LevelCenterModule module;

    public LevelCenterModule_ProvideLevelCenterModelFactory(LevelCenterModule levelCenterModule, Provider<LevelCenterModel> provider) {
        this.module = levelCenterModule;
        this.modelProvider = provider;
    }

    @Override // javax.inject.Provider
    public LevelCenterContract.Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static LevelCenterContract.Model provideInstance(LevelCenterModule levelCenterModule, Provider<LevelCenterModel> provider) {
        return proxyProvideLevelCenterModel(levelCenterModule, provider.get());
    }

    public static LevelCenterModule_ProvideLevelCenterModelFactory create(LevelCenterModule levelCenterModule, Provider<LevelCenterModel> provider) {
        return new LevelCenterModule_ProvideLevelCenterModelFactory(levelCenterModule, provider);
    }

    public static LevelCenterContract.Model proxyProvideLevelCenterModel(LevelCenterModule levelCenterModule, LevelCenterModel levelCenterModel) {
        return (LevelCenterContract.Model) Preconditions.checkNotNull(levelCenterModule.provideLevelCenterModel(levelCenterModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
