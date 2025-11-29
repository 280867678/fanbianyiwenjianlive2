package com.seven.movie.pay.p096di.module;

import com.seven.movie.pay.mvp.contract.PromotionMakeMoneyContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* renamed from: com.seven.movie.pay.di.module.PromotionMakeMoneyModule_ProvidePromotionMakeMoneyViewFactory */
/* loaded from: classes2.dex */
public final class PromotionMakeMoneyModule_ProvidePromotionMakeMoneyViewFactory implements Factory<PromotionMakeMoneyContract.View> {
    private final PromotionMakeMoneyModule module;

    public PromotionMakeMoneyModule_ProvidePromotionMakeMoneyViewFactory(PromotionMakeMoneyModule promotionMakeMoneyModule) {
        this.module = promotionMakeMoneyModule;
    }

    @Override // javax.inject.Provider
    public PromotionMakeMoneyContract.View get() {
        return provideInstance(this.module);
    }

    public static PromotionMakeMoneyContract.View provideInstance(PromotionMakeMoneyModule promotionMakeMoneyModule) {
        return proxyProvidePromotionMakeMoneyView(promotionMakeMoneyModule);
    }

    public static PromotionMakeMoneyModule_ProvidePromotionMakeMoneyViewFactory create(PromotionMakeMoneyModule promotionMakeMoneyModule) {
        return new PromotionMakeMoneyModule_ProvidePromotionMakeMoneyViewFactory(promotionMakeMoneyModule);
    }

    public static PromotionMakeMoneyContract.View proxyProvidePromotionMakeMoneyView(PromotionMakeMoneyModule promotionMakeMoneyModule) {
        return (PromotionMakeMoneyContract.View) Preconditions.checkNotNull(promotionMakeMoneyModule.providePromotionMakeMoneyView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
