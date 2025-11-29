package com.seven.movie.community.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes11.dex */
public final class CommunityModel_MembersInjector implements MembersInjector<CommunityModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public CommunityModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<CommunityModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new CommunityModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(CommunityModel communityModel) {
        injectMGson(communityModel, this.mGsonProvider.get());
        injectMApplication(communityModel, this.mApplicationProvider.get());
    }

    public static void injectMGson(CommunityModel communityModel, Gson gson) {
        communityModel.mGson = gson;
    }

    public static void injectMApplication(CommunityModel communityModel, Application application) {
        communityModel.mApplication = application;
    }
}
