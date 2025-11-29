package com.seven.movie.user.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes6.dex */
public final class PromotionVipModel_Factory implements Factory<PromotionVipModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public PromotionVipModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public PromotionVipModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static PromotionVipModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        PromotionVipModel promotionVipModel = new PromotionVipModel(provider.get());
        HBaseModel_MembersInjector.injectMGson(promotionVipModel, provider2.get());
        HBaseModel_MembersInjector.injectMApplication(promotionVipModel, provider3.get());
        return promotionVipModel;
    }

    public static PromotionVipModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new PromotionVipModel_Factory(provider, provider2, provider3);
    }

    public static PromotionVipModel newPromotionVipModel(IRepositoryManager iRepositoryManager) {
        return new PromotionVipModel(iRepositoryManager);
    }
}
