package com.seven.movie.agent.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes9.dex */
public final class UniversalPromotionMainModel_Factory implements Factory<UniversalPromotionMainModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public UniversalPromotionMainModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public UniversalPromotionMainModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static UniversalPromotionMainModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        UniversalPromotionMainModel universalPromotionMainModel = new UniversalPromotionMainModel(provider.get());
        HBaseModel_MembersInjector.injectMGson(universalPromotionMainModel, provider2.get());
        HBaseModel_MembersInjector.injectMApplication(universalPromotionMainModel, provider3.get());
        return universalPromotionMainModel;
    }

    public static UniversalPromotionMainModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new UniversalPromotionMainModel_Factory(provider, provider2, provider3);
    }

    public static UniversalPromotionMainModel newUniversalPromotionMainModel(IRepositoryManager iRepositoryManager) {
        return new UniversalPromotionMainModel(iRepositoryManager);
    }
}
