package com.seven.movie.pay.di.module;

import com.seven.movie.pay.mvp.contract.BindUsdtContract.View;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

public final class BindUsdtModule_ProvideBindUsdtViewFactory implements Factory<View> {
    private final BindUsdtModule module;

    public BindUsdtModule_ProvideBindUsdtViewFactory(BindUsdtModule bindUsdtModule) {
        this.module = bindUsdtModule;
    }

    public View get() {
        return provideInstance(this.module);
    }

    public static View provideInstance(BindUsdtModule bindUsdtModule) {
        return proxyProvideBindUsdtView(bindUsdtModule);
    }

    public static BindUsdtModule_ProvideBindUsdtViewFactory create(BindUsdtModule bindUsdtModule) {
        return new BindUsdtModule_ProvideBindUsdtViewFactory(bindUsdtModule);
    }

    public static View proxyProvideBindUsdtView(BindUsdtModule bindUsdtModule) {
        return (View) Preconditions.checkNotNull(bindUsdtModule.provideBindUsdtView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
