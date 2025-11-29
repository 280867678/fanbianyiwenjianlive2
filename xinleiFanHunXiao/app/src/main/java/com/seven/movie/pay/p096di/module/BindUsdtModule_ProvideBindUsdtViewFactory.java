package com.seven.movie.pay.p096di.module;

import com.seven.movie.pay.mvp.contract.BindUsdtContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* renamed from: com.seven.movie.pay.di.module.BindUsdtModule_ProvideBindUsdtViewFactory */
/* loaded from: classes2.dex */
public final class BindUsdtModule_ProvideBindUsdtViewFactory implements Factory<BindUsdtContract.View> {
    private final BindUsdtModule module;

    public BindUsdtModule_ProvideBindUsdtViewFactory(BindUsdtModule bindUsdtModule) {
        this.module = bindUsdtModule;
    }

    @Override // javax.inject.Provider
    public BindUsdtContract.View get() {
        return provideInstance(this.module);
    }

    public static BindUsdtContract.View provideInstance(BindUsdtModule bindUsdtModule) {
        return proxyProvideBindUsdtView(bindUsdtModule);
    }

    public static BindUsdtModule_ProvideBindUsdtViewFactory create(BindUsdtModule bindUsdtModule) {
        return new BindUsdtModule_ProvideBindUsdtViewFactory(bindUsdtModule);
    }

    public static BindUsdtContract.View proxyProvideBindUsdtView(BindUsdtModule bindUsdtModule) {
        return (BindUsdtContract.View) Preconditions.checkNotNull(bindUsdtModule.provideBindUsdtView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
