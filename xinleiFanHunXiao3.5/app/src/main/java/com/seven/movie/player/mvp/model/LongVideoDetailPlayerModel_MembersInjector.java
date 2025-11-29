package com.seven.movie.player.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes3.dex */
public final class LongVideoDetailPlayerModel_MembersInjector implements MembersInjector<LongVideoDetailPlayerModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public LongVideoDetailPlayerModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<LongVideoDetailPlayerModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new LongVideoDetailPlayerModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(LongVideoDetailPlayerModel longVideoDetailPlayerModel) {
        HBaseModel_MembersInjector.injectMGson(longVideoDetailPlayerModel, this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(longVideoDetailPlayerModel, this.mApplicationProvider.get());
    }
}
