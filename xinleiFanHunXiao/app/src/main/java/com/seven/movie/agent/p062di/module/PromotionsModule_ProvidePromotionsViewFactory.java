package com.seven.movie.agent.p062di.module;

import com.seven.movie.agent.mvp.contract.PromotionsContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* renamed from: com.seven.movie.agent.di.module.PromotionsModule_ProvidePromotionsViewFactory */
/* loaded from: classes9.dex */
public final class PromotionsModule_ProvidePromotionsViewFactory implements Factory<PromotionsContract.View> {
    private final PromotionsModule module;

    public PromotionsModule_ProvidePromotionsViewFactory(PromotionsModule promotionsModule) {
        this.module = promotionsModule;
    }

    @Override // javax.inject.Provider
    public PromotionsContract.View get() {
        return provideInstance(this.module);
    }

    public static PromotionsContract.View provideInstance(PromotionsModule promotionsModule) {
        return proxyProvidePromotionsView(promotionsModule);
    }

    public static PromotionsModule_ProvidePromotionsViewFactory create(PromotionsModule promotionsModule) {
        return new PromotionsModule_ProvidePromotionsViewFactory(promotionsModule);
    }

    public static PromotionsContract.View proxyProvidePromotionsView(PromotionsModule promotionsModule) {
        return (PromotionsContract.View) Preconditions.checkNotNull(promotionsModule.providePromotionsView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
