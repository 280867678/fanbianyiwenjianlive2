package com.seven.movie.lvideo.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes14.dex */
public final class SelectPicModel_MembersInjector implements MembersInjector<SelectPicModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public SelectPicModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<SelectPicModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new SelectPicModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(SelectPicModel selectPicModel) {
        injectMGson(selectPicModel, this.mGsonProvider.get());
        injectMApplication(selectPicModel, this.mApplicationProvider.get());
    }

    public static void injectMGson(SelectPicModel selectPicModel, Gson gson) {
        selectPicModel.mGson = gson;
    }

    public static void injectMApplication(SelectPicModel selectPicModel, Application application) {
        selectPicModel.mApplication = application;
    }
}
