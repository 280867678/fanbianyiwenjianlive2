package com.seven.movie.pay.di.module;

import com.seven.movie.pay.mvp.contract.BindUsdtContract.Model;
import com.seven.movie.pay.mvp.model.BindUsdtModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

public final class BindUsdtModule_ProvideBindUsdtModelFactory implements Factory<Model> {
    private final Provider<BindUsdtModel> modelProvider;
    private final BindUsdtModule module;

    public BindUsdtModule_ProvideBindUsdtModelFactory(BindUsdtModule bindUsdtModule, Provider<BindUsdtModel> provider) {
        this.module = bindUsdtModule;
        this.modelProvider = provider;
    }

    public Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static Model provideInstance(BindUsdtModule bindUsdtModule, Provider<BindUsdtModel> provider) {
        return proxyProvideBindUsdtModel(bindUsdtModule, (BindUsdtModel) provider.get());
    }

    public static BindUsdtModule_ProvideBindUsdtModelFactory create(BindUsdtModule bindUsdtModule, Provider<BindUsdtModel> provider) {
        return new BindUsdtModule_ProvideBindUsdtModelFactory(bindUsdtModule, provider);
    }

    public static Model proxyProvideBindUsdtModel(BindUsdtModule bindUsdtModule, BindUsdtModel bindUsdtModel) {
        return (Model) Preconditions.checkNotNull(bindUsdtModule.provideBindUsdtModel(bindUsdtModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
