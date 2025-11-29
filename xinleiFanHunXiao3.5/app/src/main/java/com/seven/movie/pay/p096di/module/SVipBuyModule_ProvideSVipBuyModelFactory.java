package com.seven.movie.pay.p096di.module;

import com.seven.movie.pay.mvp.contract.SVipBuyContract;
import com.seven.movie.pay.mvp.model.SVipBuyModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* renamed from: com.seven.movie.pay.di.module.SVipBuyModule_ProvideSVipBuyModelFactory */
/* loaded from: classes2.dex */
public final class SVipBuyModule_ProvideSVipBuyModelFactory implements Factory<SVipBuyContract.Model> {
    private final Provider<SVipBuyModel> modelProvider;
    private final SVipBuyModule module;

    public SVipBuyModule_ProvideSVipBuyModelFactory(SVipBuyModule sVipBuyModule, Provider<SVipBuyModel> provider) {
        this.module = sVipBuyModule;
        this.modelProvider = provider;
    }

    @Override // javax.inject.Provider
    public SVipBuyContract.Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static SVipBuyContract.Model provideInstance(SVipBuyModule sVipBuyModule, Provider<SVipBuyModel> provider) {
        return proxyProvideSVipBuyModel(sVipBuyModule, provider.get());
    }

    public static SVipBuyModule_ProvideSVipBuyModelFactory create(SVipBuyModule sVipBuyModule, Provider<SVipBuyModel> provider) {
        return new SVipBuyModule_ProvideSVipBuyModelFactory(sVipBuyModule, provider);
    }

    public static SVipBuyContract.Model proxyProvideSVipBuyModel(SVipBuyModule sVipBuyModule, SVipBuyModel sVipBuyModel) {
        return (SVipBuyContract.Model) Preconditions.checkNotNull(sVipBuyModule.provideSVipBuyModel(sVipBuyModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
