package com.seven.movie.home.p079di.module;

import com.seven.movie.home.mvp.contract.HomeLiveContract;
import com.seven.movie.home.mvp.model.HomeLiveModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* renamed from: com.seven.movie.home.di.module.HomeLiveModule_ProvideHomeLiveModelFactory */
/* loaded from: classes12.dex */
public final class HomeLiveModule_ProvideHomeLiveModelFactory implements Factory<HomeLiveContract.Model> {
    private final Provider<HomeLiveModel> modelProvider;
    private final HomeLiveModule module;

    public HomeLiveModule_ProvideHomeLiveModelFactory(HomeLiveModule homeLiveModule, Provider<HomeLiveModel> provider) {
        this.module = homeLiveModule;
        this.modelProvider = provider;
    }

    @Override // javax.inject.Provider
    public HomeLiveContract.Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static HomeLiveContract.Model provideInstance(HomeLiveModule homeLiveModule, Provider<HomeLiveModel> provider) {
        return proxyProvideHomeLiveModel(homeLiveModule, provider.get());
    }

    public static HomeLiveModule_ProvideHomeLiveModelFactory create(HomeLiveModule homeLiveModule, Provider<HomeLiveModel> provider) {
        return new HomeLiveModule_ProvideHomeLiveModelFactory(homeLiveModule, provider);
    }

    public static HomeLiveContract.Model proxyProvideHomeLiveModel(HomeLiveModule homeLiveModule, HomeLiveModel homeLiveModel) {
        return (HomeLiveContract.Model) Preconditions.checkNotNull(homeLiveModule.provideHomeLiveModel(homeLiveModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
