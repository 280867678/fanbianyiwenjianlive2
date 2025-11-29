package com.seven.movie.search.di.module;

import com.seven.movie.search.mvp.contract.AVSearchFilterContract;
import com.seven.movie.search.mvp.model.AVSearchFilterModel;
import dagger.Binds;
import dagger.Module;

@Module
/* loaded from: classes3.dex */
public abstract class AVSearchFilterModule {
    @Binds
    abstract AVSearchFilterContract.Model bindAVSearchFilterModel(AVSearchFilterModel aVSearchFilterModel);
}
