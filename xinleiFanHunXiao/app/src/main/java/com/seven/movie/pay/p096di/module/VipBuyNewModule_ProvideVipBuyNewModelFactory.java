package com.seven.movie.pay.p096di.module;

import com.seven.movie.pay.mvp.contract.VipBuyNewContract;
import com.seven.movie.pay.mvp.model.VipBuyNewModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* renamed from: com.seven.movie.pay.di.module.VipBuyNewModule_ProvideVipBuyNewModelFactory */
/* loaded from: classes2.dex */
public final class VipBuyNewModule_ProvideVipBuyNewModelFactory implements Factory<VipBuyNewContract.Model> {
    private final Provider<VipBuyNewModel> modelProvider;
    private final VipBuyNewModule module;

    public VipBuyNewModule_ProvideVipBuyNewModelFactory(VipBuyNewModule vipBuyNewModule, Provider<VipBuyNewModel> provider) {
        this.module = vipBuyNewModule;
        this.modelProvider = provider;
    }

    @Override // javax.inject.Provider
    public VipBuyNewContract.Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static VipBuyNewContract.Model provideInstance(VipBuyNewModule vipBuyNewModule, Provider<VipBuyNewModel> provider) {
        return proxyProvideVipBuyNewModel(vipBuyNewModule, provider.get());
    }

    public static VipBuyNewModule_ProvideVipBuyNewModelFactory create(VipBuyNewModule vipBuyNewModule, Provider<VipBuyNewModel> provider) {
        return new VipBuyNewModule_ProvideVipBuyNewModelFactory(vipBuyNewModule, provider);
    }

    public static VipBuyNewContract.Model proxyProvideVipBuyNewModel(VipBuyNewModule vipBuyNewModule, VipBuyNewModel vipBuyNewModel) {
        return (VipBuyNewContract.Model) Preconditions.checkNotNull(vipBuyNewModule.provideVipBuyNewModel(vipBuyNewModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
