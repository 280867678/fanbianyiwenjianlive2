package com.seven.movie.pay.di.module;

import com.seven.movie.pay.mvp.contract.VipRightsContract.View;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

public final class VipRightsModule_ProvideVipRightsViewFactory implements Factory<View> {
    private final VipRightsModule module;

    public VipRightsModule_ProvideVipRightsViewFactory(VipRightsModule vipRightsModule) {
        this.module = vipRightsModule;
    }

    public View get() {
        return provideInstance(this.module);
    }

    public static View provideInstance(VipRightsModule vipRightsModule) {
        return proxyProvideVipRightsView(vipRightsModule);
    }

    public static VipRightsModule_ProvideVipRightsViewFactory create(VipRightsModule vipRightsModule) {
        return new VipRightsModule_ProvideVipRightsViewFactory(vipRightsModule);
    }

    public static View proxyProvideVipRightsView(VipRightsModule vipRightsModule) {
        return (View) Preconditions.checkNotNull(vipRightsModule.provideVipRightsView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
