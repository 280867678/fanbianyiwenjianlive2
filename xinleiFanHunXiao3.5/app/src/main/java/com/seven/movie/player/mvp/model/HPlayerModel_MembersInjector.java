package com.seven.movie.player.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes3.dex */
public final class HPlayerModel_MembersInjector implements MembersInjector<HPlayerModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public HPlayerModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<HPlayerModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new HPlayerModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(HPlayerModel hPlayerModel) {
        HBaseModel_MembersInjector.injectMGson(hPlayerModel, this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(hPlayerModel, this.mApplicationProvider.get());
    }
}
