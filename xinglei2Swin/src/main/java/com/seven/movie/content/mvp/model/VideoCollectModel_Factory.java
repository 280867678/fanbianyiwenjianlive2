package com.seven.movie.content.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class VideoCollectModel_Factory implements Factory<VideoCollectModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public VideoCollectModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    public VideoCollectModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static VideoCollectModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        HBaseModel videoCollectModel = new VideoCollectModel((IRepositoryManager) provider.get());
        HBaseModel_MembersInjector.injectMGson(videoCollectModel, (Gson) provider2.get());
        HBaseModel_MembersInjector.injectMApplication(videoCollectModel, (Application) provider3.get());
        return videoCollectModel;
    }

    public static VideoCollectModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new VideoCollectModel_Factory(provider, provider2, provider3);
    }

    public static VideoCollectModel newVideoCollectModel(IRepositoryManager iRepositoryManager) {
        return new VideoCollectModel(iRepositoryManager);
    }
}
