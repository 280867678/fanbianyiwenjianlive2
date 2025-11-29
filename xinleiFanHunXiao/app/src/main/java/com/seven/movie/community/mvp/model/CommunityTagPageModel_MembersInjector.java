package com.seven.movie.community.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes11.dex */
public final class CommunityTagPageModel_MembersInjector implements MembersInjector<CommunityTagPageModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public CommunityTagPageModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<CommunityTagPageModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new CommunityTagPageModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(CommunityTagPageModel communityTagPageModel) {
        injectMGson(communityTagPageModel, this.mGsonProvider.get());
        injectMApplication(communityTagPageModel, this.mApplicationProvider.get());
    }

    public static void injectMGson(CommunityTagPageModel communityTagPageModel, Gson gson) {
        communityTagPageModel.mGson = gson;
    }

    public static void injectMApplication(CommunityTagPageModel communityTagPageModel, Application application) {
        communityTagPageModel.mApplication = application;
    }
}
