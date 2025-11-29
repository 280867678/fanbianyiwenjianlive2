package com.seven.movie.pay.di.module;

import com.seven.movie.pay.mvp.contract.WalletWithdrawTipsContract.View;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

public final class WalletWithdrawTipsModule_ProvideWalletWithdrawTipsViewFactory implements Factory<View> {
    private final WalletWithdrawTipsModule module;

    public WalletWithdrawTipsModule_ProvideWalletWithdrawTipsViewFactory(WalletWithdrawTipsModule walletWithdrawTipsModule) {
        this.module = walletWithdrawTipsModule;
    }

    public View get() {
        return provideInstance(this.module);
    }

    public static View provideInstance(WalletWithdrawTipsModule walletWithdrawTipsModule) {
        return proxyProvideWalletWithdrawTipsView(walletWithdrawTipsModule);
    }

    public static WalletWithdrawTipsModule_ProvideWalletWithdrawTipsViewFactory create(WalletWithdrawTipsModule walletWithdrawTipsModule) {
        return new WalletWithdrawTipsModule_ProvideWalletWithdrawTipsViewFactory(walletWithdrawTipsModule);
    }

    public static View proxyProvideWalletWithdrawTipsView(WalletWithdrawTipsModule walletWithdrawTipsModule) {
        return (View) Preconditions.checkNotNull(walletWithdrawTipsModule.provideWalletWithdrawTipsView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
