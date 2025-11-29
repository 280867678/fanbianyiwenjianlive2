package com.seven.movie.lvideo.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class LVideoSingleVideoModel_Factory implements Factory<LVideoSingleVideoModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public LVideoSingleVideoModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    public LVideoSingleVideoModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static LVideoSingleVideoModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        HBaseModel lVideoSingleVideoModel = new LVideoSingleVideoModel((IRepositoryManager) provider.get());
        HBaseModel_MembersInjector.injectMGson(lVideoSingleVideoModel, (Gson) provider2.get());
        HBaseModel_MembersInjector.injectMApplication(lVideoSingleVideoModel, (Application) provider3.get());
        return lVideoSingleVideoModel;
    }

    public static LVideoSingleVideoModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new LVideoSingleVideoModel_Factory(provider, provider2, provider3);
    }

    public static LVideoSingleVideoModel newLVideoSingleVideoModel(IRepositoryManager iRepositoryManager) {
        return new LVideoSingleVideoModel(iRepositoryManager);
    }
}
