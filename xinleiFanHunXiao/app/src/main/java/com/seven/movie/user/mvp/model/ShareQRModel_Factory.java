package com.seven.movie.user.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes6.dex */
public final class ShareQRModel_Factory implements Factory<ShareQRModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public ShareQRModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public ShareQRModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static ShareQRModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        ShareQRModel shareQRModel = new ShareQRModel(provider.get());
        HBaseModel_MembersInjector.injectMGson(shareQRModel, provider2.get());
        HBaseModel_MembersInjector.injectMApplication(shareQRModel, provider3.get());
        return shareQRModel;
    }

    public static ShareQRModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new ShareQRModel_Factory(provider, provider2, provider3);
    }

    public static ShareQRModel newShareQRModel(IRepositoryManager iRepositoryManager) {
        return new ShareQRModel(iRepositoryManager);
    }
}
