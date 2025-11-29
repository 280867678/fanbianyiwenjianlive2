package com.seven.movie.user.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes6.dex */
public final class CreationCenterModel_MembersInjector implements MembersInjector<CreationCenterModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public CreationCenterModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<CreationCenterModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new CreationCenterModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(CreationCenterModel creationCenterModel) {
        injectMGson(creationCenterModel, this.mGsonProvider.get());
        injectMApplication(creationCenterModel, this.mApplicationProvider.get());
    }

    public static void injectMGson(CreationCenterModel creationCenterModel, Gson gson) {
        creationCenterModel.mGson = gson;
    }

    public static void injectMApplication(CreationCenterModel creationCenterModel, Application application) {
        creationCenterModel.mApplication = application;
    }
}
