package com.seven.movie.splash.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes5.dex */
public final class GuideModel_MembersInjector implements MembersInjector<GuideModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public GuideModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<GuideModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new GuideModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(GuideModel guideModel) {
        injectMGson(guideModel, this.mGsonProvider.get());
        injectMApplication(guideModel, this.mApplicationProvider.get());
    }

    public static void injectMGson(GuideModel guideModel, Gson gson) {
        guideModel.mGson = gson;
    }

    public static void injectMApplication(GuideModel guideModel, Application application) {
        guideModel.mApplication = application;
    }
}
