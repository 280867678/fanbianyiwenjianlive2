package com.seven.movie.pay.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes2.dex */
public final class NotExistModel_MembersInjector implements MembersInjector<NotExistModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public NotExistModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<NotExistModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new NotExistModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(NotExistModel notExistModel) {
        injectMGson(notExistModel, this.mGsonProvider.get());
        injectMApplication(notExistModel, this.mApplicationProvider.get());
    }

    public static void injectMGson(NotExistModel notExistModel, Gson gson) {
        notExistModel.mGson = gson;
    }

    public static void injectMApplication(NotExistModel notExistModel, Application application) {
        notExistModel.mApplication = application;
    }
}
