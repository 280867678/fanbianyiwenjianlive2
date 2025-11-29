package com.seven.movie.community.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes11.dex */
public final class CommunityEditListModel_MembersInjector implements MembersInjector<CommunityEditListModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public CommunityEditListModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<CommunityEditListModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new CommunityEditListModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(CommunityEditListModel communityEditListModel) {
        injectMGson(communityEditListModel, this.mGsonProvider.get());
        injectMApplication(communityEditListModel, this.mApplicationProvider.get());
    }

    public static void injectMGson(CommunityEditListModel communityEditListModel, Gson gson) {
        communityEditListModel.mGson = gson;
    }

    public static void injectMApplication(CommunityEditListModel communityEditListModel, Application application) {
        communityEditListModel.mApplication = application;
    }
}
