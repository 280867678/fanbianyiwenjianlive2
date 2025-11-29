package com.seven.movie.search.di.module;

import com.seven.movie.search.mvp.contract.AVSearchFilterContract.Model;
import com.seven.movie.search.mvp.model.AVSearchFilterModel;
import dagger.Binds;
import dagger.Module;

@Module
public abstract class AVSearchFilterModule {
    @Binds
    abstract Model bindAVSearchFilterModel(AVSearchFilterModel aVSearchFilterModel);
}
