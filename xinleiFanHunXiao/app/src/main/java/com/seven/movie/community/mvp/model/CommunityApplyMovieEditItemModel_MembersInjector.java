package com.seven.movie.community.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes11.dex */
public final class CommunityApplyMovieEditItemModel_MembersInjector implements MembersInjector<CommunityApplyMovieEditItemModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public CommunityApplyMovieEditItemModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<CommunityApplyMovieEditItemModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new CommunityApplyMovieEditItemModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(CommunityApplyMovieEditItemModel communityApplyMovieEditItemModel) {
        HBaseModel_MembersInjector.injectMGson(communityApplyMovieEditItemModel, this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(communityApplyMovieEditItemModel, this.mApplicationProvider.get());
        injectMGson(communityApplyMovieEditItemModel, this.mGsonProvider.get());
        injectMApplication(communityApplyMovieEditItemModel, this.mApplicationProvider.get());
    }

    public static void injectMGson(CommunityApplyMovieEditItemModel communityApplyMovieEditItemModel, Gson gson) {
        communityApplyMovieEditItemModel.mGson = gson;
    }

    public static void injectMApplication(CommunityApplyMovieEditItemModel communityApplyMovieEditItemModel, Application application) {
        communityApplyMovieEditItemModel.mApplication = application;
    }
}
