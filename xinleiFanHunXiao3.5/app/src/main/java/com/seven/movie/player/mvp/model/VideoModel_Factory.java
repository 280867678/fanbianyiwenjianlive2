package com.seven.movie.player.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes3.dex */
public final class VideoModel_Factory implements Factory<VideoModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public VideoModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public VideoModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static VideoModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        VideoModel videoModel = new VideoModel(provider.get());
        HBaseModel_MembersInjector.injectMGson(videoModel, provider2.get());
        HBaseModel_MembersInjector.injectMApplication(videoModel, provider3.get());
        return videoModel;
    }

    public static VideoModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new VideoModel_Factory(provider, provider2, provider3);
    }

    public static VideoModel newVideoModel(IRepositoryManager iRepositoryManager) {
        return new VideoModel(iRepositoryManager);
    }
}
