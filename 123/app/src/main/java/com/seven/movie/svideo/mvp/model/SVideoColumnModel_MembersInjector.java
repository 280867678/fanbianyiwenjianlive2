package com.seven.movie.svideo.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes5.dex */
public final class SVideoColumnModel_MembersInjector implements MembersInjector<SVideoColumnModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public SVideoColumnModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<SVideoColumnModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new SVideoColumnModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(SVideoColumnModel sVideoColumnModel) {
        HBaseModel_MembersInjector.injectMGson(sVideoColumnModel, this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(sVideoColumnModel, this.mApplicationProvider.get());
    }
}
