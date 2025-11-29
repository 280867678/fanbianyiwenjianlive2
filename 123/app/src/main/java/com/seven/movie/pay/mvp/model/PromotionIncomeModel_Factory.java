package com.seven.movie.pay.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes2.dex */
public final class PromotionIncomeModel_Factory implements Factory<PromotionIncomeModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public PromotionIncomeModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public PromotionIncomeModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static PromotionIncomeModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        PromotionIncomeModel promotionIncomeModel = new PromotionIncomeModel(provider.get());
        PromotionIncomeModel_MembersInjector.injectMGson(promotionIncomeModel, provider2.get());
        PromotionIncomeModel_MembersInjector.injectMApplication(promotionIncomeModel, provider3.get());
        return promotionIncomeModel;
    }

    public static PromotionIncomeModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new PromotionIncomeModel_Factory(provider, provider2, provider3);
    }

    public static PromotionIncomeModel newPromotionIncomeModel(IRepositoryManager iRepositoryManager) {
        return new PromotionIncomeModel(iRepositoryManager);
    }
}
