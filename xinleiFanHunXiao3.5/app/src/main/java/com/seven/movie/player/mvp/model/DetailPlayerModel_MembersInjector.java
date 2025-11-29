package com.seven.movie.player.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes3.dex */
public final class DetailPlayerModel_MembersInjector implements MembersInjector<DetailPlayerModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public DetailPlayerModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<DetailPlayerModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new DetailPlayerModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(DetailPlayerModel detailPlayerModel) {
        injectMGson(detailPlayerModel, this.mGsonProvider.get());
        injectMApplication(detailPlayerModel, this.mApplicationProvider.get());
    }

    public static void injectMGson(DetailPlayerModel detailPlayerModel, Gson gson) {
        detailPlayerModel.mGson = gson;
    }

    public static void injectMApplication(DetailPlayerModel detailPlayerModel, Application application) {
        detailPlayerModel.mApplication = application;
    }
}
