package com.seven.movie.user.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes6.dex */
public final class CreatorMostModel_MembersInjector implements MembersInjector<CreatorMostModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public CreatorMostModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<CreatorMostModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new CreatorMostModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(CreatorMostModel creatorMostModel) {
        injectMGson(creatorMostModel, this.mGsonProvider.get());
        injectMApplication(creatorMostModel, this.mApplicationProvider.get());
    }

    public static void injectMGson(CreatorMostModel creatorMostModel, Gson gson) {
        creatorMostModel.mGson = gson;
    }

    public static void injectMApplication(CreatorMostModel creatorMostModel, Application application) {
        creatorMostModel.mApplication = application;
    }
}
