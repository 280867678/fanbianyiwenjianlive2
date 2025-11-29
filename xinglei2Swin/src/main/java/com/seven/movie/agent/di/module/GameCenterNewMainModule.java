package com.seven.movie.agent.di.module;

import com.seven.movie.agent.mvp.contract.GameCenterNewMainContract$Model;
import com.seven.movie.agent.mvp.model.GameCenterNewMainModel;
import dagger.Binds;
import dagger.Module;

@Module
public abstract class GameCenterNewMainModule {
    @Binds
    abstract GameCenterNewMainContract$Model bindGameCenterNewMainModel(GameCenterNewMainModel gameCenterNewMainModel);
}
