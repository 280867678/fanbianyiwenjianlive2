package com.seven.movie.actress.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes8.dex */
public final class MovieListModel_MembersInjector implements MembersInjector<MovieListModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public MovieListModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<MovieListModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new MovieListModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(MovieListModel movieListModel) {
        injectMGson(movieListModel, this.mGsonProvider.get());
        injectMApplication(movieListModel, this.mApplicationProvider.get());
    }

    public static void injectMGson(MovieListModel movieListModel, Gson gson) {
        movieListModel.mGson = gson;
    }

    public static void injectMApplication(MovieListModel movieListModel, Application application) {
        movieListModel.mApplication = application;
    }
}
