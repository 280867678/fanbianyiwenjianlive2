package com.seven.movie.user.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes6.dex */
public final class SetIconModel_MembersInjector implements MembersInjector<SetIconModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public SetIconModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<SetIconModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new SetIconModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(SetIconModel setIconModel) {
        HBaseModel_MembersInjector.injectMGson(setIconModel, this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(setIconModel, this.mApplicationProvider.get());
    }
}
