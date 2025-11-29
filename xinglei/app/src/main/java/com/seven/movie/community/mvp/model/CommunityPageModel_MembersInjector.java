package com.seven.movie.community.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes11.dex */
public final class CommunityPageModel_MembersInjector implements MembersInjector<CommunityPageModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public CommunityPageModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<CommunityPageModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new CommunityPageModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(CommunityPageModel communityPageModel) {
        injectMGson(communityPageModel, this.mGsonProvider.get());
        injectMApplication(communityPageModel, this.mApplicationProvider.get());
    }

    public static void injectMGson(CommunityPageModel communityPageModel, Gson gson) {
        communityPageModel.mGson = gson;
    }

    public static void injectMApplication(CommunityPageModel communityPageModel, Application application) {
        communityPageModel.mApplication = application;
    }
}
