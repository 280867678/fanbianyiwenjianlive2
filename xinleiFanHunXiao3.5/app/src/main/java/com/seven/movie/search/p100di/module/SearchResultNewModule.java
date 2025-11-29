package com.seven.movie.search.p100di.module;

import com.seven.movie.search.mvp.contract.SearchResultNewContract;
import com.seven.movie.search.mvp.model.SearchResultNewModel;
import dagger.Binds;
import dagger.Module;

@Module
/* renamed from: com.seven.movie.search.di.module.SearchResultNewModule */
/* loaded from: classes3.dex */
public abstract class SearchResultNewModule {
    @Binds
    abstract SearchResultNewContract.Model bindSearchResultNewModel(SearchResultNewModel searchResultNewModel);
}
