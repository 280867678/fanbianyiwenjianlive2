package com.seven.movie.agent.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes9.dex */
public final class PromotionsModel_Factory implements Factory<PromotionsModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public PromotionsModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public PromotionsModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static PromotionsModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        PromotionsModel promotionsModel = new PromotionsModel(provider.get());
        HBaseModel_MembersInjector.injectMGson(promotionsModel, provider2.get());
        HBaseModel_MembersInjector.injectMApplication(promotionsModel, provider3.get());
        PromotionsModel_MembersInjector.injectMGson(promotionsModel, provider2.get());
        PromotionsModel_MembersInjector.injectMApplication(promotionsModel, provider3.get());
        return promotionsModel;
    }

    public static PromotionsModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new PromotionsModel_Factory(provider, provider2, provider3);
    }

    public static PromotionsModel newPromotionsModel(IRepositoryManager iRepositoryManager) {
        return new PromotionsModel(iRepositoryManager);
    }
}
