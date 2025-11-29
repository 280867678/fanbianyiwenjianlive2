package com.seven.movie.search.di.module;

import com.seven.movie.search.mvp.contract.SearchNewContract.Model;
import com.seven.movie.search.mvp.model.SearchNewModel;
import dagger.Binds;
import dagger.Module;

@Module
public abstract class SearchNewModule {
    @Binds
    abstract Model bindSearchNewModel(SearchNewModel searchNewModel);
}
