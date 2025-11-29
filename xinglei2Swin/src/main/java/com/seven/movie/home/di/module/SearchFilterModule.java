package com.seven.movie.home.di.module;

import com.seven.movie.home.mvp.contract.SearchFilterContract$Model;
import com.seven.movie.home.mvp.model.SearchFilterModel;
import dagger.Binds;
import dagger.Module;

@Module
public abstract class SearchFilterModule {
    @Binds
    abstract SearchFilterContract$Model bindSearchFilterModel(SearchFilterModel searchFilterModel);
}
