package com.seven.movie.cachemovie.p064di.module;

import com.seven.movie.cachemovie.mvp.contract.MyCacheContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* renamed from: com.seven.movie.cachemovie.di.module.MyCacheModule_ProvideMyCacheViewFactory */
/* loaded from: classes9.dex */
public final class MyCacheModule_ProvideMyCacheViewFactory implements Factory<MyCacheContract.View> {
    private final MyCacheModule module;

    public MyCacheModule_ProvideMyCacheViewFactory(MyCacheModule myCacheModule) {
        this.module = myCacheModule;
    }

    @Override // javax.inject.Provider
    public MyCacheContract.View get() {
        return provideInstance(this.module);
    }

    public static MyCacheContract.View provideInstance(MyCacheModule myCacheModule) {
        return proxyProvideMyCacheView(myCacheModule);
    }

    public static MyCacheModule_ProvideMyCacheViewFactory create(MyCacheModule myCacheModule) {
        return new MyCacheModule_ProvideMyCacheViewFactory(myCacheModule);
    }

    public static MyCacheContract.View proxyProvideMyCacheView(MyCacheModule myCacheModule) {
        return (MyCacheContract.View) Preconditions.checkNotNull(myCacheModule.provideMyCacheView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
