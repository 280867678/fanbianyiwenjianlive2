package com.seven.movie.search.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes3.dex */
public final class AVSearchFilterModel_MembersInjector implements MembersInjector<AVSearchFilterModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public AVSearchFilterModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<AVSearchFilterModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new AVSearchFilterModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(AVSearchFilterModel aVSearchFilterModel) {
        HBaseModel_MembersInjector.injectMGson(aVSearchFilterModel, this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(aVSearchFilterModel, this.mApplicationProvider.get());
    }
}
