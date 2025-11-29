package com.seven.movie.svideo.p108di.module;

import com.seven.movie.svideo.mvp.contract.SVideoSearchResultContract;
import com.seven.movie.svideo.mvp.model.SVideoSearchResultModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* renamed from: com.seven.movie.svideo.di.module.SVideoSearchResultModule_ProvideSVideoSearchResultModelFactory */
/* loaded from: classes4.dex */
public final class SVideoSearchResultModule_ProvideSVideoSearchResultModelFactory implements Factory<SVideoSearchResultContract.Model> {
    private final Provider<SVideoSearchResultModel> modelProvider;
    private final SVideoSearchResultModule module;

    public SVideoSearchResultModule_ProvideSVideoSearchResultModelFactory(SVideoSearchResultModule sVideoSearchResultModule, Provider<SVideoSearchResultModel> provider) {
        this.module = sVideoSearchResultModule;
        this.modelProvider = provider;
    }

    @Override // javax.inject.Provider
    public SVideoSearchResultContract.Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static SVideoSearchResultContract.Model provideInstance(SVideoSearchResultModule sVideoSearchResultModule, Provider<SVideoSearchResultModel> provider) {
        return proxyProvideSVideoSearchResultModel(sVideoSearchResultModule, provider.get());
    }

    public static SVideoSearchResultModule_ProvideSVideoSearchResultModelFactory create(SVideoSearchResultModule sVideoSearchResultModule, Provider<SVideoSearchResultModel> provider) {
        return new SVideoSearchResultModule_ProvideSVideoSearchResultModelFactory(sVideoSearchResultModule, provider);
    }

    public static SVideoSearchResultContract.Model proxyProvideSVideoSearchResultModel(SVideoSearchResultModule sVideoSearchResultModule, SVideoSearchResultModel sVideoSearchResultModel) {
        return (SVideoSearchResultContract.Model) Preconditions.checkNotNull(sVideoSearchResultModule.provideSVideoSearchResultModel(sVideoSearchResultModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
