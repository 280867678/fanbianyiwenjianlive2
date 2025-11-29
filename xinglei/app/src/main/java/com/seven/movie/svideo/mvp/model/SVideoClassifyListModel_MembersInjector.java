package com.seven.movie.svideo.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes5.dex */
public final class SVideoClassifyListModel_MembersInjector implements MembersInjector<SVideoClassifyListModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public SVideoClassifyListModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<SVideoClassifyListModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new SVideoClassifyListModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(SVideoClassifyListModel sVideoClassifyListModel) {
        injectMGson(sVideoClassifyListModel, this.mGsonProvider.get());
        injectMApplication(sVideoClassifyListModel, this.mApplicationProvider.get());
    }

    public static void injectMGson(SVideoClassifyListModel sVideoClassifyListModel, Gson gson) {
        sVideoClassifyListModel.mGson = gson;
    }

    public static void injectMApplication(SVideoClassifyListModel sVideoClassifyListModel, Application application) {
        sVideoClassifyListModel.mApplication = application;
    }
}
