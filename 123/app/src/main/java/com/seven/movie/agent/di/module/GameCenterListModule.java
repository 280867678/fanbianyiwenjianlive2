package com.seven.movie.agent.di.module;

import com.seven.movie.agent.mvp.contract.GameCenterListContract;
import com.seven.movie.agent.mvp.model.GameCenterListModel;
import dagger.Binds;
import dagger.Module;

@Module
/* loaded from: classes8.dex */
public abstract class GameCenterListModule {
    @Binds
    abstract GameCenterListContract.Model bindGameCenterListModel(GameCenterListModel gameCenterListModel);
}
