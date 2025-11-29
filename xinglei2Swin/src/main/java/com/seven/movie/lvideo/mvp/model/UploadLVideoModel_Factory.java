package com.seven.movie.lvideo.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class UploadLVideoModel_Factory implements Factory<UploadLVideoModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public UploadLVideoModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    public UploadLVideoModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static UploadLVideoModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        HBaseModel uploadLVideoModel = new UploadLVideoModel((IRepositoryManager) provider.get());
        HBaseModel_MembersInjector.injectMGson(uploadLVideoModel, (Gson) provider2.get());
        HBaseModel_MembersInjector.injectMApplication(uploadLVideoModel, (Application) provider3.get());
        UploadLVideoModel_MembersInjector.injectMGson(uploadLVideoModel, (Gson) provider2.get());
        UploadLVideoModel_MembersInjector.injectMApplication(uploadLVideoModel, (Application) provider3.get());
        return uploadLVideoModel;
    }

    public static UploadLVideoModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new UploadLVideoModel_Factory(provider, provider2, provider3);
    }

    public static UploadLVideoModel newUploadLVideoModel(IRepositoryManager iRepositoryManager) {
        return new UploadLVideoModel(iRepositoryManager);
    }
}
