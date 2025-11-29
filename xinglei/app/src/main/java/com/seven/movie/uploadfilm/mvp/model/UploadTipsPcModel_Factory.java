package com.seven.movie.uploadfilm.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes6.dex */
public final class UploadTipsPcModel_Factory implements Factory<UploadTipsPcModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public UploadTipsPcModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public UploadTipsPcModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static UploadTipsPcModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        UploadTipsPcModel uploadTipsPcModel = new UploadTipsPcModel(provider.get());
        UploadTipsPcModel_MembersInjector.injectMGson(uploadTipsPcModel, provider2.get());
        UploadTipsPcModel_MembersInjector.injectMApplication(uploadTipsPcModel, provider3.get());
        return uploadTipsPcModel;
    }

    public static UploadTipsPcModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new UploadTipsPcModel_Factory(provider, provider2, provider3);
    }

    public static UploadTipsPcModel newUploadTipsPcModel(IRepositoryManager iRepositoryManager) {
        return new UploadTipsPcModel(iRepositoryManager);
    }
}
