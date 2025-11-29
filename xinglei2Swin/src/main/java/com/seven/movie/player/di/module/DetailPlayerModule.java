package com.seven.movie.player.di.module;

import com.seven.movie.player.mvp.contract.DetailPlayerContract.Model;
import com.seven.movie.player.mvp.model.DetailPlayerModel;
import dagger.Binds;
import dagger.Module;

@Module
public abstract class DetailPlayerModule {
    @Binds
    abstract Model bindDetailPlayerModel(DetailPlayerModel detailPlayerModel);
}
