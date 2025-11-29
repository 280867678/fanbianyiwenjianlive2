package com.seven.movie.home.p079di.module;

import com.seven.movie.home.mvp.contract.SearchFilterContract;
import com.seven.movie.home.mvp.model.SearchFilterModel;
import dagger.Binds;
import dagger.Module;

@Module
/* renamed from: com.seven.movie.home.di.module.SearchFilterModule */
/* loaded from: classes12.dex */
public abstract class SearchFilterModule {
    @Binds
    abstract SearchFilterContract.Model bindSearchFilterModel(SearchFilterModel searchFilterModel);
}
