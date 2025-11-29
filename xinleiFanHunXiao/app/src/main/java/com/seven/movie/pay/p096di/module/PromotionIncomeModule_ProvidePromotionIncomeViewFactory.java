package com.seven.movie.pay.p096di.module;

import com.seven.movie.pay.mvp.contract.PromotionIncomeContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* renamed from: com.seven.movie.pay.di.module.PromotionIncomeModule_ProvidePromotionIncomeViewFactory */
/* loaded from: classes2.dex */
public final class PromotionIncomeModule_ProvidePromotionIncomeViewFactory implements Factory<PromotionIncomeContract.View> {
    private final PromotionIncomeModule module;

    public PromotionIncomeModule_ProvidePromotionIncomeViewFactory(PromotionIncomeModule promotionIncomeModule) {
        this.module = promotionIncomeModule;
    }

    @Override // javax.inject.Provider
    public PromotionIncomeContract.View get() {
        return provideInstance(this.module);
    }

    public static PromotionIncomeContract.View provideInstance(PromotionIncomeModule promotionIncomeModule) {
        return proxyProvidePromotionIncomeView(promotionIncomeModule);
    }

    public static PromotionIncomeModule_ProvidePromotionIncomeViewFactory create(PromotionIncomeModule promotionIncomeModule) {
        return new PromotionIncomeModule_ProvidePromotionIncomeViewFactory(promotionIncomeModule);
    }

    public static PromotionIncomeContract.View proxyProvidePromotionIncomeView(PromotionIncomeModule promotionIncomeModule) {
        return (PromotionIncomeContract.View) Preconditions.checkNotNull(promotionIncomeModule.providePromotionIncomeView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
