package com.seven.movie.user.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes6.dex */
public final class LoginRegisterModel_MembersInjector implements MembersInjector<LoginRegisterModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public LoginRegisterModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<LoginRegisterModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new LoginRegisterModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(LoginRegisterModel loginRegisterModel) {
        HBaseModel_MembersInjector.injectMGson(loginRegisterModel, this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(loginRegisterModel, this.mApplicationProvider.get());
    }
}
