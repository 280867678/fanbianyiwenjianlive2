package com.seven.movie.actress.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes8.dex */
public final class MostPlayModel_MembersInjector implements MembersInjector<MostPlayModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public MostPlayModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<MostPlayModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new MostPlayModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(MostPlayModel mostPlayModel) {
        injectMGson(mostPlayModel, this.mGsonProvider.get());
        injectMApplication(mostPlayModel, this.mApplicationProvider.get());
    }

    public static void injectMGson(MostPlayModel mostPlayModel, Gson gson) {
        mostPlayModel.mGson = gson;
    }

    public static void injectMApplication(MostPlayModel mostPlayModel, Application application) {
        mostPlayModel.mApplication = application;
    }
}
