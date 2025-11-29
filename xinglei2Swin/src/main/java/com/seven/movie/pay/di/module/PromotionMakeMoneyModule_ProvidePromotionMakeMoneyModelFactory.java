package com.seven.movie.pay.di.module;

import com.seven.movie.pay.mvp.contract.PromotionMakeMoneyContract.Model;
import com.seven.movie.pay.mvp.model.PromotionMakeMoneyModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

public final class PromotionMakeMoneyModule_ProvidePromotionMakeMoneyModelFactory implements Factory<Model> {
    private final Provider<PromotionMakeMoneyModel> modelProvider;
    private final PromotionMakeMoneyModule module;

    public PromotionMakeMoneyModule_ProvidePromotionMakeMoneyModelFactory(PromotionMakeMoneyModule promotionMakeMoneyModule, Provider<PromotionMakeMoneyModel> provider) {
        this.module = promotionMakeMoneyModule;
        this.modelProvider = provider;
    }

    public Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static Model provideInstance(PromotionMakeMoneyModule promotionMakeMoneyModule, Provider<PromotionMakeMoneyModel> provider) {
        return proxyProvidePromotionMakeMoneyModel(promotionMakeMoneyModule, (PromotionMakeMoneyModel) provider.get());
    }

    public static PromotionMakeMoneyModule_ProvidePromotionMakeMoneyModelFactory create(PromotionMakeMoneyModule promotionMakeMoneyModule, Provider<PromotionMakeMoneyModel> provider) {
        return new PromotionMakeMoneyModule_ProvidePromotionMakeMoneyModelFactory(promotionMakeMoneyModule, provider);
    }

    public static Model proxyProvidePromotionMakeMoneyModel(PromotionMakeMoneyModule promotionMakeMoneyModule, PromotionMakeMoneyModel promotionMakeMoneyModel) {
        return (Model) Preconditions.checkNotNull(promotionMakeMoneyModule.providePromotionMakeMoneyModel(promotionMakeMoneyModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
