package com.seven.movie.pay.di.module;

import com.seven.movie.pay.mvp.contract.WalletTutorialsContract.Model;
import com.seven.movie.pay.mvp.model.WalletTutorialsModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

public final class WalletTutorialsModule_ProvideWalletTutorialsModelFactory implements Factory<Model> {
    private final Provider<WalletTutorialsModel> modelProvider;
    private final WalletTutorialsModule module;

    public WalletTutorialsModule_ProvideWalletTutorialsModelFactory(WalletTutorialsModule walletTutorialsModule, Provider<WalletTutorialsModel> provider) {
        this.module = walletTutorialsModule;
        this.modelProvider = provider;
    }

    public Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static Model provideInstance(WalletTutorialsModule walletTutorialsModule, Provider<WalletTutorialsModel> provider) {
        return proxyProvideWalletTutorialsModel(walletTutorialsModule, (WalletTutorialsModel) provider.get());
    }

    public static WalletTutorialsModule_ProvideWalletTutorialsModelFactory create(WalletTutorialsModule walletTutorialsModule, Provider<WalletTutorialsModel> provider) {
        return new WalletTutorialsModule_ProvideWalletTutorialsModelFactory(walletTutorialsModule, provider);
    }

    public static Model proxyProvideWalletTutorialsModel(WalletTutorialsModule walletTutorialsModule, WalletTutorialsModel walletTutorialsModel) {
        return (Model) Preconditions.checkNotNull(walletTutorialsModule.provideWalletTutorialsModel(walletTutorialsModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
