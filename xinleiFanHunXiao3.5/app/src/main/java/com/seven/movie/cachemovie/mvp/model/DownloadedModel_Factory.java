package com.seven.movie.cachemovie.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes9.dex */
public final class DownloadedModel_Factory implements Factory<DownloadedModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public DownloadedModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public DownloadedModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static DownloadedModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        DownloadedModel downloadedModel = new DownloadedModel(provider.get());
        HBaseModel_MembersInjector.injectMGson(downloadedModel, provider2.get());
        HBaseModel_MembersInjector.injectMApplication(downloadedModel, provider3.get());
        return downloadedModel;
    }

    public static DownloadedModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new DownloadedModel_Factory(provider, provider2, provider3);
    }

    public static DownloadedModel newDownloadedModel(IRepositoryManager iRepositoryManager) {
        return new DownloadedModel(iRepositoryManager);
    }
}
