package com.seven.movie.player.di.module;

import com.seven.movie.player.mvp.contract.HPlayerContract.Model;
import com.seven.movie.player.mvp.model.HPlayerModel;
import dagger.Binds;
import dagger.Module;

@Module
public abstract class HPlayerModule {
    @Binds
    abstract Model bindHPlayerModel(HPlayerModel hPlayerModel);
}
