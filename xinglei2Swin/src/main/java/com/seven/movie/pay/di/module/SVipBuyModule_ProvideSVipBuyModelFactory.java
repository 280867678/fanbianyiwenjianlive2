package com.seven.movie.pay.di.module;

import com.seven.movie.pay.mvp.contract.SVipBuyContract.Model;
import com.seven.movie.pay.mvp.model.SVipBuyModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

public final class SVipBuyModule_ProvideSVipBuyModelFactory implements Factory<Model> {
    private final Provider<SVipBuyModel> modelProvider;
    private final SVipBuyModule module;

    public SVipBuyModule_ProvideSVipBuyModelFactory(SVipBuyModule sVipBuyModule, Provider<SVipBuyModel> provider) {
        this.module = sVipBuyModule;
        this.modelProvider = provider;
    }

    public Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static Model provideInstance(SVipBuyModule sVipBuyModule, Provider<SVipBuyModel> provider) {
        return proxyProvideSVipBuyModel(sVipBuyModule, (SVipBuyModel) provider.get());
    }

    public static SVipBuyModule_ProvideSVipBuyModelFactory create(SVipBuyModule sVipBuyModule, Provider<SVipBuyModel> provider) {
        return new SVipBuyModule_ProvideSVipBuyModelFactory(sVipBuyModule, provider);
    }

    public static Model proxyProvideSVipBuyModel(SVipBuyModule sVipBuyModule, SVipBuyModel sVipBuyModel) {
        return (Model) Preconditions.checkNotNull(sVipBuyModule.provideSVipBuyModel(sVipBuyModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
