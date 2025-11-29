package com.seven.movie.search.di.module;

import com.seven.movie.search.mvp.contract.SearchResultNewContract.Model;
import com.seven.movie.search.mvp.model.SearchResultNewModel;
import dagger.Binds;
import dagger.Module;

@Module
public abstract class SearchResultNewModule {
    @Binds
    abstract Model bindSearchResultNewModel(SearchResultNewModel searchResultNewModel);
}
