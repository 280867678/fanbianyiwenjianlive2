package com.seven.movie.user.p112di.module;

import com.seven.movie.user.mvp.contract.PromotionVipNew1Contract;
import com.seven.movie.user.mvp.model.PromotionVipNew1Model;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* renamed from: com.seven.movie.user.di.module.PromotionVipNew1Module_ProvidePromotionVipNew1ModelFactory */
/* loaded from: classes6.dex */
public final class PromotionVipNew1Module_ProvidePromotionVipNew1ModelFactory implements Factory<PromotionVipNew1Contract.Model> {
    private final Provider<PromotionVipNew1Model> modelProvider;
    private final PromotionVipNew1Module module;

    public PromotionVipNew1Module_ProvidePromotionVipNew1ModelFactory(PromotionVipNew1Module promotionVipNew1Module, Provider<PromotionVipNew1Model> provider) {
        this.module = promotionVipNew1Module;
        this.modelProvider = provider;
    }

    @Override // javax.inject.Provider
    public PromotionVipNew1Contract.Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static PromotionVipNew1Contract.Model provideInstance(PromotionVipNew1Module promotionVipNew1Module, Provider<PromotionVipNew1Model> provider) {
        return proxyProvidePromotionVipNew1Model(promotionVipNew1Module, provider.get());
    }

    public static PromotionVipNew1Module_ProvidePromotionVipNew1ModelFactory create(PromotionVipNew1Module promotionVipNew1Module, Provider<PromotionVipNew1Model> provider) {
        return new PromotionVipNew1Module_ProvidePromotionVipNew1ModelFactory(promotionVipNew1Module, provider);
    }

    public static PromotionVipNew1Contract.Model proxyProvidePromotionVipNew1Model(PromotionVipNew1Module promotionVipNew1Module, PromotionVipNew1Model promotionVipNew1Model) {
        return (PromotionVipNew1Contract.Model) Preconditions.checkNotNull(promotionVipNew1Module.providePromotionVipNew1Model(promotionVipNew1Model), "Cannot return null from a non-@Nullable @Provides method");
    }
}
