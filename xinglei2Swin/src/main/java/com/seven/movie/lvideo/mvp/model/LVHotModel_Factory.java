package com.seven.movie.lvideo.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class LVHotModel_Factory implements Factory<LVHotModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public LVHotModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    public LVHotModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static LVHotModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        HBaseModel lVHotModel = new LVHotModel((IRepositoryManager) provider.get());
        HBaseModel_MembersInjector.injectMGson(lVHotModel, (Gson) provider2.get());
        HBaseModel_MembersInjector.injectMApplication(lVHotModel, (Application) provider3.get());
        return lVHotModel;
    }

    public static LVHotModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new LVHotModel_Factory(provider, provider2, provider3);
    }

    public static LVHotModel newLVHotModel(IRepositoryManager iRepositoryManager) {
        return new LVHotModel(iRepositoryManager);
    }
}
