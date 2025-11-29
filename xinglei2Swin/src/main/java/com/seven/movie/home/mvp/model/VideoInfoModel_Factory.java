package com.seven.movie.home.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class VideoInfoModel_Factory implements Factory<VideoInfoModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public VideoInfoModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    public VideoInfoModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static VideoInfoModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        HBaseModel videoInfoModel = new VideoInfoModel((IRepositoryManager) provider.get());
        HBaseModel_MembersInjector.injectMGson(videoInfoModel, (Gson) provider2.get());
        HBaseModel_MembersInjector.injectMApplication(videoInfoModel, (Application) provider3.get());
        return videoInfoModel;
    }

    public static VideoInfoModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new VideoInfoModel_Factory(provider, provider2, provider3);
    }

    public static VideoInfoModel newVideoInfoModel(IRepositoryManager iRepositoryManager) {
        return new VideoInfoModel(iRepositoryManager);
    }
}
