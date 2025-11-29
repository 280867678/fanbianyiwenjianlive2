package com.seven.movie.home.di.module;

import com.seven.movie.home.mvp.contract.ColumnContract$Model;
import com.seven.movie.home.mvp.model.ColumnModel;
import dagger.Binds;
import dagger.Module;

@Module
public abstract class ColumnModule {
    @Binds
    abstract ColumnContract$Model bindColumnModel(ColumnModel columnModel);
}
