package com.seven.movie.agent.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes9.dex */
public final class GameCenterNewModel_MembersInjector implements MembersInjector<GameCenterNewModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public GameCenterNewModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<GameCenterNewModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new GameCenterNewModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(GameCenterNewModel gameCenterNewModel) {
        HBaseModel_MembersInjector.injectMGson(gameCenterNewModel, this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(gameCenterNewModel, this.mApplicationProvider.get());
    }
}
