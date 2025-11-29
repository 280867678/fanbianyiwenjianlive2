package com.seven.movie.pay.di.module;

import com.seven.movie.pay.mvp.contract.PromotionIncomeContract.View;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

public final class PromotionIncomeModule_ProvidePromotionIncomeViewFactory implements Factory<View> {
    private final PromotionIncomeModule module;

    public PromotionIncomeModule_ProvidePromotionIncomeViewFactory(PromotionIncomeModule promotionIncomeModule) {
        this.module = promotionIncomeModule;
    }

    public View get() {
        return provideInstance(this.module);
    }

    public static View provideInstance(PromotionIncomeModule promotionIncomeModule) {
        return proxyProvidePromotionIncomeView(promotionIncomeModule);
    }

    public static PromotionIncomeModule_ProvidePromotionIncomeViewFactory create(PromotionIncomeModule promotionIncomeModule) {
        return new PromotionIncomeModule_ProvidePromotionIncomeViewFactory(promotionIncomeModule);
    }

    public static View proxyProvidePromotionIncomeView(PromotionIncomeModule promotionIncomeModule) {
        return (View) Preconditions.checkNotNull(promotionIncomeModule.providePromotionIncomeView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
