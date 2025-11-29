package com.seven.movie.lvideo.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class LVRecommendModel_Factory implements Factory<LVRecommendModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public LVRecommendModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    public LVRecommendModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static LVRecommendModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        HBaseModel lVRecommendModel = new LVRecommendModel((IRepositoryManager) provider.get());
        HBaseModel_MembersInjector.injectMGson(lVRecommendModel, (Gson) provider2.get());
        HBaseModel_MembersInjector.injectMApplication(lVRecommendModel, (Application) provider3.get());
        return lVRecommendModel;
    }

    public static LVRecommendModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new LVRecommendModel_Factory(provider, provider2, provider3);
    }

    public static LVRecommendModel newLVRecommendModel(IRepositoryManager iRepositoryManager) {
        return new LVRecommendModel(iRepositoryManager);
    }
}
