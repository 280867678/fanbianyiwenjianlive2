package com.seven.movie.community.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes11.dex */
public final class StoryMenuModel_MembersInjector implements MembersInjector<StoryMenuModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public StoryMenuModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<StoryMenuModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new StoryMenuModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(StoryMenuModel storyMenuModel) {
        injectMGson(storyMenuModel, this.mGsonProvider.get());
        injectMApplication(storyMenuModel, this.mApplicationProvider.get());
    }

    public static void injectMGson(StoryMenuModel storyMenuModel, Gson gson) {
        storyMenuModel.mGson = gson;
    }

    public static void injectMApplication(StoryMenuModel storyMenuModel, Application application) {
        storyMenuModel.mApplication = application;
    }
}
