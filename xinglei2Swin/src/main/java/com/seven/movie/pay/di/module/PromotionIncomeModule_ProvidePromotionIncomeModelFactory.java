package com.seven.movie.pay.di.module;

import com.seven.movie.pay.mvp.contract.PromotionIncomeContract.Model;
import com.seven.movie.pay.mvp.model.PromotionIncomeModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

public final class PromotionIncomeModule_ProvidePromotionIncomeModelFactory implements Factory<Model> {
    private final Provider<PromotionIncomeModel> modelProvider;
    private final PromotionIncomeModule module;

    public PromotionIncomeModule_ProvidePromotionIncomeModelFactory(PromotionIncomeModule promotionIncomeModule, Provider<PromotionIncomeModel> provider) {
        this.module = promotionIncomeModule;
        this.modelProvider = provider;
    }

    public Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static Model provideInstance(PromotionIncomeModule promotionIncomeModule, Provider<PromotionIncomeModel> provider) {
        return proxyProvidePromotionIncomeModel(promotionIncomeModule, (PromotionIncomeModel) provider.get());
    }

    public static PromotionIncomeModule_ProvidePromotionIncomeModelFactory create(PromotionIncomeModule promotionIncomeModule, Provider<PromotionIncomeModel> provider) {
        return new PromotionIncomeModule_ProvidePromotionIncomeModelFactory(promotionIncomeModule, provider);
    }

    public static Model proxyProvidePromotionIncomeModel(PromotionIncomeModule promotionIncomeModule, PromotionIncomeModel promotionIncomeModel) {
        return (Model) Preconditions.checkNotNull(promotionIncomeModule.providePromotionIncomeModel(promotionIncomeModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
