package com.seven.movie.pay.p096di.module;

import com.seven.movie.pay.mvp.contract.LoufengPayContract;
import com.seven.movie.pay.mvp.model.LoufengPayModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* renamed from: com.seven.movie.pay.di.module.LoufengPayModule_ProvideLoufengPayModelFactory */
/* loaded from: classes2.dex */
public final class LoufengPayModule_ProvideLoufengPayModelFactory implements Factory<LoufengPayContract.Model> {
    private final Provider<LoufengPayModel> modelProvider;
    private final LoufengPayModule module;

    public LoufengPayModule_ProvideLoufengPayModelFactory(LoufengPayModule loufengPayModule, Provider<LoufengPayModel> provider) {
        this.module = loufengPayModule;
        this.modelProvider = provider;
    }

    @Override // javax.inject.Provider
    public LoufengPayContract.Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static LoufengPayContract.Model provideInstance(LoufengPayModule loufengPayModule, Provider<LoufengPayModel> provider) {
        return proxyProvideLoufengPayModel(loufengPayModule, provider.get());
    }

    public static LoufengPayModule_ProvideLoufengPayModelFactory create(LoufengPayModule loufengPayModule, Provider<LoufengPayModel> provider) {
        return new LoufengPayModule_ProvideLoufengPayModelFactory(loufengPayModule, provider);
    }

    public static LoufengPayContract.Model proxyProvideLoufengPayModel(LoufengPayModule loufengPayModule, LoufengPayModel loufengPayModel) {
        return (LoufengPayContract.Model) Preconditions.checkNotNull(loufengPayModule.provideLoufengPayModel(loufengPayModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
