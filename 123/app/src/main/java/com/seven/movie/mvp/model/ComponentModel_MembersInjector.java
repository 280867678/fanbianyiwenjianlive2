package com.seven.movie.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes14.dex */
public final class ComponentModel_MembersInjector implements MembersInjector<ComponentModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public ComponentModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<ComponentModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new ComponentModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(ComponentModel componentModel) {
        injectMGson(componentModel, this.mGsonProvider.get());
        injectMApplication(componentModel, this.mApplicationProvider.get());
    }

    public static void injectMGson(ComponentModel componentModel, Gson gson) {
        componentModel.mGson = gson;
    }

    public static void injectMApplication(ComponentModel componentModel, Application application) {
        componentModel.mApplication = application;
    }
}
