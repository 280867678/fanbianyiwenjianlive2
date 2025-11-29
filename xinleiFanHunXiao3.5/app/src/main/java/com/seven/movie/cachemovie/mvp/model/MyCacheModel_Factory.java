package com.seven.movie.cachemovie.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes9.dex */
public final class MyCacheModel_Factory implements Factory<MyCacheModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public MyCacheModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public MyCacheModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static MyCacheModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        MyCacheModel myCacheModel = new MyCacheModel(provider.get());
        MyCacheModel_MembersInjector.injectMGson(myCacheModel, provider2.get());
        MyCacheModel_MembersInjector.injectMApplication(myCacheModel, provider3.get());
        return myCacheModel;
    }

    public static MyCacheModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new MyCacheModel_Factory(provider, provider2, provider3);
    }

    public static MyCacheModel newMyCacheModel(IRepositoryManager iRepositoryManager) {
        return new MyCacheModel(iRepositoryManager);
    }
}
