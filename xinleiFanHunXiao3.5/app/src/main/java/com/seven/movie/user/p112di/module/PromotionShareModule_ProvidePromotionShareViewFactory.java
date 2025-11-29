package com.seven.movie.user.p112di.module;

import com.seven.movie.user.mvp.contract.PromotionShareContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* renamed from: com.seven.movie.user.di.module.PromotionShareModule_ProvidePromotionShareViewFactory */
/* loaded from: classes6.dex */
public final class PromotionShareModule_ProvidePromotionShareViewFactory implements Factory<PromotionShareContract.View> {
    private final PromotionShareModule module;

    public PromotionShareModule_ProvidePromotionShareViewFactory(PromotionShareModule promotionShareModule) {
        this.module = promotionShareModule;
    }

    @Override // javax.inject.Provider
    public PromotionShareContract.View get() {
        return provideInstance(this.module);
    }

    public static PromotionShareContract.View provideInstance(PromotionShareModule promotionShareModule) {
        return proxyProvidePromotionShareView(promotionShareModule);
    }

    public static PromotionShareModule_ProvidePromotionShareViewFactory create(PromotionShareModule promotionShareModule) {
        return new PromotionShareModule_ProvidePromotionShareViewFactory(promotionShareModule);
    }

    public static PromotionShareContract.View proxyProvidePromotionShareView(PromotionShareModule promotionShareModule) {
        return (PromotionShareContract.View) Preconditions.checkNotNull(promotionShareModule.providePromotionShareView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
