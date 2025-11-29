package com.seven.movie.community.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class CommunityApplyMovieModel_MembersInjector implements MembersInjector<CommunityApplyMovieModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public CommunityApplyMovieModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<CommunityApplyMovieModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new CommunityApplyMovieModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(CommunityApplyMovieModel communityApplyMovieModel) {
        HBaseModel_MembersInjector.injectMGson(communityApplyMovieModel, (Gson) this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(communityApplyMovieModel, (Application) this.mApplicationProvider.get());
        injectMGson(communityApplyMovieModel, (Gson) this.mGsonProvider.get());
        injectMApplication(communityApplyMovieModel, (Application) this.mApplicationProvider.get());
    }

    public static void injectMGson(CommunityApplyMovieModel communityApplyMovieModel, Gson gson) {
        communityApplyMovieModel.mGson = gson;
    }

    public static void injectMApplication(CommunityApplyMovieModel communityApplyMovieModel, Application application) {
        communityApplyMovieModel.mApplication = application;
    }
}
