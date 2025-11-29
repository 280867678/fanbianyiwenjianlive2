package com.seven.movie.community.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class CommunityApplyMovieEditModel_MembersInjector implements MembersInjector<CommunityApplyMovieEditModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public CommunityApplyMovieEditModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<CommunityApplyMovieEditModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new CommunityApplyMovieEditModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(CommunityApplyMovieEditModel communityApplyMovieEditModel) {
        HBaseModel_MembersInjector.injectMGson(communityApplyMovieEditModel, (Gson) this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(communityApplyMovieEditModel, (Application) this.mApplicationProvider.get());
        injectMGson(communityApplyMovieEditModel, (Gson) this.mGsonProvider.get());
        injectMApplication(communityApplyMovieEditModel, (Application) this.mApplicationProvider.get());
    }

    public static void injectMGson(CommunityApplyMovieEditModel communityApplyMovieEditModel, Gson gson) {
        communityApplyMovieEditModel.mGson = gson;
    }

    public static void injectMApplication(CommunityApplyMovieEditModel communityApplyMovieEditModel, Application application) {
        communityApplyMovieEditModel.mApplication = application;
    }
}
