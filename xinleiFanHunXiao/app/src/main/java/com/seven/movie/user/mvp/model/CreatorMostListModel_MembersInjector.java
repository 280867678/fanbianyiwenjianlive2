package com.seven.movie.user.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes6.dex */
public final class CreatorMostListModel_MembersInjector implements MembersInjector<CreatorMostListModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public CreatorMostListModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<CreatorMostListModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new CreatorMostListModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(CreatorMostListModel creatorMostListModel) {
        injectMGson(creatorMostListModel, this.mGsonProvider.get());
        injectMApplication(creatorMostListModel, this.mApplicationProvider.get());
    }

    public static void injectMGson(CreatorMostListModel creatorMostListModel, Gson gson) {
        creatorMostListModel.mGson = gson;
    }

    public static void injectMApplication(CreatorMostListModel creatorMostListModel, Application application) {
        creatorMostListModel.mApplication = application;
    }
}
