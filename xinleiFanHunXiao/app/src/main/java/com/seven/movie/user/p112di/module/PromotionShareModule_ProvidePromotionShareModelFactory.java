package com.seven.movie.user.p112di.module;

import com.seven.movie.user.mvp.contract.PromotionShareContract;
import com.seven.movie.user.mvp.model.PromotionShareModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* renamed from: com.seven.movie.user.di.module.PromotionShareModule_ProvidePromotionShareModelFactory */
/* loaded from: classes6.dex */
public final class PromotionShareModule_ProvidePromotionShareModelFactory implements Factory<PromotionShareContract.Model> {
    private final Provider<PromotionShareModel> modelProvider;
    private final PromotionShareModule module;

    public PromotionShareModule_ProvidePromotionShareModelFactory(PromotionShareModule promotionShareModule, Provider<PromotionShareModel> provider) {
        this.module = promotionShareModule;
        this.modelProvider = provider;
    }

    @Override // javax.inject.Provider
    public PromotionShareContract.Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static PromotionShareContract.Model provideInstance(PromotionShareModule promotionShareModule, Provider<PromotionShareModel> provider) {
        return proxyProvidePromotionShareModel(promotionShareModule, provider.get());
    }

    public static PromotionShareModule_ProvidePromotionShareModelFactory create(PromotionShareModule promotionShareModule, Provider<PromotionShareModel> provider) {
        return new PromotionShareModule_ProvidePromotionShareModelFactory(promotionShareModule, provider);
    }

    public static PromotionShareContract.Model proxyProvidePromotionShareModel(PromotionShareModule promotionShareModule, PromotionShareModel promotionShareModel) {
        return (PromotionShareContract.Model) Preconditions.checkNotNull(promotionShareModule.providePromotionShareModel(promotionShareModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
