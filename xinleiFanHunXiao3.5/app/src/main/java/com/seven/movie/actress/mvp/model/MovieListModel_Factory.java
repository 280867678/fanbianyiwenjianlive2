package com.seven.movie.actress.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes8.dex */
public final class MovieListModel_Factory implements Factory<MovieListModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public MovieListModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public MovieListModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static MovieListModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        MovieListModel movieListModel = new MovieListModel(provider.get());
        MovieListModel_MembersInjector.injectMGson(movieListModel, provider2.get());
        MovieListModel_MembersInjector.injectMApplication(movieListModel, provider3.get());
        return movieListModel;
    }

    public static MovieListModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new MovieListModel_Factory(provider, provider2, provider3);
    }

    public static MovieListModel newMovieListModel(IRepositoryManager iRepositoryManager) {
        return new MovieListModel(iRepositoryManager);
    }
}
