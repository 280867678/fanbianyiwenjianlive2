package com.seven.movie.pay.di.module;

import com.seven.movie.pay.mvp.contract.SVipBuyContract.View;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

public final class SVipBuyModule_ProvideSVipBuyViewFactory implements Factory<View> {
    private final SVipBuyModule module;

    public SVipBuyModule_ProvideSVipBuyViewFactory(SVipBuyModule sVipBuyModule) {
        this.module = sVipBuyModule;
    }

    public View get() {
        return provideInstance(this.module);
    }

    public static View provideInstance(SVipBuyModule sVipBuyModule) {
        return proxyProvideSVipBuyView(sVipBuyModule);
    }

    public static SVipBuyModule_ProvideSVipBuyViewFactory create(SVipBuyModule sVipBuyModule) {
        return new SVipBuyModule_ProvideSVipBuyViewFactory(sVipBuyModule);
    }

    public static View proxyProvideSVipBuyView(SVipBuyModule sVipBuyModule) {
        return (View) Preconditions.checkNotNull(sVipBuyModule.provideSVipBuyView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
