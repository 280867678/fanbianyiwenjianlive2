package com.seven.movie.agent.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes9.dex */
public final class GameCenterListModel_MembersInjector implements MembersInjector<GameCenterListModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public GameCenterListModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<GameCenterListModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new GameCenterListModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(GameCenterListModel gameCenterListModel) {
        HBaseModel_MembersInjector.injectMGson(gameCenterListModel, this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(gameCenterListModel, this.mApplicationProvider.get());
    }
}
