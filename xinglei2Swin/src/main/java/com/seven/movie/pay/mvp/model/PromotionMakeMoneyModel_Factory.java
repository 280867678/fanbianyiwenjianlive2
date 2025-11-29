package com.seven.movie.pay.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class PromotionMakeMoneyModel_Factory implements Factory<PromotionMakeMoneyModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public PromotionMakeMoneyModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    public PromotionMakeMoneyModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static PromotionMakeMoneyModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        PromotionMakeMoneyModel promotionMakeMoneyModel = new PromotionMakeMoneyModel((IRepositoryManager) provider.get());
        PromotionMakeMoneyModel_MembersInjector.injectMGson(promotionMakeMoneyModel, (Gson) provider2.get());
        PromotionMakeMoneyModel_MembersInjector.injectMApplication(promotionMakeMoneyModel, (Application) provider3.get());
        return promotionMakeMoneyModel;
    }

    public static PromotionMakeMoneyModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new PromotionMakeMoneyModel_Factory(provider, provider2, provider3);
    }

    public static PromotionMakeMoneyModel newPromotionMakeMoneyModel(IRepositoryManager iRepositoryManager) {
        return new PromotionMakeMoneyModel(iRepositoryManager);
    }
}
