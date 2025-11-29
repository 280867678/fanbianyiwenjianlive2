package com.seven.movie.pay.di.module;

import com.seven.movie.pay.mvp.contract.WalletWithdrawTipsContract.Model;
import com.seven.movie.pay.mvp.model.WalletWithdrawTipsModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

public final class WalletWithdrawTipsModule_ProvideWalletWithdrawTipsModelFactory implements Factory<Model> {
    private final Provider<WalletWithdrawTipsModel> modelProvider;
    private final WalletWithdrawTipsModule module;

    public WalletWithdrawTipsModule_ProvideWalletWithdrawTipsModelFactory(WalletWithdrawTipsModule walletWithdrawTipsModule, Provider<WalletWithdrawTipsModel> provider) {
        this.module = walletWithdrawTipsModule;
        this.modelProvider = provider;
    }

    public Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static Model provideInstance(WalletWithdrawTipsModule walletWithdrawTipsModule, Provider<WalletWithdrawTipsModel> provider) {
        return proxyProvideWalletWithdrawTipsModel(walletWithdrawTipsModule, (WalletWithdrawTipsModel) provider.get());
    }

    public static WalletWithdrawTipsModule_ProvideWalletWithdrawTipsModelFactory create(WalletWithdrawTipsModule walletWithdrawTipsModule, Provider<WalletWithdrawTipsModel> provider) {
        return new WalletWithdrawTipsModule_ProvideWalletWithdrawTipsModelFactory(walletWithdrawTipsModule, provider);
    }

    public static Model proxyProvideWalletWithdrawTipsModel(WalletWithdrawTipsModule walletWithdrawTipsModule, WalletWithdrawTipsModel walletWithdrawTipsModel) {
        return (Model) Preconditions.checkNotNull(walletWithdrawTipsModule.provideWalletWithdrawTipsModel(walletWithdrawTipsModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
