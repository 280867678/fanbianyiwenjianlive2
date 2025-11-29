package com.seven.movie.svideo.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes5.dex */
public final class SVideoSearchResultModel_MembersInjector implements MembersInjector<SVideoSearchResultModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public SVideoSearchResultModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<SVideoSearchResultModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new SVideoSearchResultModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(SVideoSearchResultModel sVideoSearchResultModel) {
        injectMGson(sVideoSearchResultModel, this.mGsonProvider.get());
        injectMApplication(sVideoSearchResultModel, this.mApplicationProvider.get());
    }

    public static void injectMGson(SVideoSearchResultModel sVideoSearchResultModel, Gson gson) {
        sVideoSearchResultModel.mGson = gson;
    }

    public static void injectMApplication(SVideoSearchResultModel sVideoSearchResultModel, Application application) {
        sVideoSearchResultModel.mApplication = application;
    }
}
