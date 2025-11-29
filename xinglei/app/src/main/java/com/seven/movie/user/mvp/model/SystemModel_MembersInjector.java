package com.seven.movie.user.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes6.dex */
public final class SystemModel_MembersInjector implements MembersInjector<SystemModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public SystemModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<SystemModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new SystemModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(SystemModel systemModel) {
        HBaseModel_MembersInjector.injectMGson(systemModel, this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(systemModel, this.mApplicationProvider.get());
    }
}
