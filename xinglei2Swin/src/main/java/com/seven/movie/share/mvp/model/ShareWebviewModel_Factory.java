package com.seven.movie.share.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class ShareWebviewModel_Factory implements Factory<ShareWebviewModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public ShareWebviewModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    public ShareWebviewModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static ShareWebviewModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        HBaseModel shareWebviewModel = new ShareWebviewModel((IRepositoryManager) provider.get());
        HBaseModel_MembersInjector.injectMGson(shareWebviewModel, (Gson) provider2.get());
        HBaseModel_MembersInjector.injectMApplication(shareWebviewModel, (Application) provider3.get());
        return shareWebviewModel;
    }

    public static ShareWebviewModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new ShareWebviewModel_Factory(provider, provider2, provider3);
    }

    public static ShareWebviewModel newShareWebviewModel(IRepositoryManager iRepositoryManager) {
        return new ShareWebviewModel(iRepositoryManager);
    }
}
