package com.seven.movie.player.di.module;

import com.seven.movie.player.mvp.contract.LocalPlayerContract.Model;
import com.seven.movie.player.mvp.model.LocalPlayerModel;
import dagger.Binds;
import dagger.Module;

@Module
public abstract class LocalPlayerModule {
    @Binds
    abstract Model bindLocalPlayerModel(LocalPlayerModel localPlayerModel);
}
