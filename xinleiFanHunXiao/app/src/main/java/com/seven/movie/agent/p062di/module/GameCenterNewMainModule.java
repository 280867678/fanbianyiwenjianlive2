package com.seven.movie.agent.p062di.module;

import com.seven.movie.agent.mvp.contract.GameCenterNewMainContract;
import com.seven.movie.agent.mvp.model.GameCenterNewMainModel;
import dagger.Binds;
import dagger.Module;

@Module
/* renamed from: com.seven.movie.agent.di.module.GameCenterNewMainModule */
/* loaded from: classes8.dex */
public abstract class GameCenterNewMainModule {
    @Binds
    abstract GameCenterNewMainContract.Model bindGameCenterNewMainModel(GameCenterNewMainModel gameCenterNewMainModel);
}
