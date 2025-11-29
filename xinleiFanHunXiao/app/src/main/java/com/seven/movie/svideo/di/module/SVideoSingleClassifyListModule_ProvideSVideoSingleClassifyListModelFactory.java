package com.seven.movie.svideo.di.module;

import com.seven.movie.svideo.mvp.contract.SVideoSingleClassifyListContract;
import com.seven.movie.svideo.mvp.model.SVideoSingleClassifyListModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* loaded from: classes5.dex */
public final class SVideoSingleClassifyListModule_ProvideSVideoSingleClassifyListModelFactory implements Factory<SVideoSingleClassifyListContract.Model> {
    private final Provider<SVideoSingleClassifyListModel> modelProvider;
    private final SVideoSingleClassifyListModule module;

    public SVideoSingleClassifyListModule_ProvideSVideoSingleClassifyListModelFactory(SVideoSingleClassifyListModule sVideoSingleClassifyListModule, Provider<SVideoSingleClassifyListModel> provider) {
        this.module = sVideoSingleClassifyListModule;
        this.modelProvider = provider;
    }

    @Override // javax.inject.Provider
    public SVideoSingleClassifyListContract.Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static SVideoSingleClassifyListContract.Model provideInstance(SVideoSingleClassifyListModule sVideoSingleClassifyListModule, Provider<SVideoSingleClassifyListModel> provider) {
        return proxyProvideSVideoSingleClassifyListModel(sVideoSingleClassifyListModule, provider.get());
    }

    public static SVideoSingleClassifyListModule_ProvideSVideoSingleClassifyListModelFactory create(SVideoSingleClassifyListModule sVideoSingleClassifyListModule, Provider<SVideoSingleClassifyListModel> provider) {
        return new SVideoSingleClassifyListModule_ProvideSVideoSingleClassifyListModelFactory(sVideoSingleClassifyListModule, provider);
    }

    public static SVideoSingleClassifyListContract.Model proxyProvideSVideoSingleClassifyListModel(SVideoSingleClassifyListModule sVideoSingleClassifyListModule, SVideoSingleClassifyListModel sVideoSingleClassifyListModel) {
        return (SVideoSingleClassifyListContract.Model) Preconditions.checkNotNull(sVideoSingleClassifyListModule.provideSVideoSingleClassifyListModel(sVideoSingleClassifyListModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
