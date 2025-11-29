package com.seven.movie.lvideo.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes14.dex */
public final class UploadExplanationModel_Factory implements Factory<UploadExplanationModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public UploadExplanationModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public UploadExplanationModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static UploadExplanationModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        UploadExplanationModel uploadExplanationModel = new UploadExplanationModel(provider.get());
        UploadExplanationModel_MembersInjector.injectMGson(uploadExplanationModel, provider2.get());
        UploadExplanationModel_MembersInjector.injectMApplication(uploadExplanationModel, provider3.get());
        return uploadExplanationModel;
    }

    public static UploadExplanationModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new UploadExplanationModel_Factory(provider, provider2, provider3);
    }

    public static UploadExplanationModel newUploadExplanationModel(IRepositoryManager iRepositoryManager) {
        return new UploadExplanationModel(iRepositoryManager);
    }
}
