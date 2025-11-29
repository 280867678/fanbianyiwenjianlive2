package com.seven.movie.home.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes12.dex */
public final class NewerHomeModel_MembersInjector implements MembersInjector<NewerHomeModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public NewerHomeModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<NewerHomeModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new NewerHomeModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(NewerHomeModel newerHomeModel) {
        HBaseModel_MembersInjector.injectMGson(newerHomeModel, this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(newerHomeModel, this.mApplicationProvider.get());
    }
}
