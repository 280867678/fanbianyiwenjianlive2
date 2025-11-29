package com.seven.movie.pay.p096di.module;

import com.seven.movie.pay.mvp.contract.WalletTutorialsContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* renamed from: com.seven.movie.pay.di.module.WalletTutorialsModule_ProvideWalletTutorialsViewFactory */
/* loaded from: classes2.dex */
public final class WalletTutorialsModule_ProvideWalletTutorialsViewFactory implements Factory<WalletTutorialsContract.View> {
    private final WalletTutorialsModule module;

    public WalletTutorialsModule_ProvideWalletTutorialsViewFactory(WalletTutorialsModule walletTutorialsModule) {
        this.module = walletTutorialsModule;
    }

    @Override // javax.inject.Provider
    public WalletTutorialsContract.View get() {
        return provideInstance(this.module);
    }

    public static WalletTutorialsContract.View provideInstance(WalletTutorialsModule walletTutorialsModule) {
        return proxyProvideWalletTutorialsView(walletTutorialsModule);
    }

    public static WalletTutorialsModule_ProvideWalletTutorialsViewFactory create(WalletTutorialsModule walletTutorialsModule) {
        return new WalletTutorialsModule_ProvideWalletTutorialsViewFactory(walletTutorialsModule);
    }

    public static WalletTutorialsContract.View proxyProvideWalletTutorialsView(WalletTutorialsModule walletTutorialsModule) {
        return (WalletTutorialsContract.View) Preconditions.checkNotNull(walletTutorialsModule.provideWalletTutorialsView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
