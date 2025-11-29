package com.seven.movie.search.di.module;

import com.seven.movie.search.mvp.contract.SearchNewContract;
import com.seven.movie.search.mvp.model.SearchNewModel;
import dagger.Binds;
import dagger.Module;

@Module
/* loaded from: classes3.dex */
public abstract class SearchNewModule {
    @Binds
    abstract SearchNewContract.Model bindSearchNewModel(SearchNewModel searchNewModel);
}
