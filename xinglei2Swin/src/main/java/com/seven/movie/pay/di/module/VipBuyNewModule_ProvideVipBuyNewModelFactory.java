package com.seven.movie.pay.di.module;

import com.seven.movie.pay.mvp.contract.VipBuyNewContract.Model;
import com.seven.movie.pay.mvp.model.VipBuyNewModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

public final class VipBuyNewModule_ProvideVipBuyNewModelFactory implements Factory<Model> {
    private final Provider<VipBuyNewModel> modelProvider;
    private final VipBuyNewModule module;

    public VipBuyNewModule_ProvideVipBuyNewModelFactory(VipBuyNewModule vipBuyNewModule, Provider<VipBuyNewModel> provider) {
        this.module = vipBuyNewModule;
        this.modelProvider = provider;
    }

    public Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static Model provideInstance(VipBuyNewModule vipBuyNewModule, Provider<VipBuyNewModel> provider) {
        return proxyProvideVipBuyNewModel(vipBuyNewModule, (VipBuyNewModel) provider.get());
    }

    public static VipBuyNewModule_ProvideVipBuyNewModelFactory create(VipBuyNewModule vipBuyNewModule, Provider<VipBuyNewModel> provider) {
        return new VipBuyNewModule_ProvideVipBuyNewModelFactory(vipBuyNewModule, provider);
    }

    public static Model proxyProvideVipBuyNewModel(VipBuyNewModule vipBuyNewModule, VipBuyNewModel vipBuyNewModel) {
        return (Model) Preconditions.checkNotNull(vipBuyNewModule.provideVipBuyNewModel(vipBuyNewModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
