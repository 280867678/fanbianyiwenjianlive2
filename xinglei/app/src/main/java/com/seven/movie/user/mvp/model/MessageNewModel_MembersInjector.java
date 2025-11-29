package com.seven.movie.user.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes6.dex */
public final class MessageNewModel_MembersInjector implements MembersInjector<MessageNewModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public MessageNewModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<MessageNewModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new MessageNewModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(MessageNewModel messageNewModel) {
        injectMGson(messageNewModel, this.mGsonProvider.get());
        injectMApplication(messageNewModel, this.mApplicationProvider.get());
    }

    public static void injectMGson(MessageNewModel messageNewModel, Gson gson) {
        messageNewModel.mGson = gson;
    }

    public static void injectMApplication(MessageNewModel messageNewModel, Application application) {
        messageNewModel.mApplication = application;
    }
}
