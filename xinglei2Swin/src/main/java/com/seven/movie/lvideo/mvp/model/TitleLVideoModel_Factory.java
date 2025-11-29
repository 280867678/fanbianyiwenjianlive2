package com.seven.movie.lvideo.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class TitleLVideoModel_Factory implements Factory<TitleLVideoModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public TitleLVideoModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    public TitleLVideoModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static TitleLVideoModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        HBaseModel titleLVideoModel = new TitleLVideoModel((IRepositoryManager) provider.get());
        HBaseModel_MembersInjector.injectMGson(titleLVideoModel, (Gson) provider2.get());
        HBaseModel_MembersInjector.injectMApplication(titleLVideoModel, (Application) provider3.get());
        return titleLVideoModel;
    }

    public static TitleLVideoModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new TitleLVideoModel_Factory(provider, provider2, provider3);
    }

    public static TitleLVideoModel newTitleLVideoModel(IRepositoryManager iRepositoryManager) {
        return new TitleLVideoModel(iRepositoryManager);
    }
}
