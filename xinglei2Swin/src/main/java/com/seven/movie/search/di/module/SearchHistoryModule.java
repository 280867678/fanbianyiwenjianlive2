package com.seven.movie.search.di.module;

import com.seven.movie.search.mvp.contract.SearchHistoryContract.Model;
import com.seven.movie.search.mvp.model.SearchHistoryModel;
import dagger.Binds;
import dagger.Module;

@Module
public abstract class SearchHistoryModule {
    @Binds
    abstract Model bindSearchHistoryModel(SearchHistoryModel searchHistoryModel);
}
