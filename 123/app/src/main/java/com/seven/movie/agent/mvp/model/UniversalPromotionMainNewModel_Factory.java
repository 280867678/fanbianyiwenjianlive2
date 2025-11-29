package com.seven.movie.agent.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes9.dex */
public final class UniversalPromotionMainNewModel_Factory implements Factory<UniversalPromotionMainNewModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public UniversalPromotionMainNewModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public UniversalPromotionMainNewModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static UniversalPromotionMainNewModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        UniversalPromotionMainNewModel universalPromotionMainNewModel = new UniversalPromotionMainNewModel(provider.get());
        HBaseModel_MembersInjector.injectMGson(universalPromotionMainNewModel, provider2.get());
        HBaseModel_MembersInjector.injectMApplication(universalPromotionMainNewModel, provider3.get());
        return universalPromotionMainNewModel;
    }

    public static UniversalPromotionMainNewModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new UniversalPromotionMainNewModel_Factory(provider, provider2, provider3);
    }

    public static UniversalPromotionMainNewModel newUniversalPromotionMainNewModel(IRepositoryManager iRepositoryManager) {
        return new UniversalPromotionMainNewModel(iRepositoryManager);
    }
}
