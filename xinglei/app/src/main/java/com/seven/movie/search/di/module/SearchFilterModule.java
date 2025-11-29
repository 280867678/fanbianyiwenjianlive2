package com.seven.movie.search.di.module;

import com.seven.movie.search.mvp.contract.SearchFilterContract;
import com.seven.movie.search.mvp.model.SearchFilterModel;
import dagger.Binds;
import dagger.Module;

@Module
/* loaded from: classes3.dex */
public abstract class SearchFilterModule {
    @Binds
    abstract SearchFilterContract.Model bindSearchFilterModel(SearchFilterModel searchFilterModel);
}
