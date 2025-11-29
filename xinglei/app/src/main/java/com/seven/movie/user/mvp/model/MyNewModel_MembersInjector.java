package com.seven.movie.user.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes6.dex */
public final class MyNewModel_MembersInjector implements MembersInjector<MyNewModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public MyNewModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<MyNewModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new MyNewModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(MyNewModel myNewModel) {
        HBaseModel_MembersInjector.injectMGson(myNewModel, this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(myNewModel, this.mApplicationProvider.get());
    }
}
