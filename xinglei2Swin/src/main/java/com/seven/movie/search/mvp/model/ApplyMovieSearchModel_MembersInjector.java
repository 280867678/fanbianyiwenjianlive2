package com.seven.movie.search.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class ApplyMovieSearchModel_MembersInjector implements MembersInjector<ApplyMovieSearchModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public ApplyMovieSearchModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<ApplyMovieSearchModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new ApplyMovieSearchModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(ApplyMovieSearchModel applyMovieSearchModel) {
        HBaseModel_MembersInjector.injectMGson(applyMovieSearchModel, (Gson) this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(applyMovieSearchModel, (Application) this.mApplicationProvider.get());
        injectMGson(applyMovieSearchModel, (Gson) this.mGsonProvider.get());
        injectMApplication(applyMovieSearchModel, (Application) this.mApplicationProvider.get());
    }

    public static void injectMGson(ApplyMovieSearchModel applyMovieSearchModel, Gson gson) {
        applyMovieSearchModel.mGson = gson;
    }

    public static void injectMApplication(ApplyMovieSearchModel applyMovieSearchModel, Application application) {
        applyMovieSearchModel.mApplication = application;
    }
}
