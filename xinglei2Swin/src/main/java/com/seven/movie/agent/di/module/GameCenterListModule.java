package com.seven.movie.agent.di.module;

import com.seven.movie.agent.mvp.contract.GameCenterListContract$Model;
import com.seven.movie.agent.mvp.model.GameCenterListModel;
import dagger.Binds;
import dagger.Module;

@Module
public abstract class GameCenterListModule {
    @Binds
    abstract GameCenterListContract$Model bindGameCenterListModel(GameCenterListModel gameCenterListModel);
}
