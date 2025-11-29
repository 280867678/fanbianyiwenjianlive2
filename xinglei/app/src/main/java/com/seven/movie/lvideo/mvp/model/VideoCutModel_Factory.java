package com.seven.movie.lvideo.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes14.dex */
public final class VideoCutModel_Factory implements Factory<VideoCutModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public VideoCutModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public VideoCutModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static VideoCutModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        VideoCutModel videoCutModel = new VideoCutModel(provider.get());
        VideoCutModel_MembersInjector.injectMGson(videoCutModel, provider2.get());
        VideoCutModel_MembersInjector.injectMApplication(videoCutModel, provider3.get());
        return videoCutModel;
    }

    public static VideoCutModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new VideoCutModel_Factory(provider, provider2, provider3);
    }

    public static VideoCutModel newVideoCutModel(IRepositoryManager iRepositoryManager) {
        return new VideoCutModel(iRepositoryManager);
    }
}
