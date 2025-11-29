package com.seven.movie.svideo.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes4.dex */
public final class SVideoSearchResultModel_Factory implements Factory<SVideoSearchResultModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public SVideoSearchResultModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public SVideoSearchResultModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static SVideoSearchResultModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        SVideoSearchResultModel sVideoSearchResultModel = new SVideoSearchResultModel(provider.get());
        SVideoSearchResultModel_MembersInjector.injectMGson(sVideoSearchResultModel, provider2.get());
        SVideoSearchResultModel_MembersInjector.injectMApplication(sVideoSearchResultModel, provider3.get());
        return sVideoSearchResultModel;
    }

    public static SVideoSearchResultModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new SVideoSearchResultModel_Factory(provider, provider2, provider3);
    }

    public static SVideoSearchResultModel newSVideoSearchResultModel(IRepositoryManager iRepositoryManager) {
        return new SVideoSearchResultModel(iRepositoryManager);
    }
}
