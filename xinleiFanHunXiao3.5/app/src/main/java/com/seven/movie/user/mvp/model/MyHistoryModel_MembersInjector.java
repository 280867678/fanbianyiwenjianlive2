package com.seven.movie.user.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes6.dex */
public final class MyHistoryModel_MembersInjector implements MembersInjector<MyHistoryModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public MyHistoryModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<MyHistoryModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new MyHistoryModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(MyHistoryModel myHistoryModel) {
        injectMGson(myHistoryModel, this.mGsonProvider.get());
        injectMApplication(myHistoryModel, this.mApplicationProvider.get());
    }

    public static void injectMGson(MyHistoryModel myHistoryModel, Gson gson) {
        myHistoryModel.mGson = gson;
    }

    public static void injectMApplication(MyHistoryModel myHistoryModel, Application application) {
        myHistoryModel.mApplication = application;
    }
}
