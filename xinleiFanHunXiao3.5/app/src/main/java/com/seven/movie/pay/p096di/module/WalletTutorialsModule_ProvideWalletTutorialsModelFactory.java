package com.seven.movie.pay.p096di.module;

import com.seven.movie.pay.mvp.contract.WalletTutorialsContract;
import com.seven.movie.pay.mvp.model.WalletTutorialsModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* renamed from: com.seven.movie.pay.di.module.WalletTutorialsModule_ProvideWalletTutorialsModelFactory */
/* loaded from: classes2.dex */
public final class WalletTutorialsModule_ProvideWalletTutorialsModelFactory implements Factory<WalletTutorialsContract.Model> {
    private final Provider<WalletTutorialsModel> modelProvider;
    private final WalletTutorialsModule module;

    public WalletTutorialsModule_ProvideWalletTutorialsModelFactory(WalletTutorialsModule walletTutorialsModule, Provider<WalletTutorialsModel> provider) {
        this.module = walletTutorialsModule;
        this.modelProvider = provider;
    }

    @Override // javax.inject.Provider
    public WalletTutorialsContract.Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static WalletTutorialsContract.Model provideInstance(WalletTutorialsModule walletTutorialsModule, Provider<WalletTutorialsModel> provider) {
        return proxyProvideWalletTutorialsModel(walletTutorialsModule, provider.get());
    }

    public static WalletTutorialsModule_ProvideWalletTutorialsModelFactory create(WalletTutorialsModule walletTutorialsModule, Provider<WalletTutorialsModel> provider) {
        return new WalletTutorialsModule_ProvideWalletTutorialsModelFactory(walletTutorialsModule, provider);
    }

    public static WalletTutorialsContract.Model proxyProvideWalletTutorialsModel(WalletTutorialsModule walletTutorialsModule, WalletTutorialsModel walletTutorialsModel) {
        return (WalletTutorialsContract.Model) Preconditions.checkNotNull(walletTutorialsModule.provideWalletTutorialsModel(walletTutorialsModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
