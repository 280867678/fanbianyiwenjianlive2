package com.seven.movie.player.di.module;

import com.seven.movie.player.mvp.contract.LongVideoDetailPlayerContract.Model;
import com.seven.movie.player.mvp.model.LongVideoDetailPlayerModel;
import dagger.Binds;
import dagger.Module;

@Module
public abstract class LongVideoDetailPlayerModule {
    @Binds
    abstract Model bindLongVideoDetailPlayerModel(LongVideoDetailPlayerModel longVideoDetailPlayerModel);
}
