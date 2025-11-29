package com.seven.movie.lvideo.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class LVHotRankModel_Factory implements Factory<LVHotRankModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public LVHotRankModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    public LVHotRankModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static LVHotRankModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        HBaseModel lVHotRankModel = new LVHotRankModel((IRepositoryManager) provider.get());
        HBaseModel_MembersInjector.injectMGson(lVHotRankModel, (Gson) provider2.get());
        HBaseModel_MembersInjector.injectMApplication(lVHotRankModel, (Application) provider3.get());
        return lVHotRankModel;
    }

    public static LVHotRankModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new LVHotRankModel_Factory(provider, provider2, provider3);
    }

    public static LVHotRankModel newLVHotRankModel(IRepositoryManager iRepositoryManager) {
        return new LVHotRankModel(iRepositoryManager);
    }
}
