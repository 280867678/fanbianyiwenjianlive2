package com.seven.movie.lvideo.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class UploadLAreaModel_Factory implements Factory<UploadLAreaModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public UploadLAreaModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    public UploadLAreaModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static UploadLAreaModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        HBaseModel uploadLAreaModel = new UploadLAreaModel((IRepositoryManager) provider.get());
        HBaseModel_MembersInjector.injectMGson(uploadLAreaModel, (Gson) provider2.get());
        HBaseModel_MembersInjector.injectMApplication(uploadLAreaModel, (Application) provider3.get());
        return uploadLAreaModel;
    }

    public static UploadLAreaModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new UploadLAreaModel_Factory(provider, provider2, provider3);
    }

    public static UploadLAreaModel newUploadLAreaModel(IRepositoryManager iRepositoryManager) {
        return new UploadLAreaModel(iRepositoryManager);
    }
}
