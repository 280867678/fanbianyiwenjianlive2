package com.seven.movie.pay.p096di.module;

import com.seven.movie.pay.mvp.contract.WalletWithdrawTipsContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* renamed from: com.seven.movie.pay.di.module.WalletWithdrawTipsModule_ProvideWalletWithdrawTipsViewFactory */
/* loaded from: classes2.dex */
public final class WalletWithdrawTipsModule_ProvideWalletWithdrawTipsViewFactory implements Factory<WalletWithdrawTipsContract.View> {
    private final WalletWithdrawTipsModule module;

    public WalletWithdrawTipsModule_ProvideWalletWithdrawTipsViewFactory(WalletWithdrawTipsModule walletWithdrawTipsModule) {
        this.module = walletWithdrawTipsModule;
    }

    @Override // javax.inject.Provider
    public WalletWithdrawTipsContract.View get() {
        return provideInstance(this.module);
    }

    public static WalletWithdrawTipsContract.View provideInstance(WalletWithdrawTipsModule walletWithdrawTipsModule) {
        return proxyProvideWalletWithdrawTipsView(walletWithdrawTipsModule);
    }

    public static WalletWithdrawTipsModule_ProvideWalletWithdrawTipsViewFactory create(WalletWithdrawTipsModule walletWithdrawTipsModule) {
        return new WalletWithdrawTipsModule_ProvideWalletWithdrawTipsViewFactory(walletWithdrawTipsModule);
    }

    public static WalletWithdrawTipsContract.View proxyProvideWalletWithdrawTipsView(WalletWithdrawTipsModule walletWithdrawTipsModule) {
        return (WalletWithdrawTipsContract.View) Preconditions.checkNotNull(walletWithdrawTipsModule.provideWalletWithdrawTipsView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
