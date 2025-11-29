package com.seven.movie.home.di.module;

import com.seven.movie.home.mvp.contract.HomeContract;
import com.seven.movie.home.mvp.model.HomeModel;
import dagger.Binds;
import dagger.Module;

@Module
/* loaded from: classes11.dex */
public abstract class HomeModule {
    @Binds
    abstract HomeContract.Model bindHomeModel(HomeModel homeModel);
}
