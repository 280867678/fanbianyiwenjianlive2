package com.seven.movie.search.p100di.module;

import com.seven.movie.search.mvp.contract.AVSearchFilterContract;
import com.seven.movie.search.mvp.model.AVSearchFilterModel;
import dagger.Binds;
import dagger.Module;

@Module
/* renamed from: com.seven.movie.search.di.module.AVSearchFilterModule */
/* loaded from: classes3.dex */
public abstract class AVSearchFilterModule {
    @Binds
    abstract AVSearchFilterContract.Model bindAVSearchFilterModel(AVSearchFilterModel aVSearchFilterModel);
}
