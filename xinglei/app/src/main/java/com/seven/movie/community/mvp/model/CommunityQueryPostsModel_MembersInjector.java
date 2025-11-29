package com.seven.movie.community.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes11.dex */
public final class CommunityQueryPostsModel_MembersInjector implements MembersInjector<CommunityQueryPostsModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public CommunityQueryPostsModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<CommunityQueryPostsModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new CommunityQueryPostsModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(CommunityQueryPostsModel communityQueryPostsModel) {
        injectMGson(communityQueryPostsModel, this.mGsonProvider.get());
        injectMApplication(communityQueryPostsModel, this.mApplicationProvider.get());
    }

    public static void injectMGson(CommunityQueryPostsModel communityQueryPostsModel, Gson gson) {
        communityQueryPostsModel.mGson = gson;
    }

    public static void injectMApplication(CommunityQueryPostsModel communityQueryPostsModel, Application application) {
        communityQueryPostsModel.mApplication = application;
    }
}
