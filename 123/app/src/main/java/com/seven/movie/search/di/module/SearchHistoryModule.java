package com.seven.movie.search.di.module;

import com.seven.movie.search.mvp.contract.SearchHistoryContract;
import com.seven.movie.search.mvp.model.SearchHistoryModel;
import dagger.Binds;
import dagger.Module;

@Module
/* loaded from: classes3.dex */
public abstract class SearchHistoryModule {
    @Binds
    abstract SearchHistoryContract.Model bindSearchHistoryModel(SearchHistoryModel searchHistoryModel);
}
