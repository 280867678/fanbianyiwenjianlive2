package com.seven.movie.home.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes12.dex */
public final class PersonalChannelModel_MembersInjector implements MembersInjector<PersonalChannelModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public PersonalChannelModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<PersonalChannelModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new PersonalChannelModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(PersonalChannelModel personalChannelModel) {
        HBaseModel_MembersInjector.injectMGson(personalChannelModel, this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(personalChannelModel, this.mApplicationProvider.get());
        injectMGson(personalChannelModel, this.mGsonProvider.get());
        injectMApplication(personalChannelModel, this.mApplicationProvider.get());
    }

    public static void injectMGson(PersonalChannelModel personalChannelModel, Gson gson) {
        personalChannelModel.mGson = gson;
    }

    public static void injectMApplication(PersonalChannelModel personalChannelModel, Application application) {
        personalChannelModel.mApplication = application;
    }
}
