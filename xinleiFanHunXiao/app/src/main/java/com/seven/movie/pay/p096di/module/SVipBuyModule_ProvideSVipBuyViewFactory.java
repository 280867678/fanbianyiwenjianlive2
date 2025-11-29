package com.seven.movie.pay.p096di.module;

import com.seven.movie.pay.mvp.contract.SVipBuyContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* renamed from: com.seven.movie.pay.di.module.SVipBuyModule_ProvideSVipBuyViewFactory */
/* loaded from: classes2.dex */
public final class SVipBuyModule_ProvideSVipBuyViewFactory implements Factory<SVipBuyContract.View> {
    private final SVipBuyModule module;

    public SVipBuyModule_ProvideSVipBuyViewFactory(SVipBuyModule sVipBuyModule) {
        this.module = sVipBuyModule;
    }

    @Override // javax.inject.Provider
    public SVipBuyContract.View get() {
        return provideInstance(this.module);
    }

    public static SVipBuyContract.View provideInstance(SVipBuyModule sVipBuyModule) {
        return proxyProvideSVipBuyView(sVipBuyModule);
    }

    public static SVipBuyModule_ProvideSVipBuyViewFactory create(SVipBuyModule sVipBuyModule) {
        return new SVipBuyModule_ProvideSVipBuyViewFactory(sVipBuyModule);
    }

    public static SVipBuyContract.View proxyProvideSVipBuyView(SVipBuyModule sVipBuyModule) {
        return (SVipBuyContract.View) Preconditions.checkNotNull(sVipBuyModule.provideSVipBuyView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
