package com.seven.movie.pay.p096di.module;

import com.seven.movie.pay.mvp.contract.PromotionIncomeContract;
import com.seven.movie.pay.mvp.model.PromotionIncomeModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* renamed from: com.seven.movie.pay.di.module.PromotionIncomeModule_ProvidePromotionIncomeModelFactory */
/* loaded from: classes2.dex */
public final class PromotionIncomeModule_ProvidePromotionIncomeModelFactory implements Factory<PromotionIncomeContract.Model> {
    private final Provider<PromotionIncomeModel> modelProvider;
    private final PromotionIncomeModule module;

    public PromotionIncomeModule_ProvidePromotionIncomeModelFactory(PromotionIncomeModule promotionIncomeModule, Provider<PromotionIncomeModel> provider) {
        this.module = promotionIncomeModule;
        this.modelProvider = provider;
    }

    @Override // javax.inject.Provider
    public PromotionIncomeContract.Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static PromotionIncomeContract.Model provideInstance(PromotionIncomeModule promotionIncomeModule, Provider<PromotionIncomeModel> provider) {
        return proxyProvidePromotionIncomeModel(promotionIncomeModule, provider.get());
    }

    public static PromotionIncomeModule_ProvidePromotionIncomeModelFactory create(PromotionIncomeModule promotionIncomeModule, Provider<PromotionIncomeModel> provider) {
        return new PromotionIncomeModule_ProvidePromotionIncomeModelFactory(promotionIncomeModule, provider);
    }

    public static PromotionIncomeContract.Model proxyProvidePromotionIncomeModel(PromotionIncomeModule promotionIncomeModule, PromotionIncomeModel promotionIncomeModel) {
        return (PromotionIncomeContract.Model) Preconditions.checkNotNull(promotionIncomeModule.providePromotionIncomeModel(promotionIncomeModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
