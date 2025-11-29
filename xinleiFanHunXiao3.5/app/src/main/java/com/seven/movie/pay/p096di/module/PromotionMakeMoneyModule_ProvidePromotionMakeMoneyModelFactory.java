package com.seven.movie.pay.p096di.module;

import com.seven.movie.pay.mvp.contract.PromotionMakeMoneyContract;
import com.seven.movie.pay.mvp.model.PromotionMakeMoneyModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* renamed from: com.seven.movie.pay.di.module.PromotionMakeMoneyModule_ProvidePromotionMakeMoneyModelFactory */
/* loaded from: classes2.dex */
public final class PromotionMakeMoneyModule_ProvidePromotionMakeMoneyModelFactory implements Factory<PromotionMakeMoneyContract.Model> {
    private final Provider<PromotionMakeMoneyModel> modelProvider;
    private final PromotionMakeMoneyModule module;

    public PromotionMakeMoneyModule_ProvidePromotionMakeMoneyModelFactory(PromotionMakeMoneyModule promotionMakeMoneyModule, Provider<PromotionMakeMoneyModel> provider) {
        this.module = promotionMakeMoneyModule;
        this.modelProvider = provider;
    }

    @Override // javax.inject.Provider
    public PromotionMakeMoneyContract.Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static PromotionMakeMoneyContract.Model provideInstance(PromotionMakeMoneyModule promotionMakeMoneyModule, Provider<PromotionMakeMoneyModel> provider) {
        return proxyProvidePromotionMakeMoneyModel(promotionMakeMoneyModule, provider.get());
    }

    public static PromotionMakeMoneyModule_ProvidePromotionMakeMoneyModelFactory create(PromotionMakeMoneyModule promotionMakeMoneyModule, Provider<PromotionMakeMoneyModel> provider) {
        return new PromotionMakeMoneyModule_ProvidePromotionMakeMoneyModelFactory(promotionMakeMoneyModule, provider);
    }

    public static PromotionMakeMoneyContract.Model proxyProvidePromotionMakeMoneyModel(PromotionMakeMoneyModule promotionMakeMoneyModule, PromotionMakeMoneyModel promotionMakeMoneyModel) {
        return (PromotionMakeMoneyContract.Model) Preconditions.checkNotNull(promotionMakeMoneyModule.providePromotionMakeMoneyModel(promotionMakeMoneyModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
