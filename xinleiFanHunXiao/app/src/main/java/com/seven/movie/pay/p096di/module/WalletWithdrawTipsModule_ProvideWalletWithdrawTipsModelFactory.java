package com.seven.movie.pay.p096di.module;

import com.seven.movie.pay.mvp.contract.WalletWithdrawTipsContract;
import com.seven.movie.pay.mvp.model.WalletWithdrawTipsModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* renamed from: com.seven.movie.pay.di.module.WalletWithdrawTipsModule_ProvideWalletWithdrawTipsModelFactory */
/* loaded from: classes2.dex */
public final class WalletWithdrawTipsModule_ProvideWalletWithdrawTipsModelFactory implements Factory<WalletWithdrawTipsContract.Model> {
    private final Provider<WalletWithdrawTipsModel> modelProvider;
    private final WalletWithdrawTipsModule module;

    public WalletWithdrawTipsModule_ProvideWalletWithdrawTipsModelFactory(WalletWithdrawTipsModule walletWithdrawTipsModule, Provider<WalletWithdrawTipsModel> provider) {
        this.module = walletWithdrawTipsModule;
        this.modelProvider = provider;
    }

    @Override // javax.inject.Provider
    public WalletWithdrawTipsContract.Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static WalletWithdrawTipsContract.Model provideInstance(WalletWithdrawTipsModule walletWithdrawTipsModule, Provider<WalletWithdrawTipsModel> provider) {
        return proxyProvideWalletWithdrawTipsModel(walletWithdrawTipsModule, provider.get());
    }

    public static WalletWithdrawTipsModule_ProvideWalletWithdrawTipsModelFactory create(WalletWithdrawTipsModule walletWithdrawTipsModule, Provider<WalletWithdrawTipsModel> provider) {
        return new WalletWithdrawTipsModule_ProvideWalletWithdrawTipsModelFactory(walletWithdrawTipsModule, provider);
    }

    public static WalletWithdrawTipsContract.Model proxyProvideWalletWithdrawTipsModel(WalletWithdrawTipsModule walletWithdrawTipsModule, WalletWithdrawTipsModel walletWithdrawTipsModel) {
        return (WalletWithdrawTipsContract.Model) Preconditions.checkNotNull(walletWithdrawTipsModule.provideWalletWithdrawTipsModel(walletWithdrawTipsModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
