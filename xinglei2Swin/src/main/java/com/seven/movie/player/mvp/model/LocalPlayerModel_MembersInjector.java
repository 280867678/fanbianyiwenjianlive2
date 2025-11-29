package com.seven.movie.player.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class LocalPlayerModel_MembersInjector implements MembersInjector<LocalPlayerModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public LocalPlayerModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<LocalPlayerModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new LocalPlayerModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(LocalPlayerModel localPlayerModel) {
        injectMGson(localPlayerModel, (Gson) this.mGsonProvider.get());
        injectMApplication(localPlayerModel, (Application) this.mApplicationProvider.get());
    }

    public static void injectMGson(LocalPlayerModel localPlayerModel, Gson gson) {
        localPlayerModel.mGson = gson;
    }

    public static void injectMApplication(LocalPlayerModel localPlayerModel, Application application) {
        localPlayerModel.mApplication = application;
    }
}
