package com.seven.movie.pay.p096di.module;

import com.seven.movie.pay.mvp.contract.VipRightsContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* renamed from: com.seven.movie.pay.di.module.VipRightsModule_ProvideVipRightsViewFactory */
/* loaded from: classes2.dex */
public final class VipRightsModule_ProvideVipRightsViewFactory implements Factory<VipRightsContract.View> {
    private final VipRightsModule module;

    public VipRightsModule_ProvideVipRightsViewFactory(VipRightsModule vipRightsModule) {
        this.module = vipRightsModule;
    }

    @Override // javax.inject.Provider
    public VipRightsContract.View get() {
        return provideInstance(this.module);
    }

    public static VipRightsContract.View provideInstance(VipRightsModule vipRightsModule) {
        return proxyProvideVipRightsView(vipRightsModule);
    }

    public static VipRightsModule_ProvideVipRightsViewFactory create(VipRightsModule vipRightsModule) {
        return new VipRightsModule_ProvideVipRightsViewFactory(vipRightsModule);
    }

    public static VipRightsContract.View proxyProvideVipRightsView(VipRightsModule vipRightsModule) {
        return (VipRightsContract.View) Preconditions.checkNotNull(vipRightsModule.provideVipRightsView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
