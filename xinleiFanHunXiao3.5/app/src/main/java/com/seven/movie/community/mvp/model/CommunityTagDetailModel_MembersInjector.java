package com.seven.movie.community.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes11.dex */
public final class CommunityTagDetailModel_MembersInjector implements MembersInjector<CommunityTagDetailModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public CommunityTagDetailModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<CommunityTagDetailModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new CommunityTagDetailModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(CommunityTagDetailModel communityTagDetailModel) {
        injectMGson(communityTagDetailModel, this.mGsonProvider.get());
        injectMApplication(communityTagDetailModel, this.mApplicationProvider.get());
    }

    public static void injectMGson(CommunityTagDetailModel communityTagDetailModel, Gson gson) {
        communityTagDetailModel.mGson = gson;
    }

    public static void injectMApplication(CommunityTagDetailModel communityTagDetailModel, Application application) {
        communityTagDetailModel.mApplication = application;
    }
}
