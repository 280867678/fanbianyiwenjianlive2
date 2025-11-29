package com.seven.movie.user.p112di.module;

import com.seven.movie.user.mvp.contract.PromotionVipNewContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* renamed from: com.seven.movie.user.di.module.PromotionVipNewModule_ProvidePromotionVipNewViewFactory */
/* loaded from: classes6.dex */
public final class PromotionVipNewModule_ProvidePromotionVipNewViewFactory implements Factory<PromotionVipNewContract.View> {
    private final PromotionVipNewModule module;

    public PromotionVipNewModule_ProvidePromotionVipNewViewFactory(PromotionVipNewModule promotionVipNewModule) {
        this.module = promotionVipNewModule;
    }

    @Override // javax.inject.Provider
    public PromotionVipNewContract.View get() {
        return provideInstance(this.module);
    }

    public static PromotionVipNewContract.View provideInstance(PromotionVipNewModule promotionVipNewModule) {
        return proxyProvidePromotionVipNewView(promotionVipNewModule);
    }

    public static PromotionVipNewModule_ProvidePromotionVipNewViewFactory create(PromotionVipNewModule promotionVipNewModule) {
        return new PromotionVipNewModule_ProvidePromotionVipNewViewFactory(promotionVipNewModule);
    }

    public static PromotionVipNewContract.View proxyProvidePromotionVipNewView(PromotionVipNewModule promotionVipNewModule) {
        return (PromotionVipNewContract.View) Preconditions.checkNotNull(promotionVipNewModule.providePromotionVipNewView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
