package com.seven.movie.user.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes6.dex */
public final class PromotionVipNew1Model_Factory implements Factory<PromotionVipNew1Model> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public PromotionVipNew1Model_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public PromotionVipNew1Model get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static PromotionVipNew1Model provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        PromotionVipNew1Model promotionVipNew1Model = new PromotionVipNew1Model(provider.get());
        PromotionVipNew1Model_MembersInjector.injectMGson(promotionVipNew1Model, provider2.get());
        PromotionVipNew1Model_MembersInjector.injectMApplication(promotionVipNew1Model, provider3.get());
        return promotionVipNew1Model;
    }

    public static PromotionVipNew1Model_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new PromotionVipNew1Model_Factory(provider, provider2, provider3);
    }

    public static PromotionVipNew1Model newPromotionVipNew1Model(IRepositoryManager iRepositoryManager) {
        return new PromotionVipNew1Model(iRepositoryManager);
    }
}
