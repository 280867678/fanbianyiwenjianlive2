package com.seven.movie.pay.di.module;

import com.seven.movie.pay.mvp.contract.PromotionMakeMoneyContract.View;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

public final class PromotionMakeMoneyModule_ProvidePromotionMakeMoneyViewFactory implements Factory<View> {
    private final PromotionMakeMoneyModule module;

    public PromotionMakeMoneyModule_ProvidePromotionMakeMoneyViewFactory(PromotionMakeMoneyModule promotionMakeMoneyModule) {
        this.module = promotionMakeMoneyModule;
    }

    public View get() {
        return provideInstance(this.module);
    }

    public static View provideInstance(PromotionMakeMoneyModule promotionMakeMoneyModule) {
        return proxyProvidePromotionMakeMoneyView(promotionMakeMoneyModule);
    }

    public static PromotionMakeMoneyModule_ProvidePromotionMakeMoneyViewFactory create(PromotionMakeMoneyModule promotionMakeMoneyModule) {
        return new PromotionMakeMoneyModule_ProvidePromotionMakeMoneyViewFactory(promotionMakeMoneyModule);
    }

    public static View proxyProvidePromotionMakeMoneyView(PromotionMakeMoneyModule promotionMakeMoneyModule) {
        return (View) Preconditions.checkNotNull(promotionMakeMoneyModule.providePromotionMakeMoneyView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
