package com.seven.movie.svideo.p108di.module;

import com.seven.movie.svideo.mvp.contract.SVideoSingleClassifyListContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* renamed from: com.seven.movie.svideo.di.module.SVideoSingleClassifyListModule_ProvideSVideoSingleClassifyListViewFactory */
/* loaded from: classes5.dex */
public final class C5638x2ccb9393 implements Factory<SVideoSingleClassifyListContract.View> {
    private final SVideoSingleClassifyListModule module;

    public C5638x2ccb9393(SVideoSingleClassifyListModule sVideoSingleClassifyListModule) {
        this.module = sVideoSingleClassifyListModule;
    }

    @Override // javax.inject.Provider
    public SVideoSingleClassifyListContract.View get() {
        return provideInstance(this.module);
    }

    public static SVideoSingleClassifyListContract.View provideInstance(SVideoSingleClassifyListModule sVideoSingleClassifyListModule) {
        return proxyProvideSVideoSingleClassifyListView(sVideoSingleClassifyListModule);
    }

    public static C5638x2ccb9393 create(SVideoSingleClassifyListModule sVideoSingleClassifyListModule) {
        return new C5638x2ccb9393(sVideoSingleClassifyListModule);
    }

    public static SVideoSingleClassifyListContract.View proxyProvideSVideoSingleClassifyListView(SVideoSingleClassifyListModule sVideoSingleClassifyListModule) {
        return (SVideoSingleClassifyListContract.View) Preconditions.checkNotNull(sVideoSingleClassifyListModule.provideSVideoSingleClassifyListView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
