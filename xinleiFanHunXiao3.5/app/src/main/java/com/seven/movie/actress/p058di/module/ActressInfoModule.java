package com.seven.movie.actress.p058di.module;

import com.seven.movie.actress.mvp.contract.ActressInfoContract;
import com.seven.movie.actress.mvp.model.ActressInfoModel;
import dagger.Binds;
import dagger.Module;

@Module
/* renamed from: com.seven.movie.actress.di.module.ActressInfoModule */
/* loaded from: classes8.dex */
public abstract class ActressInfoModule {
    @Binds
    abstract ActressInfoContract.Model bindActressInfoModel(ActressInfoModel actressInfoModel);
}
