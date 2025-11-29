package com.seven.movie.user.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes6.dex */
public final class CreationCenterNewModel_MembersInjector implements MembersInjector<CreationCenterNewModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public CreationCenterNewModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<CreationCenterNewModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new CreationCenterNewModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(CreationCenterNewModel creationCenterNewModel) {
        injectMGson(creationCenterNewModel, this.mGsonProvider.get());
        injectMApplication(creationCenterNewModel, this.mApplicationProvider.get());
    }

    public static void injectMGson(CreationCenterNewModel creationCenterNewModel, Gson gson) {
        creationCenterNewModel.mGson = gson;
    }

    public static void injectMApplication(CreationCenterNewModel creationCenterNewModel, Application application) {
        creationCenterNewModel.mApplication = application;
    }
}
