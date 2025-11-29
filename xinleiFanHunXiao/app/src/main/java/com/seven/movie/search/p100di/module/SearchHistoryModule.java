package com.seven.movie.search.p100di.module;

import com.seven.movie.search.mvp.contract.SearchHistoryContract;
import com.seven.movie.search.mvp.model.SearchHistoryModel;
import dagger.Binds;
import dagger.Module;

@Module
/* renamed from: com.seven.movie.search.di.module.SearchHistoryModule */
/* loaded from: classes3.dex */
public abstract class SearchHistoryModule {
    @Binds
    abstract SearchHistoryContract.Model bindSearchHistoryModel(SearchHistoryModel searchHistoryModel);
}
