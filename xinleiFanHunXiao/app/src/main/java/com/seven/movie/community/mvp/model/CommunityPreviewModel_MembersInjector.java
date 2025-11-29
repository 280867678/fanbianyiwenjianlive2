package com.seven.movie.community.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes11.dex */
public final class CommunityPreviewModel_MembersInjector implements MembersInjector<CommunityPreviewModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public CommunityPreviewModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<CommunityPreviewModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new CommunityPreviewModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(CommunityPreviewModel communityPreviewModel) {
        injectMGson(communityPreviewModel, this.mGsonProvider.get());
        injectMApplication(communityPreviewModel, this.mApplicationProvider.get());
    }

    public static void injectMGson(CommunityPreviewModel communityPreviewModel, Gson gson) {
        communityPreviewModel.mGson = gson;
    }

    public static void injectMApplication(CommunityPreviewModel communityPreviewModel, Application application) {
        communityPreviewModel.mApplication = application;
    }
}
