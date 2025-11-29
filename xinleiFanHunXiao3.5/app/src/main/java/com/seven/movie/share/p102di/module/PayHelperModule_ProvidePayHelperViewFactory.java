package com.seven.movie.share.p102di.module;

import com.seven.movie.share.mvp.contract.PayHelperContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* renamed from: com.seven.movie.share.di.module.PayHelperModule_ProvidePayHelperViewFactory */
/* loaded from: classes3.dex */
public final class PayHelperModule_ProvidePayHelperViewFactory implements Factory<PayHelperContract.View> {
    private final PayHelperModule module;

    public PayHelperModule_ProvidePayHelperViewFactory(PayHelperModule payHelperModule) {
        this.module = payHelperModule;
    }

    @Override // javax.inject.Provider
    public PayHelperContract.View get() {
        return provideInstance(this.module);
    }

    public static PayHelperContract.View provideInstance(PayHelperModule payHelperModule) {
        return proxyProvidePayHelperView(payHelperModule);
    }

    public static PayHelperModule_ProvidePayHelperViewFactory create(PayHelperModule payHelperModule) {
        return new PayHelperModule_ProvidePayHelperViewFactory(payHelperModule);
    }

    public static PayHelperContract.View proxyProvidePayHelperView(PayHelperModule payHelperModule) {
        return (PayHelperContract.View) Preconditions.checkNotNull(payHelperModule.providePayHelperView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
