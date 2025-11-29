package com.seven.movie.user.p112di.module;

import com.seven.movie.user.mvp.contract.ClearCacheContract;
import com.seven.movie.user.mvp.model.ClearCacheModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* renamed from: com.seven.movie.user.di.module.ClearCacheModule_ProvideClearCacheModelFactory */
/* loaded from: classes6.dex */
public final class ClearCacheModule_ProvideClearCacheModelFactory implements Factory<ClearCacheContract.Model> {
    private final Provider<ClearCacheModel> modelProvider;
    private final ClearCacheModule module;

    public ClearCacheModule_ProvideClearCacheModelFactory(ClearCacheModule clearCacheModule, Provider<ClearCacheModel> provider) {
        this.module = clearCacheModule;
        this.modelProvider = provider;
    }

    @Override // javax.inject.Provider
    public ClearCacheContract.Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static ClearCacheContract.Model provideInstance(ClearCacheModule clearCacheModule, Provider<ClearCacheModel> provider) {
        return proxyProvideClearCacheModel(clearCacheModule, provider.get());
    }

    public static ClearCacheModule_ProvideClearCacheModelFactory create(ClearCacheModule clearCacheModule, Provider<ClearCacheModel> provider) {
        return new ClearCacheModule_ProvideClearCacheModelFactory(clearCacheModule, provider);
    }

    public static ClearCacheContract.Model proxyProvideClearCacheModel(ClearCacheModule clearCacheModule, ClearCacheModel clearCacheModel) {
        return (ClearCacheContract.Model) Preconditions.checkNotNull(clearCacheModule.provideClearCacheModel(clearCacheModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
