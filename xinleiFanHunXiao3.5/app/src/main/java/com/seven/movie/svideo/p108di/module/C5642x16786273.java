package com.seven.movie.svideo.p108di.module;

import com.seven.movie.svideo.mvp.contract.SVideoSingleClassifyListContract;
import com.seven.movie.svideo.mvp.model.SVideoSingleClassifyListModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* renamed from: com.seven.movie.svideo.di.module.SVideoSingleClassifyListModule_ProvideSVideoSingleClassifyListModelFactory */
/* loaded from: classes4.dex */
public final class C5642x16786273 implements Factory<SVideoSingleClassifyListContract.Model> {
    private final Provider<SVideoSingleClassifyListModel> modelProvider;
    private final SVideoSingleClassifyListModule module;

    public C5642x16786273(SVideoSingleClassifyListModule sVideoSingleClassifyListModule, Provider<SVideoSingleClassifyListModel> provider) {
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

    public static C5642x16786273 create(SVideoSingleClassifyListModule sVideoSingleClassifyListModule, Provider<SVideoSingleClassifyListModel> provider) {
        return new C5642x16786273(sVideoSingleClassifyListModule, provider);
    }

    public static SVideoSingleClassifyListContract.Model proxyProvideSVideoSingleClassifyListModel(SVideoSingleClassifyListModule sVideoSingleClassifyListModule, SVideoSingleClassifyListModel sVideoSingleClassifyListModel) {
        return (SVideoSingleClassifyListContract.Model) Preconditions.checkNotNull(sVideoSingleClassifyListModule.provideSVideoSingleClassifyListModel(sVideoSingleClassifyListModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
