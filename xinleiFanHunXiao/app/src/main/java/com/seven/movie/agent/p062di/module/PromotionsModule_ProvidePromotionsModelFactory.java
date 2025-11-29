package com.seven.movie.agent.p062di.module;

import com.seven.movie.agent.mvp.contract.PromotionsContract;
import com.seven.movie.agent.mvp.model.PromotionsModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* renamed from: com.seven.movie.agent.di.module.PromotionsModule_ProvidePromotionsModelFactory */
/* loaded from: classes9.dex */
public final class PromotionsModule_ProvidePromotionsModelFactory implements Factory<PromotionsContract.Model> {
    private final Provider<PromotionsModel> modelProvider;
    private final PromotionsModule module;

    public PromotionsModule_ProvidePromotionsModelFactory(PromotionsModule promotionsModule, Provider<PromotionsModel> provider) {
        this.module = promotionsModule;
        this.modelProvider = provider;
    }

    @Override // javax.inject.Provider
    public PromotionsContract.Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static PromotionsContract.Model provideInstance(PromotionsModule promotionsModule, Provider<PromotionsModel> provider) {
        return proxyProvidePromotionsModel(promotionsModule, provider.get());
    }

    public static PromotionsModule_ProvidePromotionsModelFactory create(PromotionsModule promotionsModule, Provider<PromotionsModel> provider) {
        return new PromotionsModule_ProvidePromotionsModelFactory(promotionsModule, provider);
    }

    public static PromotionsContract.Model proxyProvidePromotionsModel(PromotionsModule promotionsModule, PromotionsModel promotionsModel) {
        return (PromotionsContract.Model) Preconditions.checkNotNull(promotionsModule.providePromotionsModel(promotionsModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
