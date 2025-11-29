package com.seven.movie.user.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes6.dex */
public final class LoginConfirmModel_MembersInjector implements MembersInjector<LoginConfirmModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public LoginConfirmModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<LoginConfirmModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new LoginConfirmModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(LoginConfirmModel loginConfirmModel) {
        injectMGson(loginConfirmModel, this.mGsonProvider.get());
        injectMApplication(loginConfirmModel, this.mApplicationProvider.get());
    }

    public static void injectMGson(LoginConfirmModel loginConfirmModel, Gson gson) {
        loginConfirmModel.mGson = gson;
    }

    public static void injectMApplication(LoginConfirmModel loginConfirmModel, Application application) {
        loginConfirmModel.mApplication = application;
    }
}
