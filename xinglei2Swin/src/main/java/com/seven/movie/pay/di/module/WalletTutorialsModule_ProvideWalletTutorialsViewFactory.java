package com.seven.movie.pay.di.module;

import com.seven.movie.pay.mvp.contract.WalletTutorialsContract.View;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

public final class WalletTutorialsModule_ProvideWalletTutorialsViewFactory implements Factory<View> {
    private final WalletTutorialsModule module;

    public WalletTutorialsModule_ProvideWalletTutorialsViewFactory(WalletTutorialsModule walletTutorialsModule) {
        this.module = walletTutorialsModule;
    }

    public View get() {
        return provideInstance(this.module);
    }

    public static View provideInstance(WalletTutorialsModule walletTutorialsModule) {
        return proxyProvideWalletTutorialsView(walletTutorialsModule);
    }

    public static WalletTutorialsModule_ProvideWalletTutorialsViewFactory create(WalletTutorialsModule walletTutorialsModule) {
        return new WalletTutorialsModule_ProvideWalletTutorialsViewFactory(walletTutorialsModule);
    }

    public static View proxyProvideWalletTutorialsView(WalletTutorialsModule walletTutorialsModule) {
        return (View) Preconditions.checkNotNull(walletTutorialsModule.provideWalletTutorialsView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
