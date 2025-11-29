package com.seven.movie.home.p079di.module;

import com.seven.movie.home.mvp.contract.HomeContract;
import com.seven.movie.home.mvp.model.HomeModel;
import dagger.Binds;
import dagger.Module;

@Module
/* renamed from: com.seven.movie.home.di.module.HomeModule */
/* loaded from: classes12.dex */
public abstract class HomeModule {
    @Binds
    abstract HomeContract.Model bindHomeModel(HomeModel homeModel);
}
