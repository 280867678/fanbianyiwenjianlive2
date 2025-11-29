package com.seven.movie.cachemovie.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes9.dex */
public final class DownloadingModel_Factory implements Factory<DownloadingModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public DownloadingModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public DownloadingModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static DownloadingModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        DownloadingModel downloadingModel = new DownloadingModel(provider.get());
        HBaseModel_MembersInjector.injectMGson(downloadingModel, provider2.get());
        HBaseModel_MembersInjector.injectMApplication(downloadingModel, provider3.get());
        return downloadingModel;
    }

    public static DownloadingModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new DownloadingModel_Factory(provider, provider2, provider3);
    }

    public static DownloadingModel newDownloadingModel(IRepositoryManager iRepositoryManager) {
        return new DownloadingModel(iRepositoryManager);
    }
}
