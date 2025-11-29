package com.seven.movie.svideo.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes5.dex */
public final class SvPlayerModel_MembersInjector implements MembersInjector<SvPlayerModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public SvPlayerModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<SvPlayerModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new SvPlayerModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(SvPlayerModel svPlayerModel) {
        HBaseModel_MembersInjector.injectMGson(svPlayerModel, this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(svPlayerModel, this.mApplicationProvider.get());
    }
}
