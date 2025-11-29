package com.seven.movie.user.p112di.module;

import com.seven.movie.user.mvp.contract.ClearCacheContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* renamed from: com.seven.movie.user.di.module.ClearCacheModule_ProvideClearCacheViewFactory */
/* loaded from: classes6.dex */
public final class ClearCacheModule_ProvideClearCacheViewFactory implements Factory<ClearCacheContract.View> {
    private final ClearCacheModule module;

    public ClearCacheModule_ProvideClearCacheViewFactory(ClearCacheModule clearCacheModule) {
        this.module = clearCacheModule;
    }

    @Override // javax.inject.Provider
    public ClearCacheContract.View get() {
        return provideInstance(this.module);
    }

    public static ClearCacheContract.View provideInstance(ClearCacheModule clearCacheModule) {
        return proxyProvideClearCacheView(clearCacheModule);
    }

    public static ClearCacheModule_ProvideClearCacheViewFactory create(ClearCacheModule clearCacheModule) {
        return new ClearCacheModule_ProvideClearCacheViewFactory(clearCacheModule);
    }

    public static ClearCacheContract.View proxyProvideClearCacheView(ClearCacheModule clearCacheModule) {
        return (ClearCacheContract.View) Preconditions.checkNotNull(clearCacheModule.provideClearCacheView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
