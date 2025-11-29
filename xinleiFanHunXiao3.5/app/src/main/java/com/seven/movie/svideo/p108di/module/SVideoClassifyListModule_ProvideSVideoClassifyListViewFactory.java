package com.seven.movie.svideo.p108di.module;

import com.seven.movie.svideo.mvp.contract.SVideoClassifyListContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* renamed from: com.seven.movie.svideo.di.module.SVideoClassifyListModule_ProvideSVideoClassifyListViewFactory */
/* loaded from: classes4.dex */
public final class SVideoClassifyListModule_ProvideSVideoClassifyListViewFactory implements Factory<SVideoClassifyListContract.View> {
    private final SVideoClassifyListModule module;

    public SVideoClassifyListModule_ProvideSVideoClassifyListViewFactory(SVideoClassifyListModule sVideoClassifyListModule) {
        this.module = sVideoClassifyListModule;
    }

    @Override // javax.inject.Provider
    public SVideoClassifyListContract.View get() {
        return provideInstance(this.module);
    }

    public static SVideoClassifyListContract.View provideInstance(SVideoClassifyListModule sVideoClassifyListModule) {
        return proxyProvideSVideoClassifyListView(sVideoClassifyListModule);
    }

    public static SVideoClassifyListModule_ProvideSVideoClassifyListViewFactory create(SVideoClassifyListModule sVideoClassifyListModule) {
        return new SVideoClassifyListModule_ProvideSVideoClassifyListViewFactory(sVideoClassifyListModule);
    }

    public static SVideoClassifyListContract.View proxyProvideSVideoClassifyListView(SVideoClassifyListModule sVideoClassifyListModule) {
        return (SVideoClassifyListContract.View) Preconditions.checkNotNull(sVideoClassifyListModule.provideSVideoClassifyListView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
