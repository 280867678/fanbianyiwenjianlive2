package com.seven.movie.community.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class CommunityEditModel_MembersInjector implements MembersInjector<CommunityEditModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public CommunityEditModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<CommunityEditModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new CommunityEditModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(CommunityEditModel communityEditModel) {
        injectMGson(communityEditModel, (Gson) this.mGsonProvider.get());
        injectMApplication(communityEditModel, (Application) this.mApplicationProvider.get());
    }

    public static void injectMGson(CommunityEditModel communityEditModel, Gson gson) {
        communityEditModel.mGson = gson;
    }

    public static void injectMApplication(CommunityEditModel communityEditModel, Application application) {
        communityEditModel.mApplication = application;
    }
}
