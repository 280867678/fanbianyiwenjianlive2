package com.seven.movie.pay.p096di.module;

import com.seven.movie.pay.mvp.contract.BindFlashUsdtContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* renamed from: com.seven.movie.pay.di.module.BindFlashUsdtModule_ProvideBindFlashUsdtViewFactory */
/* loaded from: classes2.dex */
public final class BindFlashUsdtModule_ProvideBindFlashUsdtViewFactory implements Factory<BindFlashUsdtContract.View> {
    private final BindFlashUsdtModule module;

    public BindFlashUsdtModule_ProvideBindFlashUsdtViewFactory(BindFlashUsdtModule bindFlashUsdtModule) {
        this.module = bindFlashUsdtModule;
    }

    @Override // javax.inject.Provider
    public BindFlashUsdtContract.View get() {
        return provideInstance(this.module);
    }

    public static BindFlashUsdtContract.View provideInstance(BindFlashUsdtModule bindFlashUsdtModule) {
        return proxyProvideBindFlashUsdtView(bindFlashUsdtModule);
    }

    public static BindFlashUsdtModule_ProvideBindFlashUsdtViewFactory create(BindFlashUsdtModule bindFlashUsdtModule) {
        return new BindFlashUsdtModule_ProvideBindFlashUsdtViewFactory(bindFlashUsdtModule);
    }

    public static BindFlashUsdtContract.View proxyProvideBindFlashUsdtView(BindFlashUsdtModule bindFlashUsdtModule) {
        return (BindFlashUsdtContract.View) Preconditions.checkNotNull(bindFlashUsdtModule.provideBindFlashUsdtView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
