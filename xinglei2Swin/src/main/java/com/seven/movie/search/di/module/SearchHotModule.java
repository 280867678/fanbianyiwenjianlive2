package com.seven.movie.search.di.module;

import com.seven.movie.search.mvp.contract.SearchHotContract.Model;
import com.seven.movie.search.mvp.model.SearchHotModel;
import dagger.Binds;
import dagger.Module;

@Module
public abstract class SearchHotModule {
    @Binds
    abstract Model bindSearchHotModel(SearchHotModel searchHotModel);
}
