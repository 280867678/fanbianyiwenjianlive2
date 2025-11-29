package com.seven.movie.lvideo.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class LVideoModel_Factory implements Factory<LVideoModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public LVideoModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    public LVideoModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static LVideoModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        HBaseModel lVideoModel = new LVideoModel((IRepositoryManager) provider.get());
        HBaseModel_MembersInjector.injectMGson(lVideoModel, (Gson) provider2.get());
        HBaseModel_MembersInjector.injectMApplication(lVideoModel, (Application) provider3.get());
        return lVideoModel;
    }

    public static LVideoModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new LVideoModel_Factory(provider, provider2, provider3);
    }

    public static LVideoModel newLVideoModel(IRepositoryManager iRepositoryManager) {
        return new LVideoModel(iRepositoryManager);
    }
}
