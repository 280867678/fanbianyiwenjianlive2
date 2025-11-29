package com.seven.movie.community.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes11.dex */
public final class FushMovieModel_Factory implements Factory<FushMovieModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public FushMovieModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public FushMovieModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static FushMovieModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        FushMovieModel fushMovieModel = new FushMovieModel(provider.get());
        HBaseModel_MembersInjector.injectMGson(fushMovieModel, provider2.get());
        HBaseModel_MembersInjector.injectMApplication(fushMovieModel, provider3.get());
        FushMovieModel_MembersInjector.injectMGson(fushMovieModel, provider2.get());
        FushMovieModel_MembersInjector.injectMApplication(fushMovieModel, provider3.get());
        return fushMovieModel;
    }

    public static FushMovieModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new FushMovieModel_Factory(provider, provider2, provider3);
    }

    public static FushMovieModel newFushMovieModel(IRepositoryManager iRepositoryManager) {
        return new FushMovieModel(iRepositoryManager);
    }
}
