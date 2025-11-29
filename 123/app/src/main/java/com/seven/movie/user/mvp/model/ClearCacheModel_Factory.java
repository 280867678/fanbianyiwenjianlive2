package com.seven.movie.user.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes6.dex */
public final class ClearCacheModel_Factory implements Factory<ClearCacheModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public ClearCacheModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public ClearCacheModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static ClearCacheModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        ClearCacheModel clearCacheModel = new ClearCacheModel(provider.get());
        ClearCacheModel_MembersInjector.injectMGson(clearCacheModel, provider2.get());
        ClearCacheModel_MembersInjector.injectMApplication(clearCacheModel, provider3.get());
        return clearCacheModel;
    }

    public static ClearCacheModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new ClearCacheModel_Factory(provider, provider2, provider3);
    }

    public static ClearCacheModel newClearCacheModel(IRepositoryManager iRepositoryManager) {
        return new ClearCacheModel(iRepositoryManager);
    }
}
