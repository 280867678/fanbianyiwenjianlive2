package com.seven.movie.agent.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes9.dex */
public final class GameActivityDetailModel_MembersInjector implements MembersInjector<GameActivityDetailModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public GameActivityDetailModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<GameActivityDetailModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new GameActivityDetailModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(GameActivityDetailModel gameActivityDetailModel) {
        HBaseModel_MembersInjector.injectMGson(gameActivityDetailModel, this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(gameActivityDetailModel, this.mApplicationProvider.get());
        injectMGson(gameActivityDetailModel, this.mGsonProvider.get());
        injectMApplication(gameActivityDetailModel, this.mApplicationProvider.get());
    }

    public static void injectMGson(GameActivityDetailModel gameActivityDetailModel, Gson gson) {
        gameActivityDetailModel.mGson = gson;
    }

    public static void injectMApplication(GameActivityDetailModel gameActivityDetailModel, Application application) {
        gameActivityDetailModel.mApplication = application;
    }
}
