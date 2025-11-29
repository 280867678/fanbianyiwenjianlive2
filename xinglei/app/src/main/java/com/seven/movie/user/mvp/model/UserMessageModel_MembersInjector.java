package com.seven.movie.user.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes6.dex */
public final class UserMessageModel_MembersInjector implements MembersInjector<UserMessageModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public UserMessageModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<UserMessageModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new UserMessageModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(UserMessageModel userMessageModel) {
        injectMGson(userMessageModel, this.mGsonProvider.get());
        injectMApplication(userMessageModel, this.mApplicationProvider.get());
    }

    public static void injectMGson(UserMessageModel userMessageModel, Gson gson) {
        userMessageModel.mGson = gson;
    }

    public static void injectMApplication(UserMessageModel userMessageModel, Application application) {
        userMessageModel.mApplication = application;
    }
}
