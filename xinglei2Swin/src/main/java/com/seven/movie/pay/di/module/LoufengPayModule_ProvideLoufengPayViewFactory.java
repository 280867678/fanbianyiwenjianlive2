package com.seven.movie.pay.di.module;

import com.seven.movie.pay.mvp.contract.LoufengPayContract.View;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

public final class LoufengPayModule_ProvideLoufengPayViewFactory implements Factory<View> {
    private final LoufengPayModule module;

    public LoufengPayModule_ProvideLoufengPayViewFactory(LoufengPayModule loufengPayModule) {
        this.module = loufengPayModule;
    }

    public View get() {
        return provideInstance(this.module);
    }

    public static View provideInstance(LoufengPayModule loufengPayModule) {
        return proxyProvideLoufengPayView(loufengPayModule);
    }

    public static LoufengPayModule_ProvideLoufengPayViewFactory create(LoufengPayModule loufengPayModule) {
        return new LoufengPayModule_ProvideLoufengPayViewFactory(loufengPayModule);
    }

    public static View proxyProvideLoufengPayView(LoufengPayModule loufengPayModule) {
        return (View) Preconditions.checkNotNull(loufengPayModule.provideLoufengPayView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
