package com.seven.movie.pay.p096di.module;

import com.seven.movie.pay.mvp.contract.LoufengPayContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* renamed from: com.seven.movie.pay.di.module.LoufengPayModule_ProvideLoufengPayViewFactory */
/* loaded from: classes2.dex */
public final class LoufengPayModule_ProvideLoufengPayViewFactory implements Factory<LoufengPayContract.View> {
    private final LoufengPayModule module;

    public LoufengPayModule_ProvideLoufengPayViewFactory(LoufengPayModule loufengPayModule) {
        this.module = loufengPayModule;
    }

    @Override // javax.inject.Provider
    public LoufengPayContract.View get() {
        return provideInstance(this.module);
    }

    public static LoufengPayContract.View provideInstance(LoufengPayModule loufengPayModule) {
        return proxyProvideLoufengPayView(loufengPayModule);
    }

    public static LoufengPayModule_ProvideLoufengPayViewFactory create(LoufengPayModule loufengPayModule) {
        return new LoufengPayModule_ProvideLoufengPayViewFactory(loufengPayModule);
    }

    public static LoufengPayContract.View proxyProvideLoufengPayView(LoufengPayModule loufengPayModule) {
        return (LoufengPayContract.View) Preconditions.checkNotNull(loufengPayModule.provideLoufengPayView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
