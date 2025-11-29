package com.seven.movie.pay.p096di.module;

import com.seven.movie.pay.mvp.contract.BindUsdtContract;
import com.seven.movie.pay.mvp.model.BindUsdtModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* renamed from: com.seven.movie.pay.di.module.BindUsdtModule_ProvideBindUsdtModelFactory */
/* loaded from: classes2.dex */
public final class BindUsdtModule_ProvideBindUsdtModelFactory implements Factory<BindUsdtContract.Model> {
    private final Provider<BindUsdtModel> modelProvider;
    private final BindUsdtModule module;

    public BindUsdtModule_ProvideBindUsdtModelFactory(BindUsdtModule bindUsdtModule, Provider<BindUsdtModel> provider) {
        this.module = bindUsdtModule;
        this.modelProvider = provider;
    }

    @Override // javax.inject.Provider
    public BindUsdtContract.Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static BindUsdtContract.Model provideInstance(BindUsdtModule bindUsdtModule, Provider<BindUsdtModel> provider) {
        return proxyProvideBindUsdtModel(bindUsdtModule, provider.get());
    }

    public static BindUsdtModule_ProvideBindUsdtModelFactory create(BindUsdtModule bindUsdtModule, Provider<BindUsdtModel> provider) {
        return new BindUsdtModule_ProvideBindUsdtModelFactory(bindUsdtModule, provider);
    }

    public static BindUsdtContract.Model proxyProvideBindUsdtModel(BindUsdtModule bindUsdtModule, BindUsdtModel bindUsdtModel) {
        return (BindUsdtContract.Model) Preconditions.checkNotNull(bindUsdtModule.provideBindUsdtModel(bindUsdtModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
