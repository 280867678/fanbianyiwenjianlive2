package com.seven.movie.user.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes6.dex */
public final class PromotionVipNewModel_Factory implements Factory<PromotionVipNewModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public PromotionVipNewModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public PromotionVipNewModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static PromotionVipNewModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        PromotionVipNewModel promotionVipNewModel = new PromotionVipNewModel(provider.get());
        PromotionVipNewModel_MembersInjector.injectMGson(promotionVipNewModel, provider2.get());
        PromotionVipNewModel_MembersInjector.injectMApplication(promotionVipNewModel, provider3.get());
        return promotionVipNewModel;
    }

    public static PromotionVipNewModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new PromotionVipNewModel_Factory(provider, provider2, provider3);
    }

    public static PromotionVipNewModel newPromotionVipNewModel(IRepositoryManager iRepositoryManager) {
        return new PromotionVipNewModel(iRepositoryManager);
    }
}
