package com.seven.movie.user.p112di.module;

import com.seven.movie.user.mvp.contract.PromotionVipNewContract;
import com.seven.movie.user.mvp.model.PromotionVipNewModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* renamed from: com.seven.movie.user.di.module.PromotionVipNewModule_ProvidePromotionVipNewModelFactory */
/* loaded from: classes6.dex */
public final class PromotionVipNewModule_ProvidePromotionVipNewModelFactory implements Factory<PromotionVipNewContract.Model> {
    private final Provider<PromotionVipNewModel> modelProvider;
    private final PromotionVipNewModule module;

    public PromotionVipNewModule_ProvidePromotionVipNewModelFactory(PromotionVipNewModule promotionVipNewModule, Provider<PromotionVipNewModel> provider) {
        this.module = promotionVipNewModule;
        this.modelProvider = provider;
    }

    @Override // javax.inject.Provider
    public PromotionVipNewContract.Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static PromotionVipNewContract.Model provideInstance(PromotionVipNewModule promotionVipNewModule, Provider<PromotionVipNewModel> provider) {
        return proxyProvidePromotionVipNewModel(promotionVipNewModule, provider.get());
    }

    public static PromotionVipNewModule_ProvidePromotionVipNewModelFactory create(PromotionVipNewModule promotionVipNewModule, Provider<PromotionVipNewModel> provider) {
        return new PromotionVipNewModule_ProvidePromotionVipNewModelFactory(promotionVipNewModule, provider);
    }

    public static PromotionVipNewContract.Model proxyProvidePromotionVipNewModel(PromotionVipNewModule promotionVipNewModule, PromotionVipNewModel promotionVipNewModel) {
        return (PromotionVipNewContract.Model) Preconditions.checkNotNull(promotionVipNewModule.providePromotionVipNewModel(promotionVipNewModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
