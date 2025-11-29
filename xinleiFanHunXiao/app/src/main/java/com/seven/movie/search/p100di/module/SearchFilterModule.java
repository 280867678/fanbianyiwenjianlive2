package com.seven.movie.search.p100di.module;

import com.seven.movie.search.mvp.contract.SearchFilterContract;
import com.seven.movie.search.mvp.model.SearchFilterModel;
import dagger.Binds;
import dagger.Module;

@Module
/* renamed from: com.seven.movie.search.di.module.SearchFilterModule */
/* loaded from: classes3.dex */
public abstract class SearchFilterModule {
    @Binds
    abstract SearchFilterContract.Model bindSearchFilterModel(SearchFilterModel searchFilterModel);
}
