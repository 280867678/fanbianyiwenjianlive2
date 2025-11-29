package com.seven.movie.pay.di.module;

import com.seven.movie.pay.mvp.contract.LoufengPayContract.Model;
import com.seven.movie.pay.mvp.model.LoufengPayModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

public final class LoufengPayModule_ProvideLoufengPayModelFactory implements Factory<Model> {
    private final Provider<LoufengPayModel> modelProvider;
    private final LoufengPayModule module;

    public LoufengPayModule_ProvideLoufengPayModelFactory(LoufengPayModule loufengPayModule, Provider<LoufengPayModel> provider) {
        this.module = loufengPayModule;
        this.modelProvider = provider;
    }

    public Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static Model provideInstance(LoufengPayModule loufengPayModule, Provider<LoufengPayModel> provider) {
        return proxyProvideLoufengPayModel(loufengPayModule, (LoufengPayModel) provider.get());
    }

    public static LoufengPayModule_ProvideLoufengPayModelFactory create(LoufengPayModule loufengPayModule, Provider<LoufengPayModel> provider) {
        return new LoufengPayModule_ProvideLoufengPayModelFactory(loufengPayModule, provider);
    }

    public static Model proxyProvideLoufengPayModel(LoufengPayModule loufengPayModule, LoufengPayModel loufengPayModel) {
        return (Model) Preconditions.checkNotNull(loufengPayModule.provideLoufengPayModel(loufengPayModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
