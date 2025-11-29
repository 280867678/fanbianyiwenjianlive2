package com.seven.movie.home.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class ColumnModel_MembersInjector implements MembersInjector<ColumnModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public ColumnModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<ColumnModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new ColumnModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(ColumnModel columnModel) {
        HBaseModel_MembersInjector.injectMGson(columnModel, (Gson) this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(columnModel, (Application) this.mApplicationProvider.get());
    }
}
