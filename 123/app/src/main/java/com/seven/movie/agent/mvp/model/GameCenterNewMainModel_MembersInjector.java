package com.seven.movie.agent.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes9.dex */
public final class GameCenterNewMainModel_MembersInjector implements MembersInjector<GameCenterNewMainModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public GameCenterNewMainModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<GameCenterNewMainModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new GameCenterNewMainModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(GameCenterNewMainModel gameCenterNewMainModel) {
        HBaseModel_MembersInjector.injectMGson(gameCenterNewMainModel, this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(gameCenterNewMainModel, this.mApplicationProvider.get());
    }
}
