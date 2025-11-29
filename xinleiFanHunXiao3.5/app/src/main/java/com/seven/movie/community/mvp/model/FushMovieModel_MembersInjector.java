package com.seven.movie.community.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes11.dex */
public final class FushMovieModel_MembersInjector implements MembersInjector<FushMovieModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public FushMovieModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<FushMovieModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new FushMovieModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(FushMovieModel fushMovieModel) {
        HBaseModel_MembersInjector.injectMGson(fushMovieModel, this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(fushMovieModel, this.mApplicationProvider.get());
        injectMGson(fushMovieModel, this.mGsonProvider.get());
        injectMApplication(fushMovieModel, this.mApplicationProvider.get());
    }

    public static void injectMGson(FushMovieModel fushMovieModel, Gson gson) {
        fushMovieModel.mGson = gson;
    }

    public static void injectMApplication(FushMovieModel fushMovieModel, Application application) {
        fushMovieModel.mApplication = application;
    }
}
