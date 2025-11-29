package com.seven.movie.pay.p096di.module;

import com.seven.movie.pay.mvp.contract.VipBuyNewContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* renamed from: com.seven.movie.pay.di.module.VipBuyNewModule_ProvideVipBuyNewViewFactory */
/* loaded from: classes2.dex */
public final class VipBuyNewModule_ProvideVipBuyNewViewFactory implements Factory<VipBuyNewContract.View> {
    private final VipBuyNewModule module;

    public VipBuyNewModule_ProvideVipBuyNewViewFactory(VipBuyNewModule vipBuyNewModule) {
        this.module = vipBuyNewModule;
    }

    @Override // javax.inject.Provider
    public VipBuyNewContract.View get() {
        return provideInstance(this.module);
    }

    public static VipBuyNewContract.View provideInstance(VipBuyNewModule vipBuyNewModule) {
        return proxyProvideVipBuyNewView(vipBuyNewModule);
    }

    public static VipBuyNewModule_ProvideVipBuyNewViewFactory create(VipBuyNewModule vipBuyNewModule) {
        return new VipBuyNewModule_ProvideVipBuyNewViewFactory(vipBuyNewModule);
    }

    public static VipBuyNewContract.View proxyProvideVipBuyNewView(VipBuyNewModule vipBuyNewModule) {
        return (VipBuyNewContract.View) Preconditions.checkNotNull(vipBuyNewModule.provideVipBuyNewView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
