package com.seven.movie.uploadfilm.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes5.dex */
public final class UploadTipsModel_Factory implements Factory<UploadTipsModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public UploadTipsModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public UploadTipsModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static UploadTipsModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        UploadTipsModel uploadTipsModel = new UploadTipsModel(provider.get());
        UploadTipsModel_MembersInjector.injectMGson(uploadTipsModel, provider2.get());
        UploadTipsModel_MembersInjector.injectMApplication(uploadTipsModel, provider3.get());
        return uploadTipsModel;
    }

    public static UploadTipsModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new UploadTipsModel_Factory(provider, provider2, provider3);
    }

    public static UploadTipsModel newUploadTipsModel(IRepositoryManager iRepositoryManager) {
        return new UploadTipsModel(iRepositoryManager);
    }
}
