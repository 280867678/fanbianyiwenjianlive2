package com.seven.movie.actress.di.module;

import com.seven.movie.actress.mvp.contract.ActressInfoContract;
import com.seven.movie.actress.mvp.model.ActressInfoModel;
import dagger.Binds;
import dagger.Module;

@Module
/* loaded from: classes7.dex */
public abstract class ActressInfoModule {
    @Binds
    abstract ActressInfoContract.Model bindActressInfoModel(ActressInfoModel actressInfoModel);
}
