package com.seven.movie.community.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes11.dex */
public final class MyApplyMovieMainModel_MembersInjector implements MembersInjector<MyApplyMovieMainModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public MyApplyMovieMainModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<MyApplyMovieMainModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new MyApplyMovieMainModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(MyApplyMovieMainModel myApplyMovieMainModel) {
        HBaseModel_MembersInjector.injectMGson(myApplyMovieMainModel, this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(myApplyMovieMainModel, this.mApplicationProvider.get());
        injectMGson(myApplyMovieMainModel, this.mGsonProvider.get());
        injectMApplication(myApplyMovieMainModel, this.mApplicationProvider.get());
    }

    public static void injectMGson(MyApplyMovieMainModel myApplyMovieMainModel, Gson gson) {
        myApplyMovieMainModel.mGson = gson;
    }

    public static void injectMApplication(MyApplyMovieMainModel myApplyMovieMainModel, Application application) {
        myApplyMovieMainModel.mApplication = application;
    }
}
