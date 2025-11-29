package com.seven.movie.community.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class CommunityApplyMovieDetailModel_MembersInjector implements MembersInjector<CommunityApplyMovieDetailModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public CommunityApplyMovieDetailModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<CommunityApplyMovieDetailModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new CommunityApplyMovieDetailModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(CommunityApplyMovieDetailModel communityApplyMovieDetailModel) {
        HBaseModel_MembersInjector.injectMGson(communityApplyMovieDetailModel, (Gson) this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(communityApplyMovieDetailModel, (Application) this.mApplicationProvider.get());
        injectMGson(communityApplyMovieDetailModel, (Gson) this.mGsonProvider.get());
        injectMApplication(communityApplyMovieDetailModel, (Application) this.mApplicationProvider.get());
    }

    public static void injectMGson(CommunityApplyMovieDetailModel communityApplyMovieDetailModel, Gson gson) {
        communityApplyMovieDetailModel.mGson = gson;
    }

    public static void injectMApplication(CommunityApplyMovieDetailModel communityApplyMovieDetailModel, Application application) {
        communityApplyMovieDetailModel.mApplication = application;
    }
}
