package com.seven.movie.svideo.di.module;

import com.seven.movie.svideo.mvp.contract.SVideoSingleClassifyListContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* loaded from: classes5.dex */
public final class SVideoSingleClassifyListModule_ProvideSVideoSingleClassifyListViewFactory implements Factory<SVideoSingleClassifyListContract.View> {
    private final SVideoSingleClassifyListModule module;

    public SVideoSingleClassifyListModule_ProvideSVideoSingleClassifyListViewFactory(SVideoSingleClassifyListModule sVideoSingleClassifyListModule) {
        this.module = sVideoSingleClassifyListModule;
    }

    @Override // javax.inject.Provider
    public SVideoSingleClassifyListContract.View get() {
        return provideInstance(this.module);
    }

    public static SVideoSingleClassifyListContract.View provideInstance(SVideoSingleClassifyListModule sVideoSingleClassifyListModule) {
        return proxyProvideSVideoSingleClassifyListView(sVideoSingleClassifyListModule);
    }

    public static SVideoSingleClassifyListModule_ProvideSVideoSingleClassifyListViewFactory create(SVideoSingleClassifyListModule sVideoSingleClassifyListModule) {
        return new SVideoSingleClassifyListModule_ProvideSVideoSingleClassifyListViewFactory(sVideoSingleClassifyListModule);
    }

    public static SVideoSingleClassifyListContract.View proxyProvideSVideoSingleClassifyListView(SVideoSingleClassifyListModule sVideoSingleClassifyListModule) {
        return (SVideoSingleClassifyListContract.View) Preconditions.checkNotNull(sVideoSingleClassifyListModule.provideSVideoSingleClassifyListView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
