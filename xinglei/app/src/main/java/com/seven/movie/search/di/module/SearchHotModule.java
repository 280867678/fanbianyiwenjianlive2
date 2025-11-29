package com.seven.movie.search.di.module;

import com.seven.movie.search.mvp.contract.SearchHotContract;
import com.seven.movie.search.mvp.model.SearchHotModel;
import dagger.Binds;
import dagger.Module;

@Module
/* loaded from: classes3.dex */
public abstract class SearchHotModule {
    @Binds
    abstract SearchHotContract.Model bindSearchHotModel(SearchHotModel searchHotModel);
}
