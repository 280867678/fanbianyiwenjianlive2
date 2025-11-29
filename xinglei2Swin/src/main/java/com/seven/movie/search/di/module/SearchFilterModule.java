package com.seven.movie.search.di.module;

import com.seven.movie.search.mvp.contract.SearchFilterContract.Model;
import com.seven.movie.search.mvp.model.SearchFilterModel;
import dagger.Binds;
import dagger.Module;

@Module
public abstract class SearchFilterModule {
    @Binds
    abstract Model bindSearchFilterModel(SearchFilterModel searchFilterModel);
}
