package com.seven.movie.user.p112di.module;

import com.seven.movie.user.mvp.contract.RedemptionCodeContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* renamed from: com.seven.movie.user.di.module.RedemptionCodeModule_ProvideRedemptionCodeViewFactory */
/* loaded from: classes6.dex */
public final class RedemptionCodeModule_ProvideRedemptionCodeViewFactory implements Factory<RedemptionCodeContract.View> {
    private final RedemptionCodeModule module;

    public RedemptionCodeModule_ProvideRedemptionCodeViewFactory(RedemptionCodeModule redemptionCodeModule) {
        this.module = redemptionCodeModule;
    }

    @Override // javax.inject.Provider
    public RedemptionCodeContract.View get() {
        return provideInstance(this.module);
    }

    public static RedemptionCodeContract.View provideInstance(RedemptionCodeModule redemptionCodeModule) {
        return proxyProvideRedemptionCodeView(redemptionCodeModule);
    }

    public static RedemptionCodeModule_ProvideRedemptionCodeViewFactory create(RedemptionCodeModule redemptionCodeModule) {
        return new RedemptionCodeModule_ProvideRedemptionCodeViewFactory(redemptionCodeModule);
    }

    public static RedemptionCodeContract.View proxyProvideRedemptionCodeView(RedemptionCodeModule redemptionCodeModule) {
        return (RedemptionCodeContract.View) Preconditions.checkNotNull(redemptionCodeModule.provideRedemptionCodeView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
