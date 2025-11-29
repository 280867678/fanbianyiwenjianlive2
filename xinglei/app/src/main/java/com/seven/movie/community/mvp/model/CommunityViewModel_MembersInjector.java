package com.seven.movie.community.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes11.dex */
public final class CommunityViewModel_MembersInjector implements MembersInjector<CommunityViewModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public CommunityViewModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<CommunityViewModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new CommunityViewModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(CommunityViewModel communityViewModel) {
        injectMGson(communityViewModel, this.mGsonProvider.get());
        injectMApplication(communityViewModel, this.mApplicationProvider.get());
    }

    public static void injectMGson(CommunityViewModel communityViewModel, Gson gson) {
        communityViewModel.mGson = gson;
    }

    public static void injectMApplication(CommunityViewModel communityViewModel, Application application) {
        communityViewModel.mApplication = application;
    }
}
