package com.seven.movie.svideo.p108di.module;

import com.seven.movie.svideo.mvp.contract.SVideoCollectContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* renamed from: com.seven.movie.svideo.di.module.SVideoCollectModule_ProvideSVideoCollectViewFactory */
/* loaded from: classes5.dex */
public final class SVideoCollectModule_ProvideSVideoCollectViewFactory implements Factory<SVideoCollectContract.View> {
    private final SVideoCollectModule module;

    public SVideoCollectModule_ProvideSVideoCollectViewFactory(SVideoCollectModule sVideoCollectModule) {
        this.module = sVideoCollectModule;
    }

    @Override // javax.inject.Provider
    public SVideoCollectContract.View get() {
        return provideInstance(this.module);
    }

    public static SVideoCollectContract.View provideInstance(SVideoCollectModule sVideoCollectModule) {
        return proxyProvideSVideoCollectView(sVideoCollectModule);
    }

    public static SVideoCollectModule_ProvideSVideoCollectViewFactory create(SVideoCollectModule sVideoCollectModule) {
        return new SVideoCollectModule_ProvideSVideoCollectViewFactory(sVideoCollectModule);
    }

    public static SVideoCollectContract.View proxyProvideSVideoCollectView(SVideoCollectModule sVideoCollectModule) {
        return (SVideoCollectContract.View) Preconditions.checkNotNull(sVideoCollectModule.provideSVideoCollectView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
