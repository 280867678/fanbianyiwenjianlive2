package com.seven.movie.pay.p096di.module;

import com.seven.movie.pay.mvp.contract.BindFlashUsdtContract;
import com.seven.movie.pay.mvp.model.BindFlashUsdtModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* renamed from: com.seven.movie.pay.di.module.BindFlashUsdtModule_ProvideBindFlashUsdtModelFactory */
/* loaded from: classes2.dex */
public final class BindFlashUsdtModule_ProvideBindFlashUsdtModelFactory implements Factory<BindFlashUsdtContract.Model> {
    private final Provider<BindFlashUsdtModel> modelProvider;
    private final BindFlashUsdtModule module;

    public BindFlashUsdtModule_ProvideBindFlashUsdtModelFactory(BindFlashUsdtModule bindFlashUsdtModule, Provider<BindFlashUsdtModel> provider) {
        this.module = bindFlashUsdtModule;
        this.modelProvider = provider;
    }

    @Override // javax.inject.Provider
    public BindFlashUsdtContract.Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static BindFlashUsdtContract.Model provideInstance(BindFlashUsdtModule bindFlashUsdtModule, Provider<BindFlashUsdtModel> provider) {
        return proxyProvideBindFlashUsdtModel(bindFlashUsdtModule, provider.get());
    }

    public static BindFlashUsdtModule_ProvideBindFlashUsdtModelFactory create(BindFlashUsdtModule bindFlashUsdtModule, Provider<BindFlashUsdtModel> provider) {
        return new BindFlashUsdtModule_ProvideBindFlashUsdtModelFactory(bindFlashUsdtModule, provider);
    }

    public static BindFlashUsdtContract.Model proxyProvideBindFlashUsdtModel(BindFlashUsdtModule bindFlashUsdtModule, BindFlashUsdtModel bindFlashUsdtModel) {
        return (BindFlashUsdtContract.Model) Preconditions.checkNotNull(bindFlashUsdtModule.provideBindFlashUsdtModel(bindFlashUsdtModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
