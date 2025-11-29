package com.seven.movie.svideo.p108di.module;

import com.seven.movie.svideo.mvp.contract.SVideoClassifyListContract;
import com.seven.movie.svideo.mvp.model.SVideoClassifyListModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* renamed from: com.seven.movie.svideo.di.module.SVideoClassifyListModule_ProvideSVideoClassifyListModelFactory */
/* loaded from: classes4.dex */
public final class SVideoClassifyListModule_ProvideSVideoClassifyListModelFactory implements Factory<SVideoClassifyListContract.Model> {
    private final Provider<SVideoClassifyListModel> modelProvider;
    private final SVideoClassifyListModule module;

    public SVideoClassifyListModule_ProvideSVideoClassifyListModelFactory(SVideoClassifyListModule sVideoClassifyListModule, Provider<SVideoClassifyListModel> provider) {
        this.module = sVideoClassifyListModule;
        this.modelProvider = provider;
    }

    @Override // javax.inject.Provider
    public SVideoClassifyListContract.Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static SVideoClassifyListContract.Model provideInstance(SVideoClassifyListModule sVideoClassifyListModule, Provider<SVideoClassifyListModel> provider) {
        return proxyProvideSVideoClassifyListModel(sVideoClassifyListModule, provider.get());
    }

    public static SVideoClassifyListModule_ProvideSVideoClassifyListModelFactory create(SVideoClassifyListModule sVideoClassifyListModule, Provider<SVideoClassifyListModel> provider) {
        return new SVideoClassifyListModule_ProvideSVideoClassifyListModelFactory(sVideoClassifyListModule, provider);
    }

    public static SVideoClassifyListContract.Model proxyProvideSVideoClassifyListModel(SVideoClassifyListModule sVideoClassifyListModule, SVideoClassifyListModel sVideoClassifyListModel) {
        return (SVideoClassifyListContract.Model) Preconditions.checkNotNull(sVideoClassifyListModule.provideSVideoClassifyListModel(sVideoClassifyListModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
