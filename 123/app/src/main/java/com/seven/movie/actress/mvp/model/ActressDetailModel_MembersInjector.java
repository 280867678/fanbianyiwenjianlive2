package com.seven.movie.actress.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes8.dex */
public final class ActressDetailModel_MembersInjector implements MembersInjector<ActressDetailModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public ActressDetailModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<ActressDetailModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new ActressDetailModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(ActressDetailModel actressDetailModel) {
        HBaseModel_MembersInjector.injectMGson(actressDetailModel, this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(actressDetailModel, this.mApplicationProvider.get());
    }
}
