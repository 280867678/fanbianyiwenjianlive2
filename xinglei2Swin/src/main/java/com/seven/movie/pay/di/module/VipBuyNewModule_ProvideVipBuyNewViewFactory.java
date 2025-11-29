package com.seven.movie.pay.di.module;

import com.seven.movie.pay.mvp.contract.VipBuyNewContract.View;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

public final class VipBuyNewModule_ProvideVipBuyNewViewFactory implements Factory<View> {
    private final VipBuyNewModule module;

    public VipBuyNewModule_ProvideVipBuyNewViewFactory(VipBuyNewModule vipBuyNewModule) {
        this.module = vipBuyNewModule;
    }

    public View get() {
        return provideInstance(this.module);
    }

    public static View provideInstance(VipBuyNewModule vipBuyNewModule) {
        return proxyProvideVipBuyNewView(vipBuyNewModule);
    }

    public static VipBuyNewModule_ProvideVipBuyNewViewFactory create(VipBuyNewModule vipBuyNewModule) {
        return new VipBuyNewModule_ProvideVipBuyNewViewFactory(vipBuyNewModule);
    }

    public static View proxyProvideVipBuyNewView(VipBuyNewModule vipBuyNewModule) {
        return (View) Preconditions.checkNotNull(vipBuyNewModule.provideVipBuyNewView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
