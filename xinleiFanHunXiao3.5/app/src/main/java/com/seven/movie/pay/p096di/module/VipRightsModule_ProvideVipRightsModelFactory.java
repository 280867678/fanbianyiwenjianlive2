package com.seven.movie.pay.p096di.module;

import com.seven.movie.pay.mvp.contract.VipRightsContract;
import com.seven.movie.pay.mvp.model.VipRightsModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* renamed from: com.seven.movie.pay.di.module.VipRightsModule_ProvideVipRightsModelFactory */
/* loaded from: classes2.dex */
public final class VipRightsModule_ProvideVipRightsModelFactory implements Factory<VipRightsContract.Model> {
    private final Provider<VipRightsModel> modelProvider;
    private final VipRightsModule module;

    public VipRightsModule_ProvideVipRightsModelFactory(VipRightsModule vipRightsModule, Provider<VipRightsModel> provider) {
        this.module = vipRightsModule;
        this.modelProvider = provider;
    }

    @Override // javax.inject.Provider
    public VipRightsContract.Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static VipRightsContract.Model provideInstance(VipRightsModule vipRightsModule, Provider<VipRightsModel> provider) {
        return proxyProvideVipRightsModel(vipRightsModule, provider.get());
    }

    public static VipRightsModule_ProvideVipRightsModelFactory create(VipRightsModule vipRightsModule, Provider<VipRightsModel> provider) {
        return new VipRightsModule_ProvideVipRightsModelFactory(vipRightsModule, provider);
    }

    public static VipRightsContract.Model proxyProvideVipRightsModel(VipRightsModule vipRightsModule, VipRightsModel vipRightsModel) {
        return (VipRightsContract.Model) Preconditions.checkNotNull(vipRightsModule.provideVipRightsModel(vipRightsModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
