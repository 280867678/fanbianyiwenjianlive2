package com.seven.movie.svideo.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes5.dex */
public final class SVideoSearchFilterModel_MembersInjector implements MembersInjector<SVideoSearchFilterModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public SVideoSearchFilterModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<SVideoSearchFilterModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new SVideoSearchFilterModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(SVideoSearchFilterModel sVideoSearchFilterModel) {
        HBaseModel_MembersInjector.injectMGson(sVideoSearchFilterModel, this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(sVideoSearchFilterModel, this.mApplicationProvider.get());
    }
}
