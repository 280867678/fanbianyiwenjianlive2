package com.seven.movie.search.p100di.module;

import com.seven.movie.search.mvp.contract.SearchHotContract;
import com.seven.movie.search.mvp.model.SearchHotModel;
import dagger.Binds;
import dagger.Module;

@Module
/* renamed from: com.seven.movie.search.di.module.SearchHotModule */
/* loaded from: classes3.dex */
public abstract class SearchHotModule {
    @Binds
    abstract SearchHotContract.Model bindSearchHotModel(SearchHotModel searchHotModel);
}
