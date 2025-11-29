package com.seven.movie.user.p112di.module;

import com.seven.movie.user.mvp.contract.PromotionVipNew1Contract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* renamed from: com.seven.movie.user.di.module.PromotionVipNew1Module_ProvidePromotionVipNew1ViewFactory */
/* loaded from: classes6.dex */
public final class PromotionVipNew1Module_ProvidePromotionVipNew1ViewFactory implements Factory<PromotionVipNew1Contract.View> {
    private final PromotionVipNew1Module module;

    public PromotionVipNew1Module_ProvidePromotionVipNew1ViewFactory(PromotionVipNew1Module promotionVipNew1Module) {
        this.module = promotionVipNew1Module;
    }

    @Override // javax.inject.Provider
    public PromotionVipNew1Contract.View get() {
        return provideInstance(this.module);
    }

    public static PromotionVipNew1Contract.View provideInstance(PromotionVipNew1Module promotionVipNew1Module) {
        return proxyProvidePromotionVipNew1View(promotionVipNew1Module);
    }

    public static PromotionVipNew1Module_ProvidePromotionVipNew1ViewFactory create(PromotionVipNew1Module promotionVipNew1Module) {
        return new PromotionVipNew1Module_ProvidePromotionVipNew1ViewFactory(promotionVipNew1Module);
    }

    public static PromotionVipNew1Contract.View proxyProvidePromotionVipNew1View(PromotionVipNew1Module promotionVipNew1Module) {
        return (PromotionVipNew1Contract.View) Preconditions.checkNotNull(promotionVipNew1Module.providePromotionVipNew1View(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
