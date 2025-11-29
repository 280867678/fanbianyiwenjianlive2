package com.seven.movie.lvideo.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes14.dex */
public final class UploadVideoModel_Factory implements Factory<UploadVideoModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public UploadVideoModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public UploadVideoModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static UploadVideoModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        UploadVideoModel uploadVideoModel = new UploadVideoModel(provider.get());
        UploadVideoModel_MembersInjector.injectMGson(uploadVideoModel, provider2.get());
        UploadVideoModel_MembersInjector.injectMApplication(uploadVideoModel, provider3.get());
        return uploadVideoModel;
    }

    public static UploadVideoModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new UploadVideoModel_Factory(provider, provider2, provider3);
    }

    public static UploadVideoModel newUploadVideoModel(IRepositoryManager iRepositoryManager) {
        return new UploadVideoModel(iRepositoryManager);
    }
}
